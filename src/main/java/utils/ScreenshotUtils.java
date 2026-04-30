package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    private static String getTimeStamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }

    public static void takeScreenshot(WebDriver driver, String screenshotName) {

        if (driver == null) {
            System.out.println("Driver is null. Screenshot cannot be taken.");
            return;
        }

 
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);


        String destPath = System.getProperty("user.dir")
                + "/screenshots/" + screenshotName + "_" + getTimeStamp() + ".png";

        String filePath = System.getProperty("user.dir")+ "/screenshots/"+ screenshotName + "_" + getTimeStamp() + ".png";
        try {
           
            FileUtils.copyFile(src, new File(destPath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}