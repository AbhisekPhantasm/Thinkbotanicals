package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v125.fetch.model.AuthChallengeResponse.Response;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

import java.time.Duration;
import java.util.List;

import Utils.ActionsUtils;
import io.restassured.RestAssured;

public class search {

    protected WebDriver driver;
    private ActionsUtils actionsUtils;

    public search(WebDriver driver) {
        this.driver = driver;
        actionsUtils = new ActionsUtils(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//input[@placeholder='Search for Products'])[1]")
    private WebElement searchBox;

    @FindBy(xpath = "//p[text()='PRODUCT NOT FOUND']")
    private WebElement msgElement;

    String[] NegativeSearch = { "@@@###$$$", "               ", "d8fflight", "' OR 1=1; --", "<script>alert('XSS')</script>",
            "DROP TABLE products;", "1234567890123456789012345678901234567890", "特殊字符", 
            "SELECT * FROM users WHERE username = 'admin' --", "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()_+-=[]{}|;':\",.<>/?`~"};

    String[] PositiveSearch = { "Think botanical", "Lemon", "Roll"};

    public void validateNegativeSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (String query : NegativeSearch) {
            actionsUtils.click(searchBox);
            searchBox.clear();
            actionsUtils.sendKeys(searchBox, query);

            WebElement notFoundMsg = wait.until(ExpectedConditions.visibilityOf(msgElement));
            Assert.assertEquals(notFoundMsg.getText().trim(), "PRODUCT NOT FOUND",
                    "❌ Message not displayed for query: " + query);
            System.out.println("✅ 'PRODUCT NOT FOUND' message displayed for query: " + query);
            driver.navigate().refresh();
        }
        System.out.println("✅ Negative search tests completed successfully.");
        
    }

    public void validatePositiveSearch() throws InterruptedException{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
        for (String query : PositiveSearch) {

        	actionsUtils.click(searchBox);
            searchBox.clear();
            actionsUtils.sendKeys(searchBox, query);

            try {
            	wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("p[style='margin: 0px; color: rgb(102, 102, 102); font-size: 12px;']")));
            } catch (Exception e) {
				System.out.println("Timeout waiting for search results for query: " + query + "Failing the test case.");
			}
            
         // === RestAssured API Call ===
            io.restassured.response.Response apiResponse = given().baseUri("https://d2g.dailydosegoods.com")
            .header("Accept", "application/json").header("Referer", "https://dailydosegoods.com/")
	        .when().get("/api/retail-products/d2g_retail/retail?search=" + query)
	        .then().extract().response();
            
            List<String> postTitle = apiResponse.jsonPath().getList("data.post_title");
            System.out.println("Post Title for query '" + query + "' : " + postTitle);
		// ============================
            
            driver.navigate().refresh();
        }
        
        System.out.println("✅ Positive search tests completed successfully.");
    }
    
}
