package TestCase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.ShopPage;

public class ShopPage_Test extends Base{

	ShopPage shopPage;
	
	@Test
	public void Shorting() throws InterruptedException {
		
		shopPage = new ShopPage(driver);
		
		shopPage.ShopPage(); 
		
	}
	
}
