package BaseTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

public class Base {
	
	protected WebDriver driver;
	
	@BeforeClass
	public void setup() throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://thinkbotanicals.com/");
		
//		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='YES']")).click();
		
	}
	
	@AfterClass
	public void teardown() throws InterruptedException {
		//Shutdown browser
		Thread.sleep(2000);
		driver.quit();
	}
	

}
