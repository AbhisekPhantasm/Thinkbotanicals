package TestCase;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.Register;
import Pages.login;

public class Register_Test extends Base{

	Register registerPage;
	
	@Test
	public void Register() throws InterruptedException {
		registerPage = new Register(driver);
		registerPage.registerAlreadyUser();
		registerPage.registerValidUser();
	}
	
	
	
}
