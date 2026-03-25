package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class Contact {

    protected WebDriver driver;
    private ActionsUtils actionsUtils;
    private WebDriverWait wait;

    public Contact(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        actionsUtils = new ActionsUtils(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @FindBy(xpath = "(//p[normalize-space()='Contact'])[1]")
    private WebElement contactLink;

    @FindBy(css = "input[placeholder='First Name']")
    private WebElement firstname;

    @FindBy(css = "input[placeholder='Email']")
    private WebElement emailInput;

    @FindBy(css = "input[placeholder='Phone Number']")
    private WebElement phoneNumber;

    @FindBy(css = "input[placeholder='Subject']")
    private WebElement subject;

    @FindBy(css = "textarea[placeholder='Message']")
    private WebElement message;

    @FindBy(xpath = "//button[text()='Send message']")
    private WebElement sendBtn;

    @FindBy(xpath = "//button[@class='swal2-confirm swal2-styled']")
    private WebElement okBtn;

    @FindBy(css = "input[class=\"bg-dark text-white \"]")
    private WebElement subEmail;

    @FindBy(xpath = "(//button[@type='submit'][normalize-space()='Subscribe'])[1]")
    private WebElement subscribeBtn;
    
    @FindBy(css = "button[class=\"swal2-confirm swal2-styled\"]")
    private WebElement ok2;
    

    public void ContactForm() throws InterruptedException {

        actionsUtils.moveToAndClick(contactLink, contactLink);
        actionsUtils.sendKeys(firstname, "Test Name");
        actionsUtils.sendKeys(emailInput, "abhisek@phantasm.co.in");
        actionsUtils.sendKeys(phoneNumber, "9854791150");
        actionsUtils.sendKeys(subject, "Automated the Contact Form");
        actionsUtils.scrollToElement(message);
        actionsUtils.sendKeys(message, "This is only for testing purpose");
        
        actionsUtils.moveToAndClick(sendBtn, sendBtn);

        wait.until(ExpectedConditions.visibilityOf(okBtn));
        actionsUtils.click(okBtn);

        System.out.println("✅ Contact form submitted successfully!");
    }
    
    public void Subscribe() throws InterruptedException {
		
    	actionsUtils.moveToAndClick(contactLink, contactLink);
    	actionsUtils.scrollToElement(subEmail);
    	actionsUtils.sendKeys(subEmail, "abhisek+2@phantasm.co.in");
    	wait.until(ExpectedConditions.visibilityOf(subscribeBtn));
    	actionsUtils.moveToAndClick(subscribeBtn, subscribeBtn);
    	wait.until(ExpectedConditions.visibilityOf(ok2));
        actionsUtils.click(ok2);
        
	}
    
    public void AlreadySubscribe() throws InterruptedException {
		
    	actionsUtils.moveToAndClick(contactLink, contactLink);
    	actionsUtils.scrollToElement(subEmail);
    	actionsUtils.sendKeys(subEmail, "abhisek@phantasm.co.in");
    	wait.until(ExpectedConditions.visibilityOf(subscribeBtn));
    	actionsUtils.moveToAndClick(subscribeBtn, subscribeBtn);
    	wait.until(ExpectedConditions.visibilityOf(ok2));
        actionsUtils.click(ok2);
        
	}
    
}
