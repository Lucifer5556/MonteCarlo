package scripts;

import genericeLibraries.BaseClass;
import io.cucumber.java.en.*;
import pom.Homepage;
import pom.Registration;

public class UserRegistration extends BaseClass {
    Homepage homepage;
    Registration registration;

    @Given("user launches the application")
    public void launchApp() throws Exception {
        openApp();
    }

    @When("user clicks on login icon")
    public void clickLoginIcon() {
        homepage = new Homepage(driver);
        homepage.clickLoginIcon();
    }

    @And("user navigates to Sign Up")
    public void navigateToSignup() throws InterruptedException {
        registration = new Registration(driver);
        registration.clickSignupTab();
        
    }

    @And("user enters valid registration details")
    public void enterValidDetails() {
        registration.enterFirstName("John");
        registration.enterLastName("Doe");
        registration.enterDob("04-08-1999");
        registration.enterEmail("john"+ System.currentTimeMillis() +"@test.com");
        registration.enterMobile("9876543210");
        registration.selectGender("Male");
        registration.enterPassword("Password123");
        registration.clickCreateAccount();
    }

    @Then("account should be created successfully")
    public void validateAccountCreation() throws InterruptedException {
        closeApp();
    }
}
