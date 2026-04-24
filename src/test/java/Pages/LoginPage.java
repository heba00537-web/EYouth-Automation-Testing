package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    private final By loginBtn = By.xpath("//a[contains(text(),'تسجيل الدخول')]");
    private final By emailInput = By.id("email");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.xpath("//button[@type='submit' or contains(text(),'تسجيل الدخول')]");
    private final By errorMsg = By.xpath("//p[contains(text(),'لم يتم العثور على حساب نشط')]");
    private final By errorEmptyEmailMsg = By.xpath("//p[contains(text(),'البريد الإلكتروني مطلوب')]");
    private final By errorEmptyPasswordMsg = By.xpath("//p[contains(text(),'كلمة المرور مطلوبة')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickLogin() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
        } catch (Exception e) {
            driver.get("https://eyouthlearning.com/ar/auth/login");
        }
    }

    public boolean isOnLoginPage() {
        try {
            return wait.until(ExpectedConditions.urlContains("/auth/login"));
        } catch (Exception e) {
            return driver.getCurrentUrl().contains("/auth/login");
        }
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).clear();
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();
    }

    public boolean isErrorMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).isDisplayed();
    }

    public boolean isEmailRequiredMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorEmptyEmailMsg)).isDisplayed();
    }

    public boolean isPasswordRequiredMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorEmptyPasswordMsg)).isDisplayed();
    }
}