package testdemo;

import org.testng.annotations.Test;

import basepkg.Demobase;

public class ProductTest extends Demobase {
	
	@Test
	public void laptop() throws Exception
	{
		product.laptopcart();
		Thread.sleep(2000);
		
		product.handleAlert();
		
		Thread.sleep(2000);
		
		product.isProductPageOpened();
		
	}

}
