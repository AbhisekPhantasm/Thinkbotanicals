package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class Categories {
	
	protected WebDriver driver;
	private ActionsUtils actionsUtils;
	
	public Categories(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		actionsUtils = new ActionsUtils(driver);
		
	}
	@FindBy(xpath = "//a[@class='categories-button-active']")
	private WebElement all_Categories;
	
	@FindBy(xpath = "//a[normalize-space()='GELCAPS']")
	private WebElement GELCAPS;
	
	@FindBy(xpath = "//a[normalize-space()='GUMMIES']")
	private WebElement GUMMIES;
	
	@FindBy(xpath = "//a[normalize-space()='TOPICALS']")
	private WebElement TOPICALS;
	
	public void CheckAllCategory() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		actionsUtils.moveToAndClick(all_Categories, GELCAPS);
		List<WebElement> products =  driver.findElements(By.cssSelector("a[class='text-dark text-decoration-none hover-text-warning']"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, GUMMIES);
		products =  driver.findElements(By.cssSelector("a[class='text-dark text-decoration-none hover-text-warning']"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, TOPICALS);
		products =  driver.findElements(By.cssSelector("a[class='text-dark text-decoration-none hover-text-warning']"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		
	}
	
	
}