package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.ProductPage;


public class ProductPageTest extends BaseTest {
	private ProductPage pdp;
	
	@BeforeClass
	public void basic_setup(){
        String url = driver.getCurrentUrl();
        if(!url.contains("products")) {
        	for (int i = 0; i < 1; i++) {
        	    try {
        	        driver.get(ConfigReader.getProductPageUrl());
        	        break;
        	    } catch (Exception e) {
        	        driver.navigate().refresh();
        	    }
        	}
//        	driver.get(ConfigReader.getProductPageUrl());
        	pdp = new ProductPage(driver);
        }
    }
 

	
@Test(priority=6)
public void verifyProductPage(){
		
        String txt=pdp.checkProductItem();
        Assert.assertEquals(txt,"ADD TO CART");
}

@Test(priority=7)
    public void verifyAddToCart(){
    	pdp.addItemToCart();
    	
    	pdp.closeSideCart();
    }
	
}