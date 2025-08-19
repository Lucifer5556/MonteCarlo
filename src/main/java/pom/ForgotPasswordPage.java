package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericeLibraries.BaseClass;

public class ForgotPasswordPage extends BaseClass{
	WebDriver driver;
    

    @FindBy(xpath = "//button[contains(text(),'   your password')]")
    private WebElement forgotPasswordLink;

    @FindBy(id = "customer[recover_email]")
    private WebElement emailField;

    @FindBy(xpath = "//button/span[contains(text(),'Recover')]")
    private WebElement submitButton;

    @FindBy(xpath = "//p[contains(text(),'An e-mail ')]") 
    private WebElement confirmationMessage;
    
    public ForgotPasswordPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    public void clickForgotPasswordLink() {
        forgotPasswordLink.click();
    }

    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }
}
