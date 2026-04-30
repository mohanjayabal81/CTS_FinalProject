package tests;

import base.BaseTest;
import config.ConfigReader;
import pages.ProductListPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductListPageTest extends BaseTest {
	
	private ProductListPage plp;
	
	
    @Test(priority=3)
    public void verifyProductList(){
    	plp = new ProductListPage(driver);
        String s=plp.checkProductList();
        Assert.assertNotEquals(s,"0","Products list should be available");
    }

    @Test(priority=4)
    public void verifySorting(){
        plp.sortBy(ConfigReader.getFilterSorter("filter"));
        Assert.assertTrue(driver.getCurrentUrl().contains("sort_by=best-selling"));
        
    }
    
    @Test(priority=5)
    public void addProduct() {
    	plp.openFirstProduct();
    }

}