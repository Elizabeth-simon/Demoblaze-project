package pagepkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProductPage {

    WebDriver driver;

    @FindBy(xpath="//a[text()='Sony vaio i5']")
    WebElement laptopbtn;

    @FindBy(xpath = "//a[text()='Add to cart']")
    WebElement productTitle;
    @FindBy(xpath = "//*[@id=\"tbodyid\"]/div[2]/div/a")
    WebElement addtocart;

    public ProductPage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void laptopcart() 
    {
        laptopbtn.click();
    }
    public void handleAlert() {
        try {
        	addtocart.click();
           Thread.sleep(2000);
           
            Alert alert = driver.switchTo().alert();
            System.out.println("Add to cart alert: " + alert.getText());
            alert.accept();
        } catch (Exception e) {
            System.out.println("No alert after add to cart");
        }
    }

    public boolean isProductPageOpened() {
        return productTitle.isDisplayed();
    }
}
