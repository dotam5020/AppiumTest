package common;

import com.appium.drivers.DriverManager;
import com.appium.helpers.SystemHelpers;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    private AppiumDriverLocalService service;
    private String HOST = "127.0.0.1";
    private String PORT = "4723";
    private int TIMEOUT_SERVICE = 60;

    @BeforeSuite
    public void runAppiumServer() {
        //kill process on port
        SystemHelpers.killProcessOnPort("");
        //build the appium server
        AppiumServiceBuilder builder = new AppiumServiceBuilder();
        builder.withIPAddress(HOST);
        builder.usingPort(Integer.parseInt(PORT));
        builder.withArgument(GeneralServerFlag.LOG_LEVEL, "info");
        builder.withTimeout(Duration.ofSeconds(TIMEOUT_SERVICE));

        //start the server with the builder
        service = AppiumDriverLocalService.buildService(builder);
        service.start();

        if (service.isRunning()) {
            System.out.println("#### Appium server started on");
        } else {
            System.out.println("Failed to start Appium server.");
        }
    }

    private XCUITestOptions createIOSEnvironment() {
        XCUITestOptions options = new XCUITestOptions();

        System.out.println("#### SERVER ADDRESS: " + HOST);
        System.out.println("#### SERVER PORT: " + PORT);

        // Basic setup
        options.setDeviceName("Tama");
        options.setPlatformName("iOS");
        options.setAutomationName("XCUITest");
        options.setBundleId("beta.ftel.cmr.enterprise");
        options.setUdid("00008140-00195CA60E3A801C");

        // WDA & Signing - must use setCapability()
        options.setCapability("xcodeOrgId", "R969TU74LZ");
        options.setCapability("xcodeSigningId", "Apple Development");
        options.setCapability("updatedWDABundleId", "beta.ftel.cmr.enterprise.WebDriverAgentRunner");
        options.setCapability("usePrebuiltWDA", true);
        options.setCapability("useNewWDA", false);
        options.setCapability("showXcodeLog", true);

        // Reset behaviors
        options.setNoReset(true);
        options.setFullReset(false);

        return options;
    }

    private UiAutomator2Options createAndroidEnvironment() {
        UiAutomator2Options options = new UiAutomator2Options();
        System.out.println("#### SERVER ADDRESS: " + HOST);
        System.out.println("#### SERVER PORT " + PORT);

        return options;
    }

    @BeforeTest
    public void setupDriver() {
        AppiumDriver driver;
        UiAutomator2Options options = createAndroidEnvironment();
        try {
            String url = "http://" + HOST + ":" + PORT;
            driver = new AppiumDriver(new URL(url), options);
            DriverManager.setDriver(driver);
            System.out.println("url port: "+ url);
            System.out.println("driver with por" + driver.getCurrentUrl());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterTest
    public void teaDownDriver() {
        if (DriverManager.getDriver() != null) {
            DriverManager.quitDriver();
        }
        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("#### Appium server stopped.");
        }
    }
}
