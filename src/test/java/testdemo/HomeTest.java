package testdemo;

import org.testng.annotations.Test;

import basepkg.Demobase;

public class HomeTest extends Demobase
{
	@Test (priority=0)
	public void homephone() throws Exception
	{
		home.clickphones();
		//Thread.sleep(2000);
		home.monitorsclick();
		//Thread.sleep(2000);
		home.laptopclicks();
		//Thread.sleep(2000);
	}
	

}
