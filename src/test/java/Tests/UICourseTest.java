package Tests;
import Base.BaseTest;
import Pages.UICoursePage;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(AllureTestNg.class)
public class UICourseTest extends BaseTest {

    @Test
    public void verifyCourseCardUI() {
        UICoursePage coursePage = new UICoursePage(driver);
        //click course button
        coursePage.clickCoursesButton();
        // Assert UI elements exist
        Assert.assertTrue(coursePage.isCourseImageDisplayed(), "Course image is NOT displayed");
        Assert.assertTrue(coursePage.isCourseTitleDisplayed(), "Course title is NOT displayed");
        Assert.assertTrue(coursePage.isInstructorNameDisplayed(), "Instructor name is NOT displayed");
        Assert.assertTrue(coursePage.isSubscribeButtonDisplayed(), "Subscribe button is NOT displayed");
    }
}