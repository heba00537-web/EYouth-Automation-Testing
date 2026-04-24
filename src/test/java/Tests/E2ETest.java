package Tests;
import Base.BaseTest;
import Pages.CartPage;
import Pages.LoginPage;
import Pages.UICoursePage;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(AllureTestNg.class)
public class E2ETest extends BaseTest {
    @Test
    public void verifyCourseAppearsInCartAfterSubscribe() {
        LoginPage loginPage = new LoginPage(driver);
        UICoursePage coursePage = new UICoursePage(driver);
        CartPage cartPage = new CartPage(driver);
        // Login
        loginPage.clickLogin();
        loginPage.enterEmail("alaa.ma17122002@gmail.com");
        loginPage.enterPassword("A1712m$123");
        loginPage.clickSubmit();
        //Open Courses
        coursePage.clickCoursesButton();
        //Subscribe
        String selectedCourse = coursePage.subscribeToCourse();
        // Open Cart
        cartPage.openCart();
        //Assert
        Assert.assertTrue(
                cartPage.isCourseInCart(selectedCourse),
                "Course NOT found in Cart"
        );
    }
}