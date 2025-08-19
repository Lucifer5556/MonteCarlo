package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import genericeLibraries.BaseClass;

public class LoginPage extends BaseClass {
	WebDriver driver;

    @FindBy(name = "customer[email]")
    private WebElement emailField;

    @FindBy(name = "customer[password]")
    private WebElement passwordField;

    @FindBy(xpath = "//button/span[contains(text(),'Login')]")
    private WebElement loginButton;
    
    @FindBy(xpath = "//p[contains(text(),'Incorrect email or password.')]") 
    private WebElement errorMessageElement;
  
    @FindBy(xpath = "//li/a/span[contains(text(),\"Jay\")]") 
    private WebElement successMessageElement;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }
    
    public String getErrorMessage() {
        return errorMessageElement.getText(); 
    }

    public String getSuccessMessage() {
        return successMessageElement.getText(); 
    }
}
