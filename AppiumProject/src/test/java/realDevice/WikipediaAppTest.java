package realDevice;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.remote.DesiredCapabilities;

public class WikipediaAppTest {

    private AppiumDriver<MobileElement> driver;

    // BrowserStack credentials
    public static final String USERNAME = "anshumandas_d0wYlO";
    public static final String ACCESS_KEY = "EzpTpMUo8uVyAfLG5Pak";
    public static final String HUB_URL = "http://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";

    // Pre-uploaded app ID
    private static final String APP_ID ="bs://25e25b893942a736b22400e6da10d48c548e9b92";

    @BeforeTest
    public void setUp() {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            // Set the uploaded app
            caps.setCapability("app", APP_ID);

            // BrowserStack options
            Map<String, Object> bstackOptions = new HashMap<>();
            bstackOptions.put("deviceName", "Google Pixel 7");
            bstackOptions.put("osVersion", "13.0");
            bstackOptions.put("projectName", "Wikipedia Appium Test");
            bstackOptions.put("buildName", "BrowserStack Cloud Test");
            bstackOptions.put("sessionName", "Wikipedia App Search Test");

            caps.setCapability("bstack:options", bstackOptions);
            caps.setCapability("platformName", "android");
            caps.setCapability("automationName", "UiAutomator2");

            driver = new AppiumDriver<>(new URL(HUB_URL), caps);
            System.out.println("✅ Connected to BrowserStack and app launched successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Driver initialization failed!");
        }
    }

    @Test
    public void wikipediaSearchTest() throws InterruptedException {
        System.out.println("🔍 Starting Wikipedia search test...");

        // Wait for app to load
        Thread.sleep(5000);

        // Tap on the search bar
        MobileElement searchBar = driver.findElement(By.id("org.wikipedia.alpha:id/search_container"));
        searchBar.click();

        // Enter search query
        MobileElement searchInput = driver.findElement(By.id("org.wikipedia.alpha:id/search_src_text"));
        searchInput.sendKeys("BrowserStack");
        System.out.println("✅ Search query entered: BrowserStack");

        Thread.sleep(2000);

        // Click on the first search result
        MobileElement firstResult = driver.findElement(By.xpath("(//android.widget.TextView)[1]"));
        firstResult.click();
        System.out.println("✅ Opened first Wikipedia result successfully.");

        // Mark session as passed on BrowserStack
        driver.executeScript(
            "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"passed\",\"reason\":\"Search executed successfully\"}}"
        );
    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        System.out.println("⏳ Waiting 5 seconds before closing the session...");
        Thread.sleep(5000);
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 Test finished. BrowserStack session closed.");
        }
    }
}
