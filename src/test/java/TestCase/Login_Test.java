package TestCase;

import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.login;

public class Login_Test extends Base {
	login loginPage;

	@Test 
	public void Login() throws InterruptedException {
		loginPage = new login(driver);
		loginPage.logininvalidUser();
		loginPage.loginvalidUser();
	}
	
}
