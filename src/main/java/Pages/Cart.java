package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class Cart {
	
	protected WebDriver driver;
	private ActionsUtils actionsUtils;
	private WebDriverWait wait;
	
	@FindBy(xpath = "(//a[normalize-space()='Shop'])[1]")
	private WebElement shopPage;
	
	@FindBy(xpath = "(//button[@id=':r0:'])[1]") 
	private WebElement Adds;

	@FindBy(css = "svg[data-testid='CloseIcon']")
	private WebElement adds;
	
	public Cart(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		actionsUtils = new ActionsUtils(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
	}
	
	@FindBy(xpath = "(//a[@class='add  text-light'])[1]") 
	private WebElement product1;

	@FindBy(xpath = "(//a[@class='add  text-light'])[2]") 
	private WebElement product2;

	@FindBy(xpath = "(//a[@class='add  text-light'])[3]") 
	private WebElement product3;
	
	@FindBy(xpath = "(//a[@class='add  text-light'])[4]") 
	private WebElement product4;
	
	@FindBy(xpath = "(//a[@class='add  text-light'])[5]") 
	private WebElement product5;

	@FindBy(xpath = "(//a[@class='add  text-light'])[6]") 
	private WebElement product6;
	
	@FindBy(xpath = "(//a[@class='add  text-light'])[7]") 
	private WebElement product7;
	
	@FindBy(xpath = "(//a[@class='add  text-light'])[8]") 
	private WebElement product8;
	
	@FindBy(xpath = "(//a[@class='add  text-light'])[9]") 
	private WebElement product9;
	
	@FindBy(xpath = "//button[normalize-space()='ADD TO CART']")
	private WebElement addToCart;

	@FindBy(xpath  =  "(//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium css-mfslm7'])")
	private WebElement closeSideCart;

	@FindBy(css = "div[class='CartDrawer_miniCartIcon__JI_k5']")
	private WebElement cart;
	
	@FindBy(xpath = "(//button[normalize-space()='View Cart'])[1]")
	private WebElement viewCart;

	
	public void addToCart() throws InterruptedException {
		
		actionsUtils.click(shopPage);
		System.out.println("Shop page clicked");

		List<WebElement> products =  driver.findElements(By.cssSelector("a[class='text-dark text-decoration-none hover-text-warning']"));
		System.out.println("Total products found: " + products.size());

		actionsUtils.moveToAndClick(product1, product1);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}

		actionsUtils.moveToAndClick(product2, product2);
    	try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();

		}
 
    	actionsUtils.moveToAndClick(product3, product3);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}

		actionsUtils.moveToAndClick(product4, product4);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}
		
		actionsUtils.moveToAndClick(product5, product5);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}
		
		wait.until(ExpectedConditions.visibilityOf(product6));
		actionsUtils.scrollToElement(product6);
		actionsUtils.safeClick(product6);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}
		
		wait.until(ExpectedConditions.visibilityOf(product7));
		actionsUtils.scrollToElement(product7);
		actionsUtils.safeClick(product7);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}
		
		wait.until(ExpectedConditions.visibilityOf(product8));
		actionsUtils.scrollToElement(product8);
		actionsUtils.safeClick(product8);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}
		
		wait.until(ExpectedConditions.visibilityOf(product9));
		actionsUtils.scrollToElement(product9);
		actionsUtils.safeClick(product9);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
			actionsUtils.click(viewCart);

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		}
		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='logo'])[1]")));
