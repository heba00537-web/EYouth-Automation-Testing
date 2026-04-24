package Tests;
import Base.BaseTest;
import Pages.FooterPage;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(AllureTestNg.class)
public class SocialLinksTest extends BaseTest {
    @Test
    public void verifyFacebookLink() {
        FooterPage footer = new FooterPage(driver);
        String url = footer.openFacebook();
        Assert.assertTrue(url.contains("facebook.com"));
    }
    @Test
    public void verifyLinkedInLink() {
        FooterPage footer = new FooterPage(driver);
        String url = footer.openLinkedIn();
        Assert.assertTrue(url.contains("linkedin.com"));
    }

    @Test
    public void verifyInstagramLink() {
        FooterPage footer = new FooterPage(driver);
        String url = footer.openInstagram();
        Assert.assertTrue(url.contains("instagram.com"));
    }

    @Test
    public void verifyXLink() {
        FooterPage footer = new FooterPage(driver);
        String url = footer.openX();
        Assert.assertTrue(url.contains("x.com") || url.contains("twitter.com"));
    }
}