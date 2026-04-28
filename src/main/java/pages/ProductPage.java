package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;
    private int timeout;

    private By addToCartButton = By.id("dataLayerClickAdd");
    private By closeSideCartButton = By.xpath("//a[@onclick='mysideCartClose()']");
    private By pincode=By.id("pincodeSearch");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
    }

    public String checkProductItem(){
        String txt=driver.findElement(addToCartButton).getText();
        return txt;
    }

    public String checkPinCode(){
        String pin=driver.findElement(pincode).getText();
        return pin;
    }
    public void addItemToCart() {
        WaitUtils.waitForClickable(driver, addToCartButton, timeout).click();
    }

    public void closeSideCart() {
        WaitUtils.waitForClickable(driver, closeSideCartButton, timeout).click();
    }
}
