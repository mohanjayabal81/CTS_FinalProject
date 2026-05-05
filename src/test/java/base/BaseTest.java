package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

import config.ConfigReader;
import pages.CartPage;
import pages.ProductListPage;
import pages.ProductPage;


//@Listeners(listeners.TestListerner.class)

//@Listeners(listeners.TestListener.class)

public class BaseTest extends BasePage {
    

    protected static WebDriver driver;


//    @Parameters({"browser"})
    @BeforeSuite
    public void setUp() {
        
        // Use static ConfigReader if XML parameter is missing
//        if (browserName == null || browserName.isEmpty()) {
//            browserName = ConfigReader.getBrowserName("browser");
//        }
        String browserName = ConfigReader.getBrowserName("browser");
        // Initialize driver via BasePage logic
        BaseTest.driver = setupDriver(browserName); 
        
        int timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeout));
        driver.manage().window().maximize();
//        driver.get("https://www.nilkamalfurniture.com/");
        

    }
    
    public WebDriver getDriver(){
    	return driver;
    }



    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    
}
