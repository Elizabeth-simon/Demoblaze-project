package pagepkg;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage{
	WebDriver driver;
	 @FindBy(xpath = "//a[text()='Phones']")
	WebElement demophones;
	
	 @FindBy(xpath = "//a[text()='Laptops']")
	 WebElement demolaptops;
	 
	 @FindBy(xpath ="//a[text()='Monitors']")
	 WebElement demoMonitor;
	 
	 @FindBy(tagName = "a")
	    List<WebElement> allLinks;
	 
	 public HomePage(WebDriver driver)
	 {
		 this.driver =driver;
		 PageFactory.initElements(driver,this);
	 }
	
	 //---actions---
	 
	 public void clickphones()
	 {
		 demophones.click();
	 }
	 
	 public void laptopclicks()
	 {
		 demolaptops.click();
	 }
	 
	 public void monitorsclick()
	 {
		 demoMonitor.click();
	 }
	 
	 
}