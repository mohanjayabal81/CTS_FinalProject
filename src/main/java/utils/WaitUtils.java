package utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    private WaitUtils() {
       
    }

    // ============================================================
    // PAGE FACTORY METHODS (Using WebElements)
    // ============================================================

    public static WebElement waitForElement(WebDriver driver, WebElement element, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

  
    public static WebElement waitForClickableElement(WebDriver driver, WebElement element, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    public static List<WebElement> waitForElements(WebDriver driver, List<WebElement> elements, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(driver1 -> !elements.isEmpty());
        return elements;
    }
    
    public static void waitForGridReload(WebDriver driver, By locator, String oldFirstProduct, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.not(
            ExpectedConditions.textToBe(locator, oldFirstProduct)
        ));
    }
    


    public static void waitForGridReload(WebDriver driver, By locator, int timeout, int oldSize) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(d -> driver.findElements(locator).size() != oldSize);
    }

    public static void waitForGridReload(WebDriver driver, By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        WebElement oldFirst = driver.findElement(locator);
        wait.until(ExpectedConditions.stalenessOf(oldFirst));
    }
    
    //findList 
    
//    public static List<WebElement> waitForVisibilityOfElements(WebDriver driver, List<WebElement> locator, int timeout) {
//		return getWait(driver, timeout)
//                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
//	}

    // ============================================================
    // BY LOCATOR METHODS (Using By)
    // ============================================================

    private static WebDriverWait getWait(WebDriver driver, int timeoutInSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    }

    public static WebElement waitForVisibility(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    

    public static WebElement waitForClickability(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForPresence(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static boolean waitForInvisibility(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static Alert waitForAlert(WebDriver driver, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.alertIsPresent());
    }

    public static boolean waitForTitle(WebDriver driver, String title, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.titleContains(title));
    }
    
    public static boolean waitForText(WebDriver driver, By locator, String text, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }
    
    public static WebElement waitForClickable(WebDriver driver,
            By locator,
            int timeout) {
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
return wait.until(ExpectedConditions.elementToBeClickable(locator));
}

	public static List<WebElement> waitForVisibilityOfElements(WebDriver driver, By locator, int timeout) {
		return getWait(driver, timeout)
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}
}