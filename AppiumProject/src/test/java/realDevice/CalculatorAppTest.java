package realDevice;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class CalculatorAppTest {

    private AppiumDriver<MobileElement> driver;

    // BrowserStack credentials
    public static final String USERNAME = "susmitpandey_tU9XzZ";
    public static final String ACCESS_KEY = "3B73WpS8WxzK8spWsju9";
    public static final String HUB_URL = "http://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";

    // Calculator APK
    private static final String APP_ID = "bs://2bb11f786b0a91afd2a07df119f8c465528fda92";

    @BeforeTest
    public void setUp() {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("app", APP_ID);

            Map<String, Object> bstackOptions = new HashMap<>();
            bstackOptions.put("deviceName", "Google Pixel 7");
            bstackOptions.put("osVersion", "13.0");
            bstackOptions.put("projectName", "Calculator App Automation");
            bstackOptions.put("buildName", "BrowserStack Calculator Test");
            bstackOptions.put("sessionName", "Calculator Operations");

            caps.setCapability("bstack:options", bstackOptions);
            caps.setCapability("platformName", "android");
            caps.setCapability("automationName", "UiAutomator2");

            driver = new AppiumDriver<>(new URL(HUB_URL), caps);
            System.out.println("✅ Connected to BrowserStack and Calculator app launched successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Driver initialization failed!");
        }
    }

    @Test
    public void calculatorAdditionTest() throws InterruptedException {
        System.out.println("🔍 Starting Calculator addition test...");

        Thread.sleep(3000); // wait for app to load

        // Tap numbers and operation (update IDs after inspecting your APK)
        driver.findElement(By.id("com.google.android.calculator:id/digit_5")).click();
        driver.findElement(By.id("com.google.android.calculator:id/op_add")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_3")).click();
        driver.findElement(By.id("com.google.android.calculator:id/eq")).click();

        // Read result
        String result = driver.findElement(By.id("com.google.android.calculator:id/result_final")).getText();
        System.out.println("✅ Result of 5 + 3 = " + result);

        // Mark session as passed
        driver.executeScript(
            "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"passed\",\"reason\":\"Addition executed successfully\"}}"
        );
    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 Calculator test finished. BrowserStack session closed.");
        }
    }
}
