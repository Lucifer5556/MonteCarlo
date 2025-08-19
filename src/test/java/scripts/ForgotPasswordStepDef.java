package scripts;

import genericeLibraries.BaseClass;
import pom.ForgotPasswordPage;
import pom.Homepage;
import io.cucumber.java.en.*;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;

public class ForgotPasswordStepDef extends BaseClass {
    Homepage homepage;
    ForgotPasswordPage forgotPasswordPage;

    @Given("User launch the application")
    public void user_launch_the_application() throws FileNotFoundException, IOException {
        openApp();
    }
    

    @And("User clicks on login icon")
    public void user_clicks_on_login_icon() {
        homepage = new Homepage(driver);
        homepage.clickLoginIcon();
    }

    @And("User clicks on Forgot Password link")
    public void user_clicks_on_forgot_password_link() {
        forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickForgotPasswordLink();
    }

    @When("User enters registered email {string}")
    public void user_enters_registered_email(String email) {
        forgotPasswordPage.enterEmail(email);
    }

    @And("User clicks on submit button")
    public void user_clicks_on_submit_button() throws InterruptedException {
        forgotPasswordPage.clickSubmit();
    }

    @Then("Password reset confirmation message should be displayed")
    public void confirmation_message_should_be_displayed() throws IOException {
        String expected = "An e-mail has been sent to your address with instructions to recover your password.";
        String actual = forgotPasswordPage.getConfirmationMessage();
        Assert.assertEquals(actual, expected, "Confirmation message mismatch");
        closeApp();
    }
}
