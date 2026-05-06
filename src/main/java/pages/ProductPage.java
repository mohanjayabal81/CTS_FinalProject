package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import config.ConfigReader;
import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;
    private int timeout;

    private By addToCartButton = By.id("dataLayerClickAdd");
    private By closeSideCartButton = By.xpath("//a[@onclick='mysideCartClose()']");
    private By pincode=By.id("pincodeSearch");
    private By errortxt = By.xpath("//div[@id='pincodeError']");
    private final By WishList_btn = 
 		   By.xpath("(//div[@class='iwishAddWrap']/a[@class='iWishAdd'])[2]");
    
    private final By WishListcnt = 
    		By.xpath("//span[contains(@class, 'iWishCount')]");
    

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
    
    public void clickWishList() {
    	WebElement element = WaitUtils.waitForClickable(driver, WishList_btn, timeout);
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].click();", element);
    }
    
    public String getWishlistCountText() {
        return WaitUtils.waitForVisibility(driver, WishListcnt, timeout).getText().trim();
    }

}