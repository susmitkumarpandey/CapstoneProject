package utils;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class BrowserStackSetup {

    public static AppiumDriver<MobileElement> createDriver(String platform) {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();
            Map<String, Object> bstackOptions = new HashMap<>();

            if (platform.equalsIgnoreCase("android")) {
                bstackOptions.put("deviceName", "Google Pixel 7");
                bstackOptions.put("osVersion", "13.0");
                caps.setCapability("browserName", "chrome");
            } else if (platform.equalsIgnoreCase("ios")) {
                bstackOptions.put("deviceName", "iPhone 14");
                bstackOptions.put("osVersion", "16");
                caps.setCapability("browserName", "safari");
            }

            bstackOptions.put("projectName", "OrangeHRM WebApp Automation");
            bstackOptions.put("buildName", "BrowserStack WebApp Build");
            bstackOptions.put("sessionName", platform + " Web Test");

            // ❌ REMOVE this line (causing schema validation error)
            // bstackOptions.put("browserstack.local", "false");

            caps.setCapability("bstack:options", bstackOptions);
            caps.setCapability("platformName", platform.equalsIgnoreCase("android") ? "android" : "ios");

            AppiumDriver<MobileElement> driver = new AppiumDriver<>(new URL(Constant.HUB_URL), caps);
            System.out.println("✅ " + platform + " session started successfully.");
            return driver;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("❌ " + platform + " driver initialization failed!");
        }
    }
}
