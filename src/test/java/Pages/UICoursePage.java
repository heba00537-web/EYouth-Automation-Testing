package Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class UICoursePage {
    WebDriver driver;
    WebDriverWait wait;
    // Locators
    private final By courseBtn = By.xpath("//a[text()='الدورات التدريبية']");
    private final By courseImg = By.xpath("//img[@alt='تحليل البيانات عبر Power BI']");
    private final By courseTitle = By.xpath("//h3[contains(text(),'تحليل البيانات عبر Power BI')]");
    private final By instructorName = By.xpath("//h6[contains(.,'محمود سراج')]");
    private final By subsBtn = By.xpath("//button[contains(.,'اشترك الآن')]");
    private final By firstCourseTitle = By.xpath("(//h3)[1]");

    public UICoursePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    // Assertions helpers
    public boolean isCourseImageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(courseImg)).isDisplayed();
    }

    public boolean isCourseTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(courseTitle)).isDisplayed();
    }

    public boolean isInstructorNameDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(instructorName)).isDisplayed();
    }

    public boolean isSubscribeButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subsBtn)).isDisplayed();
    }

    public void clickCoursesButton() {
        wait.until(ExpectedConditions.elementToBeClickable(courseBtn)).click();
    }
public String subscribeToCourse() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(firstCourseTitle));
    java.util.List<WebElement> courses = driver.findElements(By.xpath("//h3"));
    String title = courses.get(0).getText();
    driver.findElements(firstCourseTitle).get(0).click();
    wait.until(ExpectedConditions.urlContains("/courses"));
    By subscribeBtnNew = By.xpath("//button[contains(.,'اشترك') or contains(.,'Subscribe')]");
    WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(subscribeBtnNew));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
    try {
        btn.click();
    } catch (Exception e) {
        btn = wait.until(ExpectedConditions.elementToBeClickable(subscribeBtnNew));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }
    return title;
}
}