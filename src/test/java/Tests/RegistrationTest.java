package Tests;
import Pages.RegistrationPage;
import Base.BaseTest;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(AllureTestNg.class)
public class RegistrationTest extends BaseTest {
    @Test
    public void registerWithoutNameTest() {
        RegistrationPage reg = new RegistrationPage(driver);
        reg.clickRegister();
        Assert.assertTrue(reg.isOnRegistrationPage(), "Not on registration page");
        reg.fillFormWithoutName(
                "test@test.com",
                "01012345678",
                "12345678"
        );
        reg.clickSubmit();
        String actualError = reg.getNameErrorMessage();
        Assert.assertTrue(actualError.contains("الاسم"),
                "Error message not displayed");
    }
}