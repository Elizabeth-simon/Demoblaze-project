package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SigninPage {
	WebDriver driver;
	
	@FindBy(id="signin2")
	WebElement signupbutton;
	
	@FindBy(id="sign-username")
	WebElement namerfield;
	
	@FindBy(id="sign-password")
	WebElement passwrdfield;
	
	@FindBy(id="//button[text()='Sign up']")
	WebElement signupbtn;
	public SigninPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	  public void loginpage(String user, String passwordss)
	  {
		  signupbutton.click();
		  namerfield.sendKeys(user);
		  passwrdfield.sendKeys(passwordss);
		  signupbtn.click();
	  }
}


