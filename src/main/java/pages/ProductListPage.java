package pages;


import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import config.ConfigReader;
import utils.WaitUtils;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



public class ProductListPage {

    private WebDriver driver;

    private WebDriverWait wait;


    private static final int TIMEOUT = 30;

    // ========= CONSTRUCTOR =========
    public ProductListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));

    }

    // ========= LOCATORS (ONLY By) =========
    private final By PRICE_DROPDOWN =
            By.xpath("//span[normalize-space()='Price']");


    private final By CATEGORY_DROPDOWN =
            By.xpath("//span[normalize-space()='Category']");

    private final By MATERIAL_DROPDOWN =
            By.xpath("//span[normalize-space()='Material']");

    private final By COLOUR_DROPDOWN =
            By.xpath("//span[contains(text(),'Colour')]");

    private final By MIN_PRICE_INPUT =
            By.name("filter.v.price.gte");

    private final By MAX_PRICE_INPUT =
            By.name("filter.v.price.lte");

    private final By APPLY_PRICE_BUTTON =
            By.xpath("//button[normalize-space()='Apply']");

    private final By SORT_DROPDOWN =
            By.id("SortBy");

    private final By PRODUCT_TITLES =
            By.xpath("//div[@class='new__product_details']/h3");

    private final By PRODUCT_PRICES =
            By.xpath("//span[contains(@class,'new_product_selling')]");
    
    private final By PRODUCT_LIST = 
    		By.xpath("//span[@class='collection-total-count']");

    
   private final By APPLIED_FILTERS = 
		   By.xpath("//div[@id='SelectedFiltersList']");
   
   private final By CLICK_PRODUCT =
		   By.xpath("//div[@class='new_product__image']/ancestor::a");
   
   
   
    // ========= BASIC WAIT HELPERS =========
    private WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    private WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ========= NILKAMAL‑SPECIFIC STABILIZATION =========

    /** Waits for document + Ajax */
    private void waitForPageReady() {
        wait.until(d ->
                ((JavascriptExecutor) d)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );

        try {
            wait.until(d ->
                    (Boolean) ((JavascriptExecutor) d)
                            .executeScript("return window.jQuery ? jQuery.active === 0 : true"));
        } catch (TimeoutException ignored) {
            // site may not expose jQuery reliably
        }
    }

    /** Waits until at least one price is rendered */
    private void waitForPrices() {
        wait.until(d -> {
            List<WebElement> prices = d.findElements(PRODUCT_PRICES);
            return prices.size() > 0 &&
                    prices.get(0).getText().trim().length() > 0;
        });
    }

    /**
     * FINAL stabilization step.
     * YES: Thread.sleep on purpose.
     * NO: Removing this will bring flakiness back.
     */
    private void stabilizeGrid() {
        waitForPageReady();
        waitForPrices();

        try {
            Thread.sleep(2500); // ✅ REQUIRED for Nilkamal UI
        } catch (InterruptedException ignored) {
        }
    }

    // ========= PRICE FILTER =========
    public void filterByPrice(String min, String max) {
        waitClickable(PRICE_DROPDOWN).click();

        if (min != null && !min.isEmpty()) {
            WebElement minInput = waitVisible(MIN_PRICE_INPUT);
            minInput.clear();
            minInput.sendKeys(min);
        }


        if (max != null && !max.isEmpty()) {
            WebElement maxInput = waitVisible(MAX_PRICE_INPUT);
            maxInput.clear();
            maxInput.sendKeys(max);
        }

        waitClickable(APPLY_PRICE_BUTTON).click();
        stabilizeGrid();

    }

    // ========= CATEGORY FILTER =========
    public void selectCategory(String categoryName) {
        waitClickable(CATEGORY_DROPDOWN).click();

        By checkbox = By.xpath(
                "//input[@name='filter.p.m.custom.category' and @value='" + categoryName + "']"
        );
        
        WebElement ele = waitClickable(checkbox);
        
        ele.click();
        
        if(!ele.isSelected()) {
        ele.click();
        }
        stabilizeGrid();
    }

    // ========= MATERIAL FILTER =========
    public void selectMaterial(String materialName) {
        waitClickable(MATERIAL_DROPDOWN).click();

        By checkbox = By.xpath("//input[@value='" + materialName + "']");
        
        WebElement ele = waitClickable(checkbox);
        
        ele.click();
        
        if(!ele.isSelected()) {
        ele.click();
        }
        stabilizeGrid();
    }

    // ========= COLOUR FILTER =========
    public void selectColour(String colourName) {
        waitClickable(COLOUR_DROPDOWN).click();

        By checkbox = By.xpath("//input[@value='" + colourName + "']");
        waitClickable(checkbox).click();
        stabilizeGrid();
    }

    // ========= SORT =========
    public void sortByLowToHigh() {
        sortBy("Price: Low To High");
    }

    public void sortByHighToLow() {
        sortBy("Price: High To Low");
    }

    public void sortByLatest() {
        sortBy("Latest");
    }

    public void sortByAlphabetically() {
        sortBy("Alphabetically: A–Z");
    }

    public void sortByBestSelling() {
        sortBy("Best Selling");
    }

    private void sortBy(String option) {
        WebElement dropdown = waitClickable(SORT_DROPDOWN);
        new Select(dropdown).selectByVisibleText(option);
        stabilizeGrid();
    }
    
    // ========= Applied Filter Text ========
    
    public String getFilterList() {
    	WebElement filterList = driver.findElement(APPLIED_FILTERS);
    	return filterList.getText();
    }

    // ========= OUTPUT (SAFE) =========
    public void printFirstThreeProducts() {
        List<WebElement> titles = driver.findElements(PRODUCT_TITLES);
        List<WebElement> prices = driver.findElements(PRODUCT_PRICES);

        System.out.println("----- List of Products -----");

        int count = Math.min(3, Math.min(titles.size(), prices.size()));

        for (int i = 0; i < count ; i++) {
            System.out.println(
                    titles.get(i).getText() + " --> " + prices.get(i).getText()
            );
        }
    }
    
//    ========= Click on First page ==============
    
    public void clickOnFirstProductAndWait() {
	
	    // Ensure products are present
	    wait.until(driver ->
	        driver.findElements(CLICK_PRODUCT).size() > 0
	    );
	
	    // Click first product
	    driver.findElements(CLICK_PRODUCT).get(0).click();
	}
    
    
    public String checkProductList(){
    	return WaitUtils.waitForVisibility(driver, PRODUCT_LIST, TIMEOUT).getText();
    }
	
}

