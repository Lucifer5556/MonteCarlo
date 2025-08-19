package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class Registration extends BasePage {

    public Registration(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[text()='Sign Up']")
    private WebElement signupTab;

    @FindBy(name = "customer[first_name]")
    private WebElement firstNameField;

    @FindBy(name = "customer[last_name]")
    private WebElement lastNameField;

    @FindBy(name = "customer[note][Birthday]")
    private WebElement dobField;

    @FindBy(name = "customer[email]")
    private WebElement emailField;

    @FindBy(name = "customer[note][Phone]")
    private WebElement mobileField;

    @FindBy(name = "customer[note][Gender]")
    private WebElement genderDropdown;

    @FindBy(name = "customer[password]")
    private WebElement passwordField;

    @FindBy(xpath = "//span[contains(text(),'Create account')]")
    private WebElement createAccountButton;

    /** Clicks on the Sign Up tab */
    public void clickSignupTab() {
        signupTab.click();
    }

    public void enterFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void enterDob(String dob) {
        dobField.clear();
        dobField.sendKeys(dob);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterMobile(String mobile) {
        mobileField.clear();
        mobileField.sendKeys(mobile);
    }

    public void selectGender(String gender) {
        Select select = new Select(genderDropdown);
        select.selectByVisibleText(gender);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickCreateAccount() {
        createAccountButton.click();
    }
}
