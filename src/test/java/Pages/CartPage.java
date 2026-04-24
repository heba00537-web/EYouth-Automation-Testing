package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }
    private final By cartBtn = By.xpath("//a[contains(@href,'/cart')]");

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartBtn)).click();
    }

    public boolean isCourseInCart(String courseName) {
        By dynamicCourse = By.xpath("//a[contains(text(),'" + courseName + "')]");
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(dynamicCourse)
        ).isDisplayed();
    }
}