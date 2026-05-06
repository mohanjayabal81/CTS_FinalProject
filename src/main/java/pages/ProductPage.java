package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import config.ConfigReader;
import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;
    private int timeout;

    private By addToCartButton = By.id("dataLayerClickAdd");
    private By closeSideCartButton = By.xpath("//a[@onclick='mysideCartClose()']");


    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
    }

    public String checkProductItem(){

        String txt=WaitUtils.waitForVisibility(driver, addToCartButton, timeout).getText();
        return txt;
    }

//    public String checkPinCode(){
//        String pin=driver.findElement(pincode).getText();
//        return pin;
//    }

    
    public void addItemToCart() {
        WaitUtils.waitForClickable(driver, addToCartButton, timeout).click();
    }

    public void closeSideCart() {
        WaitUtils.waitForClickable(driver, closeSideCartButton, timeout).click();
    }

}