//		actionsUtils.safeClick(driver.findElement(By.xpath("(//img[@alt='logo'])[1]")));
		
	}
	
	@FindBy(css = "h4[class='jsx-eec4b90b18d4df2e text-body']")
	private	WebElement productprices;

	@FindBy(css = "a[class='btn custom-button']")
	private WebElement proceedCheckout;

	@FindBy(css = "input[name='shipping_first_name']")
	private WebElement FirstName;

	@FindBy(css = "input[name='shipping_last_name']")
	private WebElement LastName;

	@FindBy(xpath = "//input[@name='shipping_email']")
	private WebElement Email;

	@FindBy(xpath = "//input[@name='shipping_address_1']")
	private WebElement address;

	@FindBy(css = "input[name='shipping_city']")
	private WebElement city;

	@FindBy(xpath  = "//div[@class='col-lg-12 p-4']")
	private WebElement state;

	@FindBy(xpath = "(//option[@value='IL'])[1]")
	private WebElement stateSelection;

	@FindBy(css = "input[name='shipping_postcode']")
	private WebElement zipcode;

	@FindBy(xpath = "//input[@name='shipping_phone']")
	private WebElement phone;

	@FindBy(xpath = "//input[@value='false']")
	private WebElement same;

	@FindBy(xpath = "//div[contains(text(),'Place Order')]")
	private WebElement cardnum;
	
	@FindBy(css = "label[id=\"cardNumber-label\"]")
	private WebElement placeOrder;
	
	@FindBy(css = "label[id=\"expirationDate-label\"]")
	private WebElement date;
	
	@FindBy(css = "label[id=\"cvv-label\"]")
	private WebElement cvv;
	
	@FindBy(css = "div[id=\"postalCode-background-text\"]")
	private WebElement zip;

	@FindBy(css = "button[class=\"swal2-confirm swal2-styled swal2-default-outline\"]")
	private WebElement retry;

	public void CartToCheckout() throws InterruptedException {
		
//		actionsUtils.moveToAndClick(cartIcon, cartIcon);
//		actionsUtils.click(viewCart);
		Thread.sleep(10000);
		List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
		List<WebElement> productPrices = driver.findElements(By.cssSelector("h4.jsx-eec4b90b18d4df2e.text-body"));
		for (WebElement price : productPrices) {
		    System.out.println("Product Price: "+ price.getText());
		}
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));
			for (WebElement cell : cells) {
				System.out.print(cell.getText() + " | ");
			}
			System.out.println();
		}

		actionsUtils.moveToAndClick(proceedCheckout, proceedCheckout);

		actionsUtils.sendKeys(FirstName, "Test");
		actionsUtils.sendKeys(LastName, "Test");
		actionsUtils.sendKeys(Email, "abhisek@phantasm.co.in");
		actionsUtils.sendKeys(address, "California 1");
		actionsUtils.sendKeys(city, "Long Beach");
		actionsUtils.click(state);
		actionsUtils.click(stateSelection);
		//Select select = new Select(state);
		//select.selectByVisibleText("Illinois");   or selectByValue("IL");
		actionsUtils.sendKeys(zipcode, "46304");
		actionsUtils.scrollToElement(phone);
		actionsUtils.sendKeys(phone, "9234567890");
		actionsUtils.moveToAndClick(same, same);
		
		
		/*
		wait.until(ExpectedConditions.visibilityOf(cardnum));
		actionsUtils.scrollToElement(cardnum);
		actionsUtils.sendKeys(cardnum, "6559855564654621");
		wait.until(ExpectedConditions.visibilityOf(date));
		actionsUtils.scrollToElement(date);
		actionsUtils.sendKeys(date, "1126");
		wait.until(ExpectedConditions.visibilityOf(cvv));
		actionsUtils.scrollToElement(cvv);
		actionsUtils.sendKeys(cvv, "555");
		wait.until(ExpectedConditions.visibilityOf(zip));
		actionsUtils.scrollToElement(zip);
		actionsUtils.sendKeys(zip, "5151");
		wait.until(ExpectedConditions.elementToBeClickable(placeOrder));
		actionsUtils.moveToAndClick(placeOrder, placeOrder);
		
		wait.until(ExpectedConditions.elementToBeClickable(retry));
		actionsUtils.click(retry);
		*/
	}

	@FindBy(css = "span[class='btn custom-button']")
	private WebElement clearCart;

	@FindBy(css = "button[class='swal2-confirm swal-confirm swal2-styled']")
	private WebElement confirm;

	@FindBy(xpath = "//i[@class='jsx-eec4b90b18d4df2e fi-rs-trash']")
	private WebElement singledelete;

	@FindBy(xpath = "(//i[@class='jsx-eec4b90b18d4df2e fi-rs-angle-small-up text-dark'])[1]")
	private WebElement increase;

	@FindBy(xpath = "(//i[@class='jsx-eec4b90b18d4df2e fi-rs-angle-small-down text-dark'])[1]")
	private WebElement decrease;
	
	@FindBy(xpath = "//div[@class='CartDrawer_miniCartIcon__JI_k5']//*[name()='svg']")
	private WebElement cartIcon;
	
	public void CartTestCases() throws InterruptedException {
		
		wait.until(ExpectedConditions.visibilityOf(shopPage));
		actionsUtils.click(shopPage);
		System.out.println("Shop page clicked2");

		actionsUtils.moveToAndClick(product1, product1);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(viewCart);

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
		    driver.quit();
		}
		
//		driver.navigate().to("https://petsbotanicals.com/shop-cart");
		
		wait.until(ExpectedConditions.visibilityOf(increase));
		actionsUtils.click(increase);
		actionsUtils.click(increase);
		System.out.println("TC-1: Product increased successfully");

		wait.until(ExpectedConditions.visibilityOf(decrease));
		actionsUtils.click(decrease);
		System.out.println("TC-2: Product decreased successfully");

		wait.until(ExpectedConditions.visibilityOf(singledelete));
		actionsUtils.click(singledelete);
		System.out.println("TC-3: Product deleted successfully");


		actionsUtils.click(shopPage);
		System.out.println("Shop page clicked - L");
		for (int i = 1; i <= 9; i++) {

		actionsUtils.moveToAndClick(product1, product1);
		try {
		    actionsUtils.moveToAndClick(addToCart, addToCart);
		    System.out.println("Product added successfully");
		    actionsUtils.safeClick(closeSideCart);
		    driver.navigate().back();

		} catch (Exception e) {
		    System.out.println("Product Out Of Stock");
		    driver.navigate().back();
			}
		}
		
		actionsUtils.moveToAndClick(cartIcon, cartIcon);
		actionsUtils.click(viewCart);
		
		wait.until(ExpectedConditions.visibilityOf(clearCart));
		actionsUtils.click(clearCart);
		
		wait.until(ExpectedConditions.visibilityOf(confirm));
		actionsUtils.click(confirm);
		
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("button[class='swal2-confirm swal2-styled']"))));
		actionsUtils.click(driver.findElement(By.cssSelector("button[class='swal2-confirm swal2-styled']")));
		System.out.println("TC-4: Cart cleared successfully");
		
	}
	
	
}
