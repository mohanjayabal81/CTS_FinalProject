package utils;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowSwitchUtil {
	
	// static method to swith to a new window based on expected url
	public static void switchToNewWindow(WebDriver driver, String expectedUrl) {

		Set<String> allWindowId = driver.getWindowHandles();
		for (String windowId : allWindowId) {
			driver.switchTo().window(windowId);
			if (driver.getCurrentUrl().equals(expectedUrl)) {
				break;
			}
		}
	}

}
