package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By zipCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By checkoutHeader = By.xpath("//span[text()='Checkout: Your Information']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void typeSlowly(WebElement element, String text) {
        element.clear();
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            try {
                Thread.sleep(150); // slows down typing to avoid Edge focus issues
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void enterCheckoutInformation(String firstName, String lastName, String zipCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutHeader));

        WebElement first = wait.until(ExpectedConditions.elementToBeClickable(firstNameField));
        WebElement last = wait.until(ExpectedConditions.elementToBeClickable(lastNameField));
        WebElement zip = wait.until(ExpectedConditions.elementToBeClickable(zipCodeField));

        // Fix for Edge losing focus: click each field before typing
        first.click();
        typeSlowly(first, firstName);

        last.click();
        typeSlowly(last, lastName);

        zip.click();
        typeSlowly(zip, zipCode);

        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void finishOrder() {
        try {
            WebElement finishBtn = wait.until(ExpectedConditions.elementToBeClickable(finishButton));
            finishBtn.click();
        } catch (Exception e) {
            System.out.println("⚠️ Retry clicking Finish due to Edge timing issue");
            WebElement finishBtn = driver.findElement(finishButton);
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", finishBtn);
        }
    }
}
