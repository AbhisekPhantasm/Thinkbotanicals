package TestCase;

import java.util.Base64;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.Contact;
import Utils.ActionsUtils;

public class ContactPage_Test extends Base{
	
	Contact contactPage;
	
	@Test
	public void contactForm() throws InterruptedException {
		
		contactPage = new Contact(driver);	
		contactPage.ContactForm();	
		
	}
	
}
