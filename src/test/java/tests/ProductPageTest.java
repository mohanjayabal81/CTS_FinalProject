package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.ProductListPage;
import pages.ProductPage;

public class ProductPageTest extends BaseTest {
	private ProductPage pdp;
	
	@BeforeClass
	public void setup() {
		pdp = new ProductPage(driver);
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