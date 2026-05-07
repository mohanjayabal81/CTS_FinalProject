package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

import config.ConfigReader;

@Listeners(listeners.TestListener.class)
public class BaseTest extends BasePage {
    

    protected static WebDriver driver;


//    @Parameters({"browser"})
    @BeforeTest(alwaysRun = true)
    public void setUp() {
        
        // Use static ConfigReader if XML parameter is missing
//        if (browserName == null || browserName.isEmpty()) {
//            browserName = ConfigReader.getBrowserName("browser");
//        }
        String browserName = "Chrome";
//        		ConfigReader.getBrowserName("browser");
        // Initialize driver via BasePage logic
        driver = setupDriver(browserName); 
        
        int timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeout));
        driver.manage().window().maximize();
        

    }
    
    public WebDriver getDriver(){
    	return driver;
    }



    @AfterTest(alwaysRun = true)
    public void tearDown() {
    	System.out.println("Quitting the browser");
        if (driver != null) {
            driver.quit(); 
        }
    }
    
    
}
