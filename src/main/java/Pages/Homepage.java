package Pages;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.Iterator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.ActionsUtils;
import dev.failsafe.internal.util.Assert;

import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	
	protected WebDriver driver;
	private ActionsUtils actionsUtils;
	private WebDriverWait wait;
	
	public Homepage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		actionsUtils = new ActionsUtils(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	}
	


	@FindBy(css ="path[d='M256 48C141.1 48 48 141.1 48 256s93.1 208 208 208 208-93.1 208-208S370.9 48 256 48zm43.4 289.1c7.5 7.5 7.5 19.8 0 27.3-3.8 3.8-8.7 5.6-13.6 5.6s-9.9-1.9-13.7-5.7l-94-94.3c-6.9-7.6-6.7-19.3.6-26.6l95.4-95.7c7.5-7.5 19.7-7.6 27.3 0 7.5 7.5 7.6 19.7 0 27.3l-81.9 81 79.9 81.1z']")
	private WebElement rightArrow;
	
	@FindBy(xpath =  "path[d=\"M48 256c0 114.9 93.1 208 208 208s208-93.1 208-208S370.9 48 256 48 48 141.1 48 256zm244.5 0l-81.9-81.1c-7.5-7.5-7.5-19.8 0-27.3s19.8-7.5 27.3 0l95.4 95.7c7.3 7.3 7.5 19.1.6 26.6l-94 94.3c-3.8 3.8-8.7 5.7-13.7 5.7-4.9 0-9.9-1.9-13.6-5.6-7.5-7.5-7.6-19.7 0-27.3l79.9-81z\"]")
	private WebElement slideArrow;
	
	@FindBy(xpath = "//img[@alt='Banner 1']")
	private WebElement firstBanner;
	
	@FindBy(xpath = "//img[@alt='Banner 2']")
	private WebElement secondBanner;
	
	@FindBy(xpath = "//img[@alt='Banner 3']")
	private WebElement thirdBanner;
	
	@FindBy(xpath = "//img[@alt='Banner 4']")
	private WebElement fourBanner;
	
	@FindBy(xpath = "//button[text()='Know US Better']")
	private WebElement KnowUsBetter;
	
	@FindBy(xpath = "(//img[@alt='logo'])[1]")
	private WebElement homeLogo;
	
	public WebElement getRightArrow() {
		return rightArrow;
	}

	public WebElement getSlideArrow() {
		return slideArrow;
	}

	public WebElement getFirstBanner() {
		return firstBanner;
	}

	public WebElement getSecondBanner() {
		return secondBanner;
	}

	
	public void HomepageNavigation() throws InterruptedException {
		try {
			
			wait.until(ExpectedConditions.visibilityOf(firstBanner));
			actionsUtils.click(firstBanner);
			Thread.sleep(2000);
			actionsUtils.click(homeLogo);
			
			wait.until(ExpectedConditions.visibilityOf(secondBanner));
			actionsUtils.click(secondBanner);
			Thread.sleep(2000);
			actionsUtils.click(homeLogo);
			
			wait.until(ExpectedConditions.visibilityOf(thirdBanner));
			actionsUtils.click(thirdBanner);
			Thread.sleep(2000);
			actionsUtils.click(homeLogo);
			
			wait.until(ExpectedConditions.visibilityOf(fourBanner));
			actionsUtils.click(fourBanner);
			Thread.sleep(2000);
			actionsUtils.click(homeLogo);
			
		} catch (Exception e) {
			System.out.println("Dynamic data not interactable");
		}
		
		actionsUtils.moveToAndClick(KnowUsBetter, KnowUsBetter);
		Thread.sleep(2000);
		driver.navigate().back();
		
	}	
	
	
	@FindBy(xpath = "//p[text()='About Us']")
	private WebElement aboutus;
	
	@FindBy(xpath = "//p[text()='Privacy Policy']")
	private WebElement privacyPolicy;
	
	@FindBy(xpath = "//p[text()='Labs']")
	private WebElement labs;
	
	@FindBy(xpath = "//p[text()='Contact']")
	private WebElement contact;
	
	@FindBy(xpath = "//p[text()='Terms of service']")
	private WebElement termsService;
	
	@FindBy(xpath = "//p[text()='Became an Affiliate']")
	private WebElement Affiliate;
	

	public WebElement getaboutus() {
		return aboutus;
	}
	public WebElement getprivacyPolicy() {
		return privacyPolicy;
	}
	public WebElement getlabs() {
		return labs;
	}
	public WebElement getcontact() {
		return contact;
	}
	public WebElement gettermsService() {
		return termsService;
	}
	public WebElement getAffiliate() {
		return Affiliate;
	}
	
	public void footer() throws InterruptedException {

	    actionsUtils.moveToAndClick(aboutus, aboutus);
	    actionsUtils.scrollBy(0, 700);
	    Thread.sleep(2000);
	    driver.navigate().back();
		
	    actionsUtils.moveToAndClick(privacyPolicy, privacyPolicy);
	    actionsUtils.scrollBy(0, 700);
	    Thread.sleep(2000);
	    driver.navigate().back();
	    
	    actionsUtils.moveToAndClick(labs, labs);
	    actionsUtils.scrollBy(0, 700);
	    Thread.sleep(2000);
	    driver.navigate().back();
	    
	    actionsUtils.moveToAndClick(contact, contact);
	    Thread.sleep(2000);
	    actionsUtils.scrollBy(0, 700);
	    driver.navigate().back();
	    
	    actionsUtils.moveToAndClick(termsService, termsService);
	    Thread.sleep(2000);
	    actionsUtils.scrollBy(0, 700);
	    driver.navigate().back();
	    
	    actionsUtils.moveToAndClick(Affiliate, Affiliate);
	    Thread.sleep(2000);
	    actionsUtils.scrollBy(0, 700);
	    driver.navigate().back();
	     
		
	}
	
	
}
