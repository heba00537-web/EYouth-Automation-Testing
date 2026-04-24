package Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class FooterPage {
    WebDriver driver;
    WebDriverWait wait;
    // Locators
    private final By facebookIcon = By.xpath("//a[contains(@href,'facebook')]");
    private final By linkedinIcon = By.xpath("//a[contains(@href,'linkedin')]");
    private final By instagramIcon = By.xpath("//a[contains(@href,'instagram')]");
    private final By xIcon = By.xpath("//a[contains(@href,'x.com') or contains(@href,'twitter')]");

    // Constructor
    public FooterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    public String clickAndGetNewTabUrl(By locator) {

        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        // Scroll
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        // Wait clickable
        wait.until(ExpectedConditions.elementToBeClickable(element));

        // Click Using JS
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        // Switch tab
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        return driver.getCurrentUrl();
    }
    // Actions
    public String openFacebook() {
        return clickAndGetNewTabUrl(facebookIcon);
    }
    public String openLinkedIn() {
        return clickAndGetNewTabUrl(linkedinIcon);
    }
    public String openInstagram() {
        return clickAndGetNewTabUrl(instagramIcon);
    }
    public String openX() {
        return clickAndGetNewTabUrl(xIcon);
    }
}