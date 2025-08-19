package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage extends BasePage{
    public Homepage(WebDriver driver) {
        super(driver);
    }

    By loginIcon = By.xpath("//li/a/span[contains(text(),'Login/Signup')]");

    public void clickLoginIcon() {
        driver.findElement(loginIcon).click();
    }
}
