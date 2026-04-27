

package utils;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    private WaitUtils() {
        // Prevent object creation
    }

    // Generic WebDriverWait
    private static WebDriverWait getWait(WebDriver driver, int timeoutInSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    }

    // Wait for element visibility
    public static WebElement waitForVisibility(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait for element to be clickable
    public static WebElement waitForClickability(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Wait for element presence in DOM
    public static WebElement waitForPresence(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Wait for text to be present in element
    public static boolean waitForText(
            WebDriver driver,
            By locator,
            String text,
            int timeoutInSeconds) {

        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    // Wait for alert to be present
    public static Alert waitForAlert(WebDriver driver, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.alertIsPresent());
    }

    // Wait for element to disappear
    public static boolean waitForInvisibility(WebDriver driver, By locator, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Wait for page title
    public static boolean waitForTitle(WebDriver driver, String title, int timeoutInSeconds) {
        return getWait(driver, timeoutInSeconds)
                .until(ExpectedConditions.titleContains(title));
    }
}