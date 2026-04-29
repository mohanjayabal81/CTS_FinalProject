package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "target/screenshots";

    private ScreenshotUtils() {
    }

    private static String getTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }

    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        String timestamp = getTimestamp();
        String filePath = SCREENSHOT_DIR + screenshotName + "_" + timestamp + ".png";

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(filePath);
            FileUtils.copyFile(source, destination);
            return destination.getAbsolutePath();
        } catch (IOException | ClassCastException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static String takeElementScreenshot(WebElement element, String screenshotName) {
        String timestamp = getTimestamp();
        String filePath = SCREENSHOT_DIR + screenshotName + "_" + timestamp + ".png";

        try {
            File source = element.getScreenshotAs(OutputType.FILE);
            File destination = new File(filePath);
            FileUtils.copyFile(source, destination);
            return destination.getAbsolutePath();
        } catch (IOException e) {
            System.err.println("Failed to capture element screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static String takeScreenshot(WebDriver driver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            return ts.getScreenshotAs(OutputType.BASE64);
        } catch (ClassCastException e) {
            System.err.println("Driver does not support taking screenshots: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
