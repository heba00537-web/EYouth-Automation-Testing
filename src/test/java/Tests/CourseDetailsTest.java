package Tests;

import Pages.CourseDetailsPage;
import Pages.HomePage;
import Base.BaseTest;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(AllureTestNg.class)
public class CourseDetailsTest extends BaseTest {
    @Test
    public void showCourses() {
        CourseDetailsPage courses = new CourseDetailsPage(driver);
        // Actions
        courses.allCourses();
        courses.selectFirstCourse();
        // Assert
        Assert.assertTrue(courses.isCourseDetailsDisplayed());
    }
}
