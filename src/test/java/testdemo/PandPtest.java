package testdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Demobase;

public class PandPtest extends Demobase
{
  @Test(priority=1)
  public void cartbutton() throws Exception
  {
	  po.cartbuttoncl();
	  po.placeorderbtncl();
	  po.orderplaced("Elz", "India", "Ekm", "sjgsj", "12", "2023");
	  Thread.sleep(2000);
	  po.purchaseorder();
	  Assert.assertTrue(po.isOrderSuccessful());
	  po.confirmed();
	  
  }
  
}
