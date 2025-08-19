package scripts;

import pom.Homepage;
import pom.LoginPage;
import genericeLibraries.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;


public class LoginStepDef extends BaseClass {
	Homepage homepage;
    LoginPage loginPage;

    @Given("User launches the application")
    public void user_launches_the_application() throws FileNotFoundException, IOException {
        openApp(); 
    }
    
    @Then("user click on login icon")
    public void clickLoginIcon() {
        homepage = new Homepage(driver);
        homepage.clickLoginIcon();
    }

    @When("User enters valid {string} and {string}")
    public void user_enters_valid_email_and_password(String email, String password) {
        loginPage = new LoginPage(driver);
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
    }

    @And("User clicks on the login button")
    public void user_clicks_on_the_login_button() throws InterruptedException {
        loginPage.clickLogin();
    }
    
    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        String expectedTitle = "Jay"; 
        String actualTitle = loginPage.getSuccessMessage();
        Assert.assertTrue(actualTitle.contains(expectedTitle), "Login failed!");
        
        closeApp();
    }

    @Then("Error message should be displayed")
    public void error_message_should_be_displayed() {
        String actualMessage = loginPage.getErrorMessage();
        String expectedMessage = "Incorrect email or password."; 
        Assert.assertEquals(actualMessage, expectedMessage, "Error message does not match!");
        
        closeApp();
    }
}
