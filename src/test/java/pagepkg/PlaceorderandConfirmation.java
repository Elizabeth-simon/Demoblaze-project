package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class PlaceorderandConfirmation {
	WebDriver driver;
	
	  @FindBy(xpath = "//a[text()='Cart']")
	    WebElement cartbtn;
	  
	  @FindBy(xpath = "//button[text()='Place Order']")
	  WebElement placeorderbtn;
	  
	@FindBy (id="name")
	WebElement Placeordername;
	
	@FindBy (id="country")
	WebElement Placeordercountry;
	
	@FindBy (id="city")
	WebElement Placeordercity;
	
	@FindBy (id="card")
	WebElement Placeordercard;
	
	@FindBy (id="month")
	WebElement Placeordermonth;
	
	@FindBy (id= "year")
	WebElement Placeorderyear;
	
	@FindBy (xpath="//button[text()='Purchase']")
	WebElement Purchasebutton;
	
	//----Confirmation
	
	@FindBy (xpath="//h2[text()='Thank you for your purchase!']")
	WebElement confirmorder;
	
	@FindBy (xpath="//p[@class='lead text-muted ']")
	WebElement confirmpath;
	
	@FindBy (xpath="//button[text()='OK']")
	WebElement confirmok;
	
	public PlaceorderandConfirmation(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void cartbuttoncl()
	{
		cartbtn.click();
	}
	public void placeorderbtncl()
	{
		placeorderbtn.click();
	}
	public void orderplaced(String username,String rajyam, String cty, String crd, String mnth, String yrs) throws Exception
	{
		Thread.sleep(2000);
		Placeordername.sendKeys(username);
		Thread.sleep(2000);
		Placeordercountry.sendKeys(rajyam);
		Thread.sleep(2000);
		Placeordercity.sendKeys(cty);
		Thread.sleep(2000);
		Placeordercard.sendKeys(crd);
		Thread.sleep(2000);
		Placeordermonth.sendKeys(mnth);
		Thread.sleep(2000);
		Placeorderyear.sendKeys(yrs);
		
	}
	
	public void purchaseorder()
	{
		Purchasebutton.click();
	}
	
	
	public boolean isOrderSuccessful() 
	{
        return confirmorder.isDisplayed();
    }

    public String getConfirmationDetails() 
    {
        return confirmok.getText();
}
    public void confirmed()
    {
    	confirmok.click();
    }
}
