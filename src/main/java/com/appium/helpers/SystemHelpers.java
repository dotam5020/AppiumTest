package com.appium.helpers;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class SystemHelpers {
    public enum PlatformDevice {
        IOS("ios"),
        ANDROID("android");

        private final String value;
        PlatformDevice(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    public static String getCurrentDir() {
        String current = System.getProperty("user.dir") + File.separator;
        return current;
    }

    public static void createFolder(String path) {
        File file = new File(path);
        String result = null;

        int lengthSum = path.length();
        int lengthSub = path.subSequence(0, path.lastIndexOf("/")).length();

        result = path.substring(lengthSub, lengthSum);

        if (!file.exists()) {
            file.mkdir();
            System.out.println("Folder " + file.getName() + "created: " + path);
        } else {
            System.out.println("Folder already created");
        }
    }

    public static void killProcessOnPort(String port) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            //windows
            if (os.contains("win")) {
                String command = "cmd /c netstart -ano | findstr:" + port;
                Process process = Runtime.getRuntime().exec(command);
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line = reader.readLine();

                if (line != null && !line.trim().isEmpty()) {
                    String[] token = line.trim().split("\\s+");
                    String pid = token[token.length - 1];
                    System.out.println("Found process with PID: " + pid + "on port " + port);
                    //kill the process
                    Runtime.getRuntime().exec("taskkill /F /PID " + pid).waitFor();
                    System.out.println("#### Successfully killed process "+ pid + "on port " + port);
                } else {
                    System.out.println("no process found on port " + port + ".");
                }
                reader.close();
            } else if (os.contains("mac")) { //mac
                String command =  "lsof -t -i:" + port;
                Process process = Runtime.getRuntime().exec(command);
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String pid = reader.readLine();
                if (pid != null && !pid.trim().isEmpty()) {
                    System.out.println("Found process with PID: "+ pid + "on port" + port);
                    //kill the process
                    Runtime.getRuntime().exec("Kill -9" + pid).waitFor();
                    System.out.println("#### Successfully killed process "+ pid + "on port " + port);
                } else {
                    System.out.println("no process found on port " + port + ".");
                }
                reader.close();
            } else {
                System.out.println("Unsupported operating system: "+ os);
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void startAppiumWithPlugins(PlatformDevice platformDevice, String server, String port) {
        ProcessBuilder processBuilder = new ProcessBuilder(
                "appium",
                "-a", server,
                "-p", port,
                "-ka","800",
                "--use-plugins","appium-reporter-plugin,element-wait,gestures,device-farm,appium-dashboard",
                "-pa","/",
                "--plugin-device-farm-platform", platformDevice.getValue()
        );
        processBuilder.redirectErrorStream(true);

        try {
            Process process = processBuilder.start();
            System.out.println("Appium server started with " + platformDevice.getValue().toUpperCase() + "plugins on port" + port);
            //get log debug appium
            new Thread(() -> {
                try(BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        System.out.println(line);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
