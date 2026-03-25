package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class ShopPage {
	
 	protected WebDriver driver;
    private ActionsUtils actionsUtils;
    private WebDriverWait wait;

    public ShopPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        actionsUtils = new ActionsUtils(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    
    
    @FindBy(xpath = "(//a[text()='Shop'])[1]")
    private WebElement shopele;
    
    @FindBy(css = "a[style=\"text-decoration: none;\"]")
    private WebElement productstitle;
    
    
    
    @FindBy(xpath = "(//select)[1]")
    private WebElement SortSelect;
    
    @FindBy(xpath = "(//input[@type='checkbox'])[17]")
    private WebElement zio;
    
    @FindBy(xpath = "(//input[@type='checkbox'])[18]")
    private WebElement SweetMerry;
    
   
    public void ShopPage() throws InterruptedException {

    	actionsUtils.click(shopele);
    	List<WebElement> products =  driver.findElements(By.cssSelector("a[style='text-decoration: none;']"));
		System.out.println("Total products found: " + products.size());
		
		Select select = new Select(SortSelect);
		select.selectByValue("latest");
		
		List<WebElement> productPrice = driver.findElements(By.cssSelector("span[class='text-dark']"));
		System.out.println("Total latest products found: " + productPrice.size());
		for (WebElement price : productPrice) {
		    System.out.print("Price: " + price.getText());
		}
		System.out.println();
		
		select.selectByValue("price_asc");
		
		List<WebElement> productPrice1 = driver.findElements(By.cssSelector("span[class='text-dark']"));
		System.out.println("Total Low to High products found: " + productPrice1.size());
		for (WebElement price : productPrice1) {
		    System.out.print("Price: " + price.getText());
		}
		System.out.println();
		
		select.selectByValue("price_desc");
		
		List<WebElement> productPrice2 = driver.findElements(By.cssSelector("span[class='text-dark']"));
		System.out.println("Total High to Low products found: " + productPrice2.size());
		for (WebElement price : productPrice2) {
		    System.out.print("Price: " + price.getText());
		}
		System.out.println();
		
	}
    
    
   
}
