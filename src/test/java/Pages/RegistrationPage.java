package Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class RegistrationPage {
    WebDriver driver;
    WebDriverWait wait;
    // Locators
    private final By registerBtn = By.xpath("//a[contains(text(),'حساب جديد')]");
    private final By nameInput = By.id("name");
    private final By emailInput = By.id("email");
    private final By phoneInput = By.id("phone");
    private final By passwordInput = By.id("password");
    private final By confPassInput = By.id("confirm_password");
    private final By checkTerms = By.id("terms");
    private final By submitBtn = By.xpath("//button[@type='submit']");
    private final By nameRequiredWarn = By.xpath("//p[contains(text(),'الاسم')]");
    // Constructor
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }
    // Click Register
    public void clickRegister() {
        WebElement btn = wait.until(
                ExpectedConditions.presenceOfElementLocated(registerBtn)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        wait.until(ExpectedConditions.visibilityOf(btn));
        wait.until(ExpectedConditions.elementToBeClickable(btn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }
    // Page check
    public boolean isOnRegistrationPage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameInput)
        ).isDisplayed();
    }
    // Fill form WITHOUT name
    public void fillFormWithoutName(String email, String phone, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phone);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(confPassInput)).sendKeys(password);

        // FIXED checkbox click
        WebElement terms = wait.until(
                ExpectedConditions.presenceOfElementLocated(checkTerms)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", terms);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", terms);
    }
    // Submit form
    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
    }
    // Error message
    public String getNameErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameRequiredWarn)
        ).getText();
    }
}