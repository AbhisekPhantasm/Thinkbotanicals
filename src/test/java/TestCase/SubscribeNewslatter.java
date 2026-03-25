package TestCase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.Contact;

public class SubscribeNewslatter extends Base{

	Contact contactPage;
	
	@Test
	public void subscribe() throws InterruptedException {
		
		contactPage = new Contact(driver);
		contactPage.Subscribe();
		contactPage.AlreadySubscribe();
		
	}
	
}
