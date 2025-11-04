package support.utils;

import io.appium.java_client.AppiumDriver;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DeviceLanguageHelper {
    private DeviceLanguageHelper() {}
    /**
     * Trả về mã ngôn ngữ hiện tại của thiết bị đang test
     * @param driver AppiumDriver instance
     * @return "vi", "en", ... hoặc "en" nếu không xác định được
     */
    public static String getCurrentDeviceLanguage(AppiumDriver driver) {
        try {
            String platform = Objects.requireNonNull(driver.getCapabilities().getCapability("platformName")).toString().toLowerCase();
            if (platform.contains("android")) {
                return getAndroidLanguage(driver);
            } else if (platform.contains("ios")) {
                return getIOSLanguage(driver);
            } else {
                System.out.println("Unknown platform: " + platform);
                return "en";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "en";
        }
    }

    /**
     * Lấy ngôn ngữ hệ thống trên Android qua shell command
     */
    private static String getIOSLanguage(AppiumDriver driver) {
        try {
            // Truy vấn locale: vi-VN, en-US,...
            Map<String, Object> args = new HashMap<>();
            args.put("command", "getprop");
            args.put("args", new String[]{"persist.sys.locale"});
            String locale = (String) driver.executeScript("mobile: shell", args);
            if (locale == null || locale.isBlank()) {
                args.put("args", new String[]{"persist.sys.language"});
                locale = (String) driver.executeScript("mobile: shell", args);
            }

            if (locale != null && locale.length() >= 2) {
                String lang = locale.substring(0, 2).toLowerCase();
                System.out.println("Android locale detected: " + locale + " → " + lang);
                return lang;
            }

        } catch (Exception e) {
            System.out.println("Cannot read Android locale, fallback to en");
        }
        return "en";
    }

    /**
     * Lấy ngôn ngữ hệ thống trên iOS qua capabilities
     */
    private static String getAndroidLanguage(AppiumDriver driver) {
        try {
            Object languageCap = driver.getCapabilities().getCapability("language");
            Object localeCap = driver.getCapabilities().getCapability("locale");

            String language = (languageCap != null) ? languageCap.toString().toLowerCase() : null;

            if (language == null && localeCap != null) {
                language = localeCap.toString().substring(0, 2).toLowerCase();
            }

            if (language != null) {
                System.out.println("iOS language detected: " + language);
                return language;
            }
        } catch (Exception e) {
            System.out.println("Cannot read iOS language, fallback to en");
        }
        return "en";
    }
}
