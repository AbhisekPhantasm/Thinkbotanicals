package Pages;

import java.util.Iterator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v125.page.model.NavigatedWithinDocument;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class login {
	
	protected WebDriver driver;
	private ActionsUtils actionsUtils;
	private WebDriverWait wait;
	
	public login(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		actionsUtils = new ActionsUtils(driver);
		wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(30));

	}
	
	@FindBy(xpath = "(//a[@href=\"/page-login\"])[1]")
	private WebElement profile;
	
	@FindBy(css = "input[placeholder='Username or Email']")
	private WebElement username;
	
	@FindBy(css = "input[placeholder='Your password']")
	private WebElement password;
	
	@FindBy(css = "label[for='exampleCheckbox1'] span")
	private WebElement rememberMe;
	
	@FindBy(xpath = "//button[normalize-space()='Log in']")
	private WebElement loginSubmitBtn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	private WebElement loginSuccessOkBtn;
	
	// Invalid / negative test username examples
	String[] Invalidusername = {
	    "nonexistent_user_987654@gmail.com",      // well-formed but not present
	    "user!@#$%^&*()@gmail.com",               // special characters
	    "user with spaces@gmail.com",             // spaces inside
	    "UPPERCASEONLY@G.COM",                // case-only variations
	    "mixedCASEuser123@g.com",             // mixed-case
	    "user\nnewLine@g.com",                // newline in username
	    "user\twithTab@g.com",                // tab char
	    "用户测试@测试.测试",                       // non-latin (unicode)
	    "emoji_😊@g.com",                      // emoji in username
	};

	// Invalid / negative test password examples
	String[] Invalidpassword = {
	    "123",                          // too short / weak numeric
	    "password",                     // common weak password
	    "P@ss",                         // too short but with special char
	    "p@$$w0rd!",                    // common pattern but might be rejected by servers
	    "password with spaces",         // spaces included
	    "паро́ль",                       // unicode password
	    "newline\npass",                // contains newline
	    "tab\tpass",                    // contains tab
	};
	
	public WebElement profile() {
		return profile;
	}
	
	public WebElement username() {
		return username;
	}
	
	public WebElement password() {
		return password;
	}
	
	public WebElement rememberMe() {
		return rememberMe;
	}
	
	public WebElement loginSubmitBtn() {
		return loginSubmitBtn;
	}
	
	public WebElement loginSuccessOkBtn() {
		return loginSuccessOkBtn;
	}
	

	public void logininvalidUser() throws InterruptedException {
		
		actionsUtils.click(profile);

		int pairs = Math.min(Invalidusername.length, Invalidpassword.length);
		
		for (int i = 0; i < pairs; i++) {
			
		try { username.clear(); } catch (Exception ignored) {}
	        actionsUtils.sendKeys(username, Invalidusername[i]);

        try { password.clear(); } catch (Exception ignored) {}
        actionsUtils.sendKeys(password, Invalidpassword[i]);
	        
	        
		actionsUtils.click(rememberMe);
		actionsUtils.moveToAndClick(loginSubmitBtn, loginSubmitBtn);
		Thread.sleep(1500);
		try {
		actionsUtils.click(loginSuccessOkBtn);
		System.out.println("Checked the credential");
		} catch (Exception e) {
			System.out.println("Message Validation Error");
		}
		
		driver.navigate().refresh();
		
		}
	
		
	}
	
	public void loginvalidUser() throws InterruptedException {
		
//		driver.navigate().refresh();
//		actionsUtils.click(profile);
		actionsUtils.sendKeys(username, "abhisek@phantasm.co.in");
		actionsUtils.sendKeys(password, "12345678");
		actionsUtils.click(rememberMe);
		actionsUtils.click(loginSubmitBtn);
		actionsUtils.click(loginSuccessOkBtn);
	}

}
