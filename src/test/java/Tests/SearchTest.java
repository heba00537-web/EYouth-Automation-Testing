package Tests;
import Base.BaseTest;
import Pages.HomePage;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(AllureTestNg.class)
public class SearchTest extends BaseTest {
    @Test
    public void validSearchTest() {
        HomePage home = new HomePage(driver);
        String keyword = "كيف تنضم إلى البنك";
        // Action
        home.search(keyword);
        home.openSearchResult();
        // Assert
        Assert.assertTrue(
                home.isSearchResultCorrect(keyword),
                "Search result is NOT correct"
        );
    }
}