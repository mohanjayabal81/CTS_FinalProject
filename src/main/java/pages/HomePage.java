package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;
import config.ConfigReader;

public class HomePage {

    private WebDriver driver;
    private int timeout;
    

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
        PageFactory.initElements(driver, this);
    }

    // 1. Locators (Page Factory)
    @FindBy(xpath = "//div[@class='new_logo']")
    private WebElement logo;

    @FindBy(name = "q")
    private WebElement searchBar;

    @FindBy(xpath = "//input[@class='submit-main-search']")
    private WebElement searchButton;

    @FindBy(linkText = "Login / Register")
    private WebElement loginIcon;

    @FindBy(xpath = "//span[contains(@class, 'cart_count')]")
    private WebElement cartCount;
    
    @FindBy(xpath = "//span[contains(@class, 'iWishCount')]")
    private WebElement wishlistCount;

    

    // 3. Action Methods using the new Wait model
    
    public boolean verifyHomePage(){
    	String currTitle = driver.getTitle();
    	String expectedTitle = ConfigReader.getHomePageTitle("site.homePage.title");
    	
    	boolean titleMatch = currTitle.equals(expectedTitle);
    	boolean logoPresent = isLogoDisplayed();
    	
    	return (titleMatch && logoPresent);
    }



    public void searchForProduct(String product) {
        WebElement searchInput = WaitUtils.waitForElement(driver, searchBar, timeout);
        searchInput.clear();
        searchInput.sendKeys(product);
        WaitUtils.waitForClickableElement(driver, searchButton, timeout).click();
    }

    public void clickLoginIcon() {
        WaitUtils.waitForClickableElement(driver, loginIcon, timeout).click();
    }

    public String getCartCountText() {
        return WaitUtils.waitForElement(driver, cartCount, timeout).getText();
    }
    
    public String getWishlistCountText() {
        return WaitUtils.waitForElement(driver, wishlistCount, timeout).getText();
    }

    public boolean isLogoDisplayed() {
        return WaitUtils.waitForElement(driver, logo, timeout).isDisplayed();
    }
    
    public WebElement getLogo() { return logo; }
}