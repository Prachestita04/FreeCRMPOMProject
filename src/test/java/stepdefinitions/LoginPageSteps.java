package stepdefinitions;

import com.pages.LoginPage;
import com.qa.factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class LoginPageSteps {

    private static String actualTitle;
    private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @Given("user is on login page")
    public void user_is_on_login_page() {
        DriverFactory.getDriver().get("https://ui.freecrm.com/");
    }

    @When("user gets the title of the page")
    public void user_gets_the_title_of_the_page() {
      actualTitle = loginPage.getLoginPageTitle();
        System.out.println("Login page title is: "+actualTitle);
    }
    @Then("page title should be {string}")
    public void page_title_should_be(String expectedTitle) {
       Assert.assertEquals(actualTitle,expectedTitle);
    }
    @When("user enters username {string}")
    public void user_enters_username(String uname) {
        loginPage.enterUsername(uname);
    }
    @When("user enters password {string}")
    public void user_enters_password(String pass) {
        loginPage.enterPassword(pass);
    }
    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.clickOnLogin();
    }
    @Then("forgot password link should be displayed")
    public void forgot_password_link_should_be_displayed() {
        Assert.assertTrue(loginPage.isForgotPasswordLinkExists());
    }

}
