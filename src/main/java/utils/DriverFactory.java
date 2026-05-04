package utils;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;


public class DriverFactory {

    public WebDriver initDriver(String browserName) {
        WebDriver driver = null ;
        System.out.println("Launching browser: " + browserName);

        if (browserName.equalsIgnoreCase("chrome")) {
        	
            ChromeOptions options = new ChromeOptions();
            
            // Your required stealth/disable settings
//            options.addArguments("--remote-allow-origins=*");
//            options.addArguments("--incognito");
            

options.addArguments("--disable-animations");
options.addArguments("--disable-gpu");
options.addArguments("--disable-infobars");
options.addArguments("--disable-notifications");


         // Disable application cache
//         options.addArguments("--disable-application-cache");
//         options.addArguments("--disk-cache-size=0");
////
////         // Start Chrome with a fresh temporary profile
////         options.addArguments("--incognito");
//
//            options.addArguments("--disable-extensions");
//            options.addArguments("--disable-notifications");
            options.addArguments("--disable-blink-features=AutomationControlled");
            
            
            driver = new ChromeDriver(options);

        } else if (browserName.equalsIgnoreCase("edge")) {
            
            EdgeOptions options = new EdgeOptions();
            
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-blink-features=AutomationControlled");
            
            driver = new EdgeDriver(options);
        }  else if (browserName.equalsIgnoreCase("firefox")) {

        FirefoxOptions options = new FirefoxOptions();

        options.addArguments("--disable-extensions");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new FirefoxDriver(options);
    }
        else {
            System.out.println("Browser " + browserName + " is not supported.");
        }

        return driver;
    }
}