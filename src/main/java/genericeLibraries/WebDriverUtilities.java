package genericeLibraries;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtilities {
	
	public static void dropDown(WebElement dropDown, String text) {
		Select s = new Select(dropDown);
		s.selectByVisibleText(text);
	}
	
	public static void mouseHover(WebDriver driver, WebElement ele) {
		Actions a = new Actions(driver);
		a.moveToElement(ele).perform();
	}
	
	public static void rightClick(WebDriver driver, WebElement ele) {
		Actions a = new Actions(driver);
		a.contextClick(ele).perform();
	}
	
	public static void doubleClick(WebDriver driver, WebElement ele) {
		Actions a = new Actions(driver);
		a.doubleClick(ele).perform();
	}
	
	public static void dragandDrop(WebDriver driver, WebElement ele) {
		Actions a = new Actions(driver);
		a.dragAndDrop(ele, ele).perform();
	}
	
	public static void switchFrame(WebDriver driver) {
		driver.switchTo().defaultContent();
	}
	
	public static void alertpopupDissmiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
		
	}
	
	public static void scroll(WebDriver driver, WebElement ele) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", ele);
	}


}
