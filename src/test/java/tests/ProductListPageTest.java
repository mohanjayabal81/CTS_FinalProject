package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductListPage;

public class ProductListPageTest extends BaseTest {

    @Test
    public void verifySorting(){
        plp.sortBy(ConfigReader.getFilterSorter("filter"));
        Assert.assertTrue(driver.getCurrentUrl().contains("sort_by=best-selling"));
    }

    @Test
    public void verifyProductList(){
        plp.openFirstProduct();
        String s=plp.checkProductList();
        Assert.assertNotEquals(s,"0","Products list should be available");
    }


}
