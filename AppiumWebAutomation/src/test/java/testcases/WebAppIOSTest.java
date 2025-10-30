package testcases;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import utils.BrowserStackSetup;   // your existing browser file
import utils.Constant;           // your existing constant file

public class WebAppIOSTest {

    private AppiumDriver<MobileElement> driver;

    @BeforeTest
    public void setUp() {
        driver = BrowserStackSetup.createDriver("ios");
        driver.get(Constant.APP_URL);
        System.out.println("🌐 Opened " + Constant.APP_URL + " on iOS");
    }

    @Test
    public void testLoginIOS() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 25); // selenium3 style
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            System.out.println("🌐 Page loaded on iOS");

            // username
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
                    System.out.println("✅ iOS: found username using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (username == null) throw new Exception("Username field NOT found (iOS)");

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
                    System.out.println("✅ iOS: found password using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (password == null) throw new Exception("Password field NOT found (iOS)");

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
                    System.out.println("✅ iOS: found login button using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (loginBtn == null) throw new Exception("Login button NOT found (iOS)");

            // interact
            username.clear();
            username.sendKeys("Admin");
            password.clear();
            password.sendKeys("admin123");
            loginBtn.click();

            System.out.println("🎉 iOS: login clicked");

            driver.executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"passed\",\"reason\":\"iOS login succeeded\"}}"
            );

        } catch (Exception e) {
            System.err.println("❌ iOS test failed: " + e.getMessage());
            e.printStackTrace();
            try {
                driver.executeScript(
                    "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"failed\",\"reason\":\"" 
                    + e.getMessage().replace("\"","'") + "\"}}"
                );
            } catch (Exception ignore) {}
            throw new RuntimeException(e);
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 iOS session closed.");
        }
    }
}
