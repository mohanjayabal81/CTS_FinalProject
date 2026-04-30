package pages;

import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utils.WaitUtils;

public class ProductListPage {

    private WebDriver driver;
    private static final int TIMEOUT = 20;

    // Constructor
    public ProductListPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By priceDropdownLocator = By.xpath("//span[normalize-space()='Price']");
    private By categoryDropdownLocator = By.xpath("//span[text()='Category']");
    private By materialDropdownLocator = By.xpath("//span[text()='Material']");

    private By minPriceInputLocator = By.name("filter.v.price.gte");
    private By maxPriceInputLocator = By.name("filter.v.price.lte");
    private By applyPriceButtonLocator = By.xpath("//button[text()='Apply']");

    private By sortByDropdownLocator = By.id("SortBy");

    private By productTitlesLocator = By.xpath("//div[@class='new__product_details']/child::h3");
    private By productPricesLocator = By.xpath("//span[@class='new_product_selling money']");

    // ACTION METHODS

    // PRICE FILTER
    public void filterByPrice(String min, String max) {
        WaitUtils.waitForClickableElement(driver, driver.findElement(priceDropdownLocator), TIMEOUT).click();

        if (min != null && !min.isEmpty()) {
            WebElement minPriceInput = WaitUtils.waitForElement(driver, driver.findElement(minPriceInputLocator), TIMEOUT);
            minPriceInput.clear();
            minPriceInput.sendKeys(min);
        }

        if (max != null && !max.isEmpty()) {
            WebElement maxPriceInput = WaitUtils.waitForElement(driver, driver.findElement(maxPriceInputLocator), TIMEOUT);
            maxPriceInput.clear();
            maxPriceInput.sendKeys(max);
        }

        WebElement applyButton = driver.findElement(applyPriceButtonLocator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", applyButton);

        // Wait for grid reload
        String oldFirstProduct = driver.findElement(productTitlesLocator).getText();
        WaitUtils.waitForGridReload(driver, productTitlesLocator, TIMEOUT);
    }

    // CATEGORY FILTER with FluentWait
    public void selectCategory(String categoryName) {
        By categoryLocator = By.xpath("//input[@name='filter.p.m.custom.category' and @value='" + categoryName + "']");

        FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(StaleElementReferenceException.class)
                .ignoring(org.openqa.selenium.NoSuchElementException.class);

        WebElement dropdown = fluentWait.until(ExpectedConditions.elementToBeClickable(categoryDropdownLocator));
        dropdown.click();

        WebElement checkbox = fluentWait.until(ExpectedConditions.elementToBeClickable(categoryLocator));
        checkbox.click();

        String oldFirstProduct = driver.findElement(productTitlesLocator).getText();
        WaitUtils.waitForGridReload(driver, productTitlesLocator, TIMEOUT);
    }

    // MATERIAL FILTER with FluentWait
    public void selectMaterial(String materialName) {
        By materialLocator = By.xpath("//input[@value='" + materialName + "']");

        FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(StaleElementReferenceException.class)
                .ignoring(NoSuchElementException.class);

        WebElement dropdown = fluentWait.until(ExpectedConditions.elementToBeClickable(materialDropdownLocator));
        dropdown.click();

        WebElement checkbox = fluentWait.until(ExpectedConditions.elementToBeClickable(materialLocator));
        checkbox.click();

        String oldFirstProduct = driver.findElement(productTitlesLocator).getText();
        WaitUtils.waitForGridReload(driver, productTitlesLocator, TIMEOUT);
    }

    // SORT METHODS
    public void sortByLowToHigh() {
        sortBy("Price: Low To High");
        String oldFirstProduct = driver.findElement(productTitlesLocator).getText();
        WaitUtils.waitForGridReload(driver, productTitlesLocator, oldFirstProduct, TIMEOUT);
    }

    public void sortByHighToLow() {
        sortBy("Price: High To Low");
        WaitUtils.waitForGridReload(driver, productTitlesLocator, TIMEOUT);
    }



    public void sortByLatest() { sortBy("Latest"); }
    public void sortByAlphabetically() { sortBy("Alphabetically: A–Z"); }
    public void sortByBestSelling() { sortBy("Best Selling"); }

    public void sortBy(String sortOption) {
        WebElement sortDropdown = WaitUtils.waitForElement(driver, driver.findElement(sortByDropdownLocator), TIMEOUT);
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(sortOption);
    }

    // OUTPUT
    public void printFirstThreeProducts() {
        System.out.println("----- First 3 Products After Filter & Sort -----");

        List<WebElement> titles = driver.findElements(productTitlesLocator);
        List<WebElement> prices = driver.findElements(productPricesLocator);

        for (int i = 0; i < 3 && i < titles.size() && i < prices.size(); i++) {
            try {
                System.out.println(titles.get(i).getText() + " --> " + prices.get(i).getText());
            } catch (StaleElementReferenceException e) {
                titles = driver.findElements(productTitlesLocator);
                prices = driver.findElements(productPricesLocator);
                System.out.println(titles.get(i).getText() + " --> " + prices.get(i).getText());
            }
        }
    }
}
