package support.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class LocalizationHelper {
    private static final Map<String, Map<String, String>> localizedStrings = new HashMap<>();
    private static String currentLanguage = "vi";
    private static boolean isInitialized = false;

    private LocalizationHelper() {}
    /**
     * Khởi tạo helper 1 lần cho toàn bộ hệ thống.
     * Tự nhận biết ngôn ngữ hiện tại và load tất cả file JSON trong src/test/resources/localization
     */

    public static void initialize(AppiumDriver driver) {
        if (isInitialized) return;
        currentLanguage = DeviceLanguageHelper.getCurrentDeviceLanguage(driver);
        loadAllLocalizationFiles("src/test/resources/i18n");
        System.out.println("Current device language: " + currentLanguage);
        isInitialized = true;
    }

    /**
     * Trả về text theo key và ngôn ngữ hiện tại
     */
    public static String getText(String key) {
        if (!localizedStrings.containsKey(key)) {
            System.out.println("Missing localization key: " + key);
            return key;
        }

        Map<String, String> translations = localizedStrings.get(key);
        if (translations == null) {
            System.out.println("Missing translation map for key: " + key);
            return key;
        }

        String value = translations.get(currentLanguage);

        if (value == null || value.isBlank()) {
            value = translations.getOrDefault("en", key);
        }

        return value;
    }


    /**
     * Load tất cả file JSON trong thư mục localization/
     */
    private static void loadAllLocalizationFiles(String folderPath) {
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("Localization folder not found: " + folderPath);
            return;
        }
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".json"));
        if (files == null || files.length == 0) {
            System.out.println("No localization files found in: " + folderPath);
            return;
        }

        for (File file : files) {
            loadLocalizationFile(file);
        }


        System.out.println("Loaded localization keys: " + localizedStrings.keySet());
        System.out.println("Loaded total " + localizedStrings.size() + " keys from all localization files.");
    }

    private static void loadLocalizationFile(File file) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(file);

            Iterator<String> fieldNames = root.fieldNames();
            while (fieldNames.hasNext()) {
                String key = fieldNames.next();
                JsonNode valueNode = root.get(key);

                Map<String, String> translations = localizedStrings
                        .getOrDefault(key, new HashMap<>());

                if (valueNode.has("en")) {
                    translations.put("en", valueNode.get("en").asText());
                }
                if (valueNode.has("vi")) {
                    translations.put("vi", valueNode.get("vi").asText());
                }

                localizedStrings.put(key, translations);
            }

            System.out.println("Loaded " + file.getName());
        } catch (Exception e) {
            System.out.println("Failed to load " + file.getName());
            e.printStackTrace();
        }
    }

    public static String getCurrentLanguage() {
        return currentLanguage;
    }

    public static void reset() {
        localizedStrings.clear();
        isInitialized = false;
    }
}
