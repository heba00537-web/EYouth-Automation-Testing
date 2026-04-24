package Tests;
import Pages.LoginPage;
import Base.BaseTest;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(AllureTestNg.class)
public class LoginTest extends BaseTest {
    @Test
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isOnLoginPage());
        loginPage.enterEmail("test@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }
    @Test
    public void emptyLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isOnLoginPage());
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isEmailRequiredMessageDisplayed(),
                "Email required message NOT displayed");
        Assert.assertTrue(loginPage.isPasswordRequiredMessageDisplayed(),
                "Password required message NOT displayed");
    }
}