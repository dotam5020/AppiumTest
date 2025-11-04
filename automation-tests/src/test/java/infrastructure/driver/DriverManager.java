package infrastructure.driver;

import io.appium.java_client.AppiumDriver;

public class DriverManager {
    private static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    private static final ThreadLocal<String> packageName = new ThreadLocal<>();

    public static void setDriver(AppiumDriver drv) {
        driver.set(drv);
    }
    public static AppiumDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            getDriver().quit();
            driver.remove();
        }
        packageName.remove();
    }

    public static void setPackageName(String pkg) {
        packageName.set(pkg);
    }

    public static String getPackageName() {
        return packageName.get();
    }
}
