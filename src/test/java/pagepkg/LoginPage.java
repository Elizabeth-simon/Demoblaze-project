package pagepkg;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(id="login2")
	WebElement loginmenu;
	
	@FindBy(id="loginusername")
	WebElement usernamefield;
	
	@FindBy(id="loginpassword")
	WebElement password;
	
	@FindBy(xpath="//button[text()='Log in']")
	WebElement loginbutton;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	public void loginalert() {
	    try {
	        wait.until(ExpectedConditions.alertIsPresent());
	        Alert alert = driver.switchTo().alert();
	        System.out.println("Alert text: " + alert.getText());
	        alert.accept();
	    } catch (Exception e) {
	        
	        System.out.println("No alert present. Login successful.");
	    }
	}
	public void loginclick()
	{
		  loginmenu.click();
	}
	
	public void loginbtn()
	{
		loginbutton.click();
	}
	
		
	  public void loginpage(String name, String pass)
	  {
		 
		  wait.until(ExpectedConditions.visibilityOf(usernamefield));
		  usernamefield.clear();
		  usernamefield.sendKeys(name);
		  password.clear();
		  password.sendKeys(pass);
	  }
}