package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

public class CartPage {

    private WebDriver driver;
    private int timeout;

    private By cartCount = By.xpath("//span[contains(@class, 'cart_count')]");
    private By wishlistCount=By.xpath("//span[contains(@class, 'iWishCount')]");
    private By cartIcon = By.xpath("//div[@class='cart_container hi']");
    private By checkoutButton = By.xpath("//input[@class='action_button reverse']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
    }

    public String getCartCount() {
        return WaitUtils.waitForVisibility(driver, cartCount, timeout).getText();
    }

    public String getWishlistCountText() {
        return WaitUtils.waitForVisibility(driver, wishlistCount, timeout).getText();
    }

    public void openCart() {
        WaitUtils.waitForClickable(driver, cartIcon, timeout).click();
    }

    public void proceedToCheckout() {
        WaitUtils.waitForClickable(driver, checkoutButton, timeout).click();
    }
}
