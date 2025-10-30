package testcases;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import utils.BrowserStackSetup;   // your existing browser file
import utils.Constant;           // your existing constant file

public class WebAppAndroidTest {

    private AppiumDriver<MobileElement> driver;

    @BeforeTest
    public void setUp() {
        // Use your existing BrowserStackSetup factory
        driver = BrowserStackSetup.createDriver("android");
        // Open app URL from your Constant or ConfigReader
        driver.get(Constant.APP_URL);
        System.out.println("🌐 Opened " + Constant.APP_URL + " on Android");
    }

    @Test
    public void testLoginAndroid() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 25); // selenium3 style

            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            System.out.println("🌐 Page loaded on Android");

            // multi-locator strategy for username
            By[] usernameLocators = {
                By.name("username"),
                By.xpath("//input[@placeholder='Username']"),
                By.xpath("//input[contains(@name,'user')]"),
                By.xpath("//input[contains(@id,'user')]")
            };

            MobileElement username = null;
            for (By loc : usernameLocators) {
                try {
                    username = (MobileElement) wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
                    System.out.println("✅ Android: found username using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (username == null) throw new Exception("Username field NOT found (Android)");

            // password
            By[] passwordLocators = {
                By.name("password"),
                By.xpath("//input[@placeholder='Password']"),
                By.xpath("//input[contains(@type,'password')]")
            };

            MobileElement password = null;
            for (By loc : passwordLocators) {
                try {
                    password = (MobileElement) wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
                    System.out.println("✅ Android: found password using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (password == null) throw new Exception("Password field NOT found (Android)");

            // login button
            By[] loginLocators = {
                By.xpath("//button[contains(.,'Login')]"),
                By.xpath("//button[normalize-space()='Login']"),
                By.xpath("//input[@type='submit']"),
                By.xpath("//button[contains(@class,'orangehrm-login-button')]")
            };

            MobileElement loginBtn = null;
            for (By loc : loginLocators) {
                try {
                    loginBtn = (MobileElement) wait.until(ExpectedConditions.elementToBeClickable(loc));
                    System.out.println("✅ Android: found login button using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (loginBtn == null) throw new Exception("Login button NOT found (Android)");

            // interact
            username.clear();
            username.sendKeys("Admin");
            password.clear();
            password.sendKeys("admin123");
            loginBtn.click();

            System.out.println("🎉 Android: login clicked");

            // mark session passed
            driver.executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"passed\",\"reason\":\"Android login succeeded\"}}"
            );

        } catch (Exception e) {
            System.err.println("❌ Android test failed: " + e.getMessage());
            e.printStackTrace();
            try {
                driver.executeScript(
                    "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"failed\",\"reason\":\"" 
                    + e.getMessage().replace("\"","'") + "\"}}"
                );
            } catch (Exception ignore) {}
            // rethrow if you want TestNG to mark as failure:
            throw new RuntimeException(e);
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 Android session closed.");
        }
    }
}
