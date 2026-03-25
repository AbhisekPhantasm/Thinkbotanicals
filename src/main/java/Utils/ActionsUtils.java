package Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.StaleElementReferenceException;

public class ActionsUtils {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public ActionsUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
    }

    // 1️⃣ SendKeys with wait
    public void sendKeys(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    // 2️⃣ Click with wait
    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    // New: safeClick - tries normal click, falls back to JS click if intercepted or fails
    public void safeClick(WebElement element) throws org.openqa.selenium.ElementClickInterceptedException, StaleElementReferenceException {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        try {
            element.click();
        } catch (WebDriverException e) {
            try {
                // try to bring element to center and click via JS
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
                Thread.sleep(200);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // 3️⃣ Scroll to element
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // 4️⃣ Hover over element
    public void hoverOverElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        actions.moveToElement(element).perform();
    }

    // 4.1️⃣ Move to one element (hover) then move to another and click it in one action
    public void moveToAndClick(WebElement hoverElement, WebElement targetToClick) throws InterruptedException {
        actions.moveToElement(hoverElement).build().perform();
        Thread.sleep(600);
        actions.moveToElement(targetToClick).click().build().perform();
    }


    // 5️⃣ Scroll by pixels (optional)
    public void scrollBy(int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }

    // 6️⃣ Double click (optional)
    public void doubleClick(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        actions.doubleClick(element).perform();
    }

    // 7️⃣ Right click (context click) (optional)
    public void rightClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        actions.contextClick(element).perform();
    }
}