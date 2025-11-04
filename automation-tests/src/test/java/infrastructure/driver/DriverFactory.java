package infrastructure.driver;

import com.fasterxml.jackson.databind.JsonNode;
import infrastructure.config.DeviceConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.qameta.allure.Step;
import support.utils.LocalizationHelper;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class DriverFactory {

    private static final String HOST = System.getProperty("appium.host", "127.0.0.1");
    private static final String PORT = System.getProperty("appium.port", "4723");
    // Cho phép chỉ định file config khác: -Ddevice.config=...
    private static final String DEFAULT_CONFIG = "src/test/resources/configs/deviceConfig.json";

    private AppiumDriver driver;
    private String deviceName;

    @Step("Setup Appium infrastructure.driver for device: {deviceName}")
    public void setup(String deviceName) throws Exception {
        this.deviceName = deviceName;

        JsonNode deviceConfig = getDeviceConfig(deviceName);
        String platformName = text(deviceConfig, "platformName", "Android"); // mặc định Android

        if ("Android".equalsIgnoreCase(platformName)) {
            driver = createAndroidDriver(deviceConfig);
        } else if ("iOS".equalsIgnoreCase(platformName)) {
            driver = createIOSDriver(deviceConfig);
        } else {
            throw new IllegalArgumentException("Unsupported platform: " + platformName);
        }

        // Đưa infrastructure.driver vào DriverManager (ThreadLocal)
        DriverManager.setDriver(driver);

        // Lưu package để BasePage.getAppPackage() dùng (fallback đọc từ capabilities nếu cần)
        String pkg = text(deviceConfig, "package", null);
        if (isBlank(pkg) && driver != null && driver.getCapabilities() != null) {
            Object cap = driver.getCapabilities().getCapability("appPackage");
            if (cap != null) pkg = String.valueOf(cap);
        }
        if (!isBlank(pkg)) {
            DriverManager.setPackageName(pkg);
        }

        LocalizationHelper.initialize(getDriver());
        // Log thông tin
        logDeviceInfo(deviceConfig, pkg);
    }

    /** Đọc package/bundle id từ config hiện tại */
    @Step("Get app identifier (package/bundleId) for device: {deviceName}")
    public String getAppIdentifier() throws Exception {
        JsonNode device = getDeviceConfig(deviceName);
        // Android: "package", iOS: "bundleId" (nếu bạn có khai báo thêm)
        String pkg = text(device, "package", null);
        if (!isBlank(pkg)) return pkg;
        return text(device, "bundleId", ""); // trả chuỗi rỗng nếu không có
    }

    /** Đóng session infrastructure.driver */
    @Step("Tear down infrastructure.driver session")
    public void tearDown() {
        DriverManager.quitDriver();
    }

    /** Lấy infrastructure.driver hiện tại (nếu cần trong test class con) */
    protected AppiumDriver getDriver() {
        return DriverManager.getDriver();
    }

    // ======================== Private helpers ========================

    private JsonNode getDeviceConfig(String deviceName) throws Exception {
        String configPath = System.getProperty("device.config", DEFAULT_CONFIG);
        Path p = Paths.get(configPath);
        if (!Files.exists(p)) {
            throw new IllegalStateException("Device config file not found: " + p.toAbsolutePath());
        }
        DeviceConfigReader reader = new DeviceConfigReader(p.toString());
        return reader.getDeviceByName(deviceName); // hỗ trợ "devices" hoặc "device"
    }

    private void logDeviceInfo(JsonNode deviceConfig, String pkg) {
        System.out.println("===========================================");
        System.out.println("Device setup completed:");
        System.out.println("   - Name: " + text(deviceConfig, "deviceName", ""));
        System.out.println("   - Platform: " + text(deviceConfig, "platformName", ""));
        System.out.println("   - Version: " + text(deviceConfig, "platformVersion", ""));
        System.out.println("   - Automation: " + text(deviceConfig, "automationName", ""));
        System.out.println("   - UDID: " + text(deviceConfig, "udid", ""));
        System.out.println("   - App: " + text(deviceConfig, "app", ""));
        System.out.println("   - Package/BundleId: " + (pkg == null ? "" : pkg));
        System.out.println("===========================================");
    }

    // ---------- ANDROID ----------

    private AndroidDriver createAndroidDriver(JsonNode deviceConfig) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName(text(deviceConfig, "automationName", "UiAutomator2"))
                .setNoReset(deviceConfig.path("noReset").asBoolean(true))
                .setAutoGrantPermissions(deviceConfig.path("autoGrantPermissions").asBoolean(true))
                .setNewCommandTimeout(Duration.ofSeconds(deviceConfig.path("newCommandTimeout").asLong(120)));

        String deviceName = text(deviceConfig, "deviceName", null);
        if (!isBlank(deviceName)) options.setDeviceName(deviceName);

        String platformVersion = text(deviceConfig, "platformVersion", null);
        if (!isBlank(platformVersion)) options.setPlatformVersion(platformVersion);

        String udid = text(deviceConfig, "udid", null);
        if (!isBlank(udid)) options.setUdid(udid);

        // ƯU TIÊN APK
        String app = text(deviceConfig, "app", null);
        String appPkg = text(deviceConfig, "package", null);
        String appAct = text(deviceConfig, "appActivity", null);

        if (!isBlank(app)) {
            options.setApp(app);
        } else {
            if (isBlank(appPkg)) {
                throw new IllegalArgumentException("Missing 'package' when 'app' is not provided.");
            }
            options.setAppPackage(appPkg);
            if (!isBlank(appAct)) options.setAppActivity(appAct);
            options.setAppWaitPackage(appPkg);
            options.setAppWaitActivity("*"); // wildcard HỢP LỆ ở appWaitActivity
        }

        URL serverUrl = new URL(String.format("http://%s:%s", HOST, PORT));
        AndroidDriver driver = new AndroidDriver(serverUrl, options);

        // Lưu package cho BasePage
        String pkg = !isBlank(appPkg) ? appPkg : String.valueOf(driver.getCapabilities().getCapability("appPackage"));
        if (!isBlank(pkg)) DriverManager.setPackageName(pkg);
        DriverManager.setDriver(driver);
        return driver;
    }

    // ---------- iOS (để sẵn nếu sau này cần) ----------

    private IOSDriver createIOSDriver(JsonNode deviceConfig) throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions();

        setIfPresent(() -> options.setDeviceName(text(deviceConfig, "deviceName", null)));
        options.setPlatformName("iOS");
        options.setAutomationName(text(deviceConfig, "automationName", "XCUITest"));

        setIfPresent(() -> options.setPlatformVersion(text(deviceConfig, "platformVersion", null)));

        String udid = text(deviceConfig, "udid", null);
        if (!isBlank(udid)) options.setUdid(udid);

        String app = text(deviceConfig, "app", null);
        if (!isBlank(app)) {
            options.setApp(app);
        } else {
            // iOS: bundleId nếu chạy app đã cài
            String bundleId = text(deviceConfig, "bundleId", null);
            if (!isBlank(bundleId)) options.setBundleId(bundleId);
        }

        options.setNoReset(deviceConfig.path("noReset").asBoolean(true));
        options.setNewCommandTimeout(Duration.ofSeconds(deviceConfig.path("newCommandTimeout").asLong(120)));

        URL serverUrl = new URL(String.format("http://%s:%s", HOST, PORT));
        return new IOSDriver(serverUrl, options);
    }

    // ---------- support.utils ----------

    private static String text(JsonNode node, String field, String def) {
        if (node == null) return def;
        JsonNode v = node.get(field);
        if (v == null || v.isNull()) return def;
        String s = v.asText();
        return isBlank(s) ? def : s;
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    /** Chỉ set nếu giá trị không null/blank để tránh override bừa các capability */
    private static void setIfPresent(Runnable setter) {
        try { setter.run(); } catch (Exception ignored) {}
    }
}
