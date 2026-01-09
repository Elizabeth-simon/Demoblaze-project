package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage
{
	WebDriver driver;
	
	@FindBy (xpath="//a[text()='Cart']") 
	WebElement Cartmenu;
	
	@FindBy (xpath = "//tbody/tr")
    List<WebElement> cartProducts;
	
	@FindBy (id="totalp")
	WebElement totalprice;
	
	@FindBy(xpath="//a[text()='Delete']") 
	WebElement deletebutton;
	
	@FindBy (xpath="\"//button[text()='Place Order']")
	WebElement placeorderbutton;
	
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void openCart()
	{
		Cartmenu.click();
	}
	
	public void getproducts()
	{
		cartProducts.size();
	}
	
	public void gettheprice()
	{
		totalprice.getText();
	}
	
	public void deletetheproduct()
	{
		deletebutton.click();
		
	}
	
	public void placeorder()
	{
		placeorderbutton.click();
	}
}