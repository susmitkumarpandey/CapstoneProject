package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void checkout() {
        try {
            // Wait until checkout button is clickable
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
            button.click();
            System.out.println("✅ Proceeded to checkout page successfully.");
        } catch (Exception e) {
            System.out.println("⚠️ Checkout button not found or clickable. Possible popup interference.");
            e.printStackTrace();
        }
    }
}
