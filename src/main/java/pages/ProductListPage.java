package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;
import java.time.Duration;

public class ProductListPage {

    private WebDriver driver;

    private int timeout;
//    private By searchButton = By.xpath("//input[@class='submit-main-search']");
    private By sortDropdown = By.id("SortBy");
    private By productGrid = By.xpath("//div[@class='products-grid']");
    private By firstProduct = By.xpath("(//div[@class='products-grid']/div)[1]");
    private By productList=By.xpath("//span[@class='collection-total-count']");

    public ProductListPage(WebDriver driver){
        this.driver=driver;
        this.timeout = Integer.parseInt(ConfigReader.getTimeout("timeout"));
    }

    public void sortBy(String visibleText) {
        Select select = new Select(
                WaitUtils.waitForClickable(driver, sortDropdown, timeout)
        );
        select.selectByVisibleText(visibleText);

        // Wait for grid refresh after sorting
        waitForGridToReload();
    }
    
    public void openFirstProduct() {
        int attempts = 0;

        while (attempts < 3) {
            try {
                WaitUtils.waitForClickable(driver, firstProduct, timeout).click();
                return;
            } catch (StaleElementReferenceException e) {
                attempts++;
                waitForGridToReload();
            }
        }

        throw new RuntimeException("Failed to click first product due to stale DOM");
    }

    private void waitForGridToReload() {
        new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.visibilityOfElementLocated(productGrid));
    }

    public String checkProductList(){
    	return WaitUtils.waitForVisibility(driver, productList, timeout).getText();
    }

}
