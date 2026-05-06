package pages;

import org.openqa.selenium.By;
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
//    @FindBy(xpath = "//div[@class='new_logo']")
    private By logo=By.xpath("//div[@class='new_logo']");

//    @FindBy(name = "q")
    private By searchBar=By.name("q");

//    @FindBy(xpath = "//input[@class='submit-main-search']")
    private By searchButton=By.xpath("//input[@class='submit-main-search']");

//    @FindBy(linkText = "Login / Register")
    private By loginIcon=By.linkText("Login / Register");

//    @FindBy(xpath = "//span[contains(@class, 'cart_count')]")
    private By cartCount=By.xpath("//span[contains(@class, 'cart_count')]");
    

//    @FindBy(xpath = "//span[contains(@class, 'iWishCount')]")
    private By wishlistCount=By.xpath("//span[contains(@class, 'iWishCount')]");



    // 3. Action Methods using the new Wait model
    
    public boolean verifyHomePage(){
    	String currTitle = driver.getTitle();
    	String expectedTitle = ConfigReader.getHomePageTitle("site.homePage.title");
    	
    	boolean titleMatch = currTitle.equals(expectedTitle);
    	boolean logoPresent = isLogoDisplayed();
    	
    	return (titleMatch && logoPresent);
    }




    public void searchForProduct(String product) {
        WaitUtils.waitForVisibility(driver, searchBar, timeout).clear();
        WaitUtils.waitForVisibility(driver, searchBar, timeout).sendKeys(product);
        WaitUtils.waitForClickability(driver, searchButton, timeout).click();
    }



    public void clickLoginIcon() {
        WaitUtils.waitForClickability(driver, loginIcon, timeout).click();
    }

//    public String getCartCountText() {
//        return WaitUtils.waitForElement(driver, cartCount, timeout).getText();
//    }
    

//    public String getCartCountText() {
//        return WaitUtils.waitForElement(driver, cartCount, timeout).getText();
//    }
//
//    public String getWishlistCountText() {
//        return WaitUtils.waitForElement(driver, wishlistCount, timeout).getText();
//    }



    public boolean isLogoDisplayed() {
        return WaitUtils.waitForVisibility(driver, logo, timeout).isDisplayed();
    }

    
//    public WebElement getLogo() { return logo; }
}