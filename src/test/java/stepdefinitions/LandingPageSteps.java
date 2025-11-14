package stepdefinitions;

import com.pages.LandingPage;
import com.pages.LoginPage;
import io.cucumber.datatable.DataTable;
import com.qa.factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;

import java.util.List;
import java.util.Map;

public class LandingPageSteps {

    private LandingPage landingPage;
    private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private String landingPageActualTitle;

    @Given("User is already logged into the application")
    public void user_is_already_logged_into_the_application(DataTable dataTable) {
        List<Map<String,String>> credentialLists = dataTable.asMaps();
        String userName = credentialLists.get(0).get("username");
        String password = credentialLists.get(0).get("password");

        DriverFactory.getDriver().get("https://ui.freecrm.com/");
        landingPage = loginPage.doLogin(userName,password);

    }
    @Given("user is on landing page")
    public void user_is_on_landing_page() {
        String title = landingPage.getLandingPageTitle();
    }
    @Then("user gets different tabs")
    public void user_gets_different_tabs(DataTable expectedTabsList) {
        List<String> actualTabsList = landingPage.getTabsList();
        System.out.println("Expected tabs list is : "+expectedTabsList);
        Assert.assertTrue(expectedTabsList.asList().containsAll(actualTabsList));
    }
    @Then("landing page tab count is {int}")
    public void landing_page_tab_count_is(Integer expectedTabsCount) {
        Integer actualTabsCount = landingPage.getTabsTotalCount();
        System.out.println("Number of tabs in landing page is: "+actualTabsCount);
        Assert.assertEquals(actualTabsCount,expectedTabsCount);
    }

}
