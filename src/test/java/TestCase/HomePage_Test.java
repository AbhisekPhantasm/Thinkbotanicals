package TestCase;

import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.Homepage;

public class HomePage_Test extends Base {
	
	Homepage homePage;
	 
	@Test (priority = 1)
	public void homePageValidation() throws InterruptedException {

		 homePage = new Homepage(driver);
		 homePage.HomepageNavigation();
		 
	}
	
	@Test (priority = 2)
	public void footerValidation() throws InterruptedException{
		
		homePage = new Homepage(driver);
		homePage.footer();
		
	}
	
	
}
