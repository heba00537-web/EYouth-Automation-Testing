package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class HomePage {
    WebDriver driver;
    WebDriverWait wait;
    // Locators
    private final By searchInput = By.xpath("//input[@type='search']");
    private final By resultTitle = By.xpath("//h1[@class='text-3xl font-semibold text-white']");
    private final By searchResult = By.xpath("//a[@href=\"/ar/courses/how-to-join-a-bank\"] ");
    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }
    // Search action
    public void search(String keyword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).sendKeys(keyword);
    }
    public void openSearchResult() {

        WebElement result = wait.until(
                ExpectedConditions.elementToBeClickable(searchResult)
        );

        result.click();
    }
    // Explicit wait AFTER search
    public String getSearchResultText() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(resultTitle)
        ).getText();
    }

    // Assertion
    public boolean isSearchResultCorrect(String expectedText) {
        String actualText = getSearchResultText();
        return actualText.contains(expectedText);
    }

}
