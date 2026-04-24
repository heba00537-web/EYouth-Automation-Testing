package Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class CourseDetailsPage  {
    WebDriver driver;
    WebDriverWait wait;
    // Locators
    private final By courseBtn = By.xpath("//a[text()=\"الدورات التدريبية\"]");
    private final By firstCourse = By.xpath("//h3[text()=\"تحليل البيانات عبر Power BI\"]");
    private final By courseContentDetail = By.xpath("//h3[text()=\"محتوى الدورة\"]");
    // Constructor
    public CourseDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    //actions
    public void allCourses() {
        wait.until(ExpectedConditions.elementToBeClickable(courseBtn)).click();
    }
    public void selectFirstCourse() {
        WebElement course = wait.until(ExpectedConditions.visibilityOfElementLocated(firstCourse));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", course);
        wait.until(ExpectedConditions.elementToBeClickable(course));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", course);
    }
    // Assertion
    public boolean isCourseDetailsDisplayed() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(courseContentDetail));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.isDisplayed();
    }
}
