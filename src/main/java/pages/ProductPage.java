package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
<<<<<<< HEAD
import org.testng.Assert;
=======
>>>>>>> 7f432014f63827d6aeb8ef92f230a8d408726435
import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;
    private int timeout;

    private By addToCartButton = By.id("dataLayerClickAdd");
    private By closeSideCartButton = By.xpath("//a[@onclick='mysideCartClose()']");
<<<<<<< HEAD
    private By pincode=By.id("pincodeSearch");
=======
//    private By pincode=By.id("pincodeSearch");
>>>>>>> 7f432014f63827d6aeb8ef92f230a8d408726435

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
    }

    public String checkProductItem(){
<<<<<<< HEAD
        String txt=driver.findElement(addToCartButton).getText();
        return txt;
    }

    public String checkPinCode(){
        String pin=driver.findElement(pincode).getText();
        return pin;
    }
=======
        String txt=WaitUtils.waitForVisibility(driver, addToCartButton, timeout).getText();
        return txt;
    }
    
>>>>>>> 7f432014f63827d6aeb8ef92f230a8d408726435
    public void addItemToCart() {
        WaitUtils.waitForClickable(driver, addToCartButton, timeout).click();
    }

    public void closeSideCart() {
        WaitUtils.waitForClickable(driver, closeSideCartButton, timeout).click();
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> 7f432014f63827d6aeb8ef92f230a8d408726435
