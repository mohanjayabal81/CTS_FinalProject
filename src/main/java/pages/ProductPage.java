package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;
    private int timeout;

    private By addToCartButton = By.id("dataLayerClickAdd");
    private By closeSideCartButton = By.xpath("//a[@onclick='mysideCartClose()']");
    private By pincode=By.id("pincodeSearch");
    private By errortxt = By.xpath("//div[@id='pincodeError']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
    }

    public String checkProductItem(){
        String txt=WaitUtils.waitForVisibility(driver, addToCartButton, timeout).getText();
        return txt;
    }
    
    public void addItemToCart() {
    	
 
    	
        WebElement btn =
                WaitUtils.waitForClickable(driver, addToCartButton, timeout);


        btn.click();
    }

    public void closeSideCart() {

     
        WebElement closeBtn =
                WaitUtils.waitForClickable(driver, closeSideCartButton, timeout);

            closeBtn.click();
        
    }
    

	public void fillpincode(String pincodeValue) {
		WaitUtils.waitForVisibility(driver, pincode, timeout);
	    WebElement ele = WaitUtils.waitForClickable(driver, pincode, timeout);
	    ele.clear();
	    ele.sendKeys(pincodeValue);
	    
	}

    

    public String getDeliveryMessage() {
    String str =  WaitUtils.waitForVisibility(driver, errortxt, timeout).getText().trim();
//    System.out.println(str);
    return str;
    }

}