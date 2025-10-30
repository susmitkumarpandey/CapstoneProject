package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import utils.CSVUtils;

import java.util.List;
import java.util.Map;

public class PlaceOrderTest {

    WebDriver driver;

    // 🔹 Data Provider: Reads test data from CSV
    @DataProvider(name = "orderData")
    public Object[][] orderData() {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testdata/orders.csv";

        java.io.File file = new java.io.File(filePath);
        if (!file.exists()) {
            filePath = System.getProperty("user.dir") + "/resources/testdata/orders.csv";
            System.out.println("⚠️ Using fallback path: " + filePath);
        }

        if (!new java.io.File(filePath).exists()) {
            System.err.println("❌ CSV File not found at: " + filePath);
            return new Object[0][0];
        }

        List<Map<String, String>> data = CSVUtils.readCSV(filePath);
        Object[][] testData = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            testData[i][0] = data.get(i);
        }
        return testData;
    }

    // 🔹 Main Test Case
    @Test(dataProvider = "orderData")
    public void testPlaceOrder(Map<String, String> data) throws InterruptedException {
        String browser = data.get("Browser");
        setup(browser);

        driver.get("https://www.saucedemo.com/");

        // ✅ Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(data.get("Username"), "secret_sauce");

        // ✅ Home Page
        HomePage homePage = new HomePage(driver);
        homePage.addToCart(data.get("Item1"));
        homePage.addToCart(data.get("Item2"));
        homePage.goToCart();

        // ✅ Cart Page
        CartPage cartPage = new CartPage(driver);
        cartPage.checkout();

        // ✅ Checkout Page
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInformation(
                data.get("CheckoutFirstName"),
                data.get("CheckoutLastName"),
                data.get("ZipCode")
        );

        checkoutPage.finishOrder();

        // ✅ Verify order success by checking for "Thank you" message
        boolean success = driver.getPageSource().contains("Thank you for your order!");
        Assert.assertTrue(success, "❌ Order was not successful!");

        // ✅ Logout from burger menu if available
        try {
            driver.findElement(org.openqa.selenium.By.id("react-burger-menu-btn")).click();
            driver.findElement(org.openqa.selenium.By.id("logout_sidebar_link")).click();
            System.out.println("✅ Logged out successfully");
        } catch (Exception e) {
            System.out.println("⚠️ Logout skipped (menu not visible): " + e.getMessage());
        }

        driver.quit();
    }

    // 🔹 Browser Setup
    public void setup(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-infobars");
            options.addArguments("--start-maximized");
            options.addArguments("--no-default-browser-check");
            options.addArguments("--disable-autofill-keyboard-accessory-view");
            options.addArguments("--incognito");

            options.setExperimentalOption("prefs", Map.of(
                    "credentials_enable_service", false,
                    "profile.password_manager_enabled", false,
                    "profile.password_manager_leak_detection", false
            ));

            driver = new ChromeDriver(options);
            System.out.println("🚀 Running in Chrome");

        } else if (browser.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--no-default-browser-check");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-autofill-keyboard-accessory-view");
            options.addArguments("--inprivate");

            options.setExperimentalOption("prefs", Map.of(
                    "credentials_enable_service", false,
                    "profile.password_manager_enabled", false,
                    "profile.password_manager_leak_detection", false,
                    "autofill.profile_enabled", false,
                    "autofill.credit_card_enabled", false
            ));

            driver = new EdgeDriver(options);
            System.out.println("🚀 Running in Edge");

        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }
}
