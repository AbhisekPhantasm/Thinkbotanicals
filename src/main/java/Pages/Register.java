package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class Register {
	
	protected WebDriver driver;
	private ActionsUtils actionsUtils;
	
	public Register(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actionsUtils = new ActionsUtils(driver);
		
	}

	@FindBy(xpath = "(//a[@href='/page-login'])[1]")
	private WebElement profile;
	
	@FindBy(xpath = "//span[text()='Register']")
	private WebElement registerBtn;
	
	@FindBy(css = "input[name='firstName']")
	private WebElement firstName;
	
	@FindBy(css = "input[name='lastName']")
	private WebElement lastName;
	
	@FindBy(css = "input[name='email']")
	private WebElement email;
	
	@FindBy(css = "input[name='phoneNumber']")
	private WebElement phone;
	
	@FindBy(css = "div[class=\"login_footer form-group mb-30\"]")
	private WebElement checkBoxDiv;
	
	@FindBy(xpath = "//span[text()=\"I agree to\"]")
	private WebElement IAgree;
	
	@FindBy(css = "button[type='submit']")
	private WebElement registerSubmitBtn;
	
	@FindBy(css = "button[class=\"swal2-confirm swal2-styled swal2-default-outline\"]")
	private WebElement registerSuccessOkBtn;
	
	
	public WebElement profile() {
		return profile;
	}
	
	public WebElement getTwo() {
		return registerBtn;
	}

	public WebElement getThree() {
		return firstName;
	}

	public WebElement getFour() {
		return lastName;
	}

	public WebElement getFive() {
		return email;
	}

	public WebElement getSix() {
		return phone;
	}

	public WebElement getSev() {
		return IAgree;
	}

	public WebElement getEight() {
		return registerSubmitBtn;
	}
	
	
	public void registerAlreadyUser() throws InterruptedException {


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            actionsUtils.click(profile);
            actionsUtils.click(registerBtn);
            actionsUtils.sendKeys(firstName, "Abhisek");
            actionsUtils.sendKeys(lastName, "Baral");
            actionsUtils.sendKeys(email, "abhisek@phantasm.co.in");
            actionsUtils.sendKeys(phone, "9876543210");
            actionsUtils.scrollBy(registerSubmitBtn.getLocation().getX(), registerSubmitBtn.getLocation().getY()-100);

            // wait for the checkbox to be clickable then use safeClick (handles interception)
            wait.until(ExpectedConditions.elementToBeClickable(IAgree));
            actionsUtils.scrollToElement(IAgree);
            actionsUtils.safeClick(IAgree);
            // ensure submit button is clickable and click via safeClick
            wait.until(ExpectedConditions.elementToBeClickable(registerSubmitBtn));
            actionsUtils.scrollToElement(registerSubmitBtn);
            actionsUtils.safeClick(registerSubmitBtn);
            actionsUtils.click(registerSuccessOkBtn);
            Thread.sleep(4000);
        
    }
    
	public void registerValidUser() throws InterruptedException {


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            driver.navigate().refresh();
            actionsUtils.sendKeys(firstName, "Abhisek");
            actionsUtils.sendKeys(lastName, "Baral");
            actionsUtils.sendKeys(email, "abhisek+3@phantasm.co.in");
            actionsUtils.sendKeys(phone, "9876543210");
            actionsUtils.scrollBy(registerSubmitBtn.getLocation().getX(), registerSubmitBtn.getLocation().getY()-100);

            // wait for the checkbox to be clickable then use safeClick (handles interception)
            wait.until(ExpectedConditions.elementToBeClickable(IAgree));
            actionsUtils.scrollToElement(IAgree);
            actionsUtils.safeClick(IAgree);

            // ensure submit button is clickable and click via safeClick
            wait.until(ExpectedConditions.elementToBeClickable(registerSubmitBtn));
            actionsUtils.scrollToElement(registerSubmitBtn);
            actionsUtils.safeClick(registerSubmitBtn);
            actionsUtils.click(registerSuccessOkBtn);
        
    }
}