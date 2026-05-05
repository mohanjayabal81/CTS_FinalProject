package tests;

import base.BaseTest;
import org.testng.Assert;
<<<<<<< HEAD
import org.testng.annotations.Test;
import pages.ProductListPage;
import pages.ProductPage;

public class ProductPageTest extends BaseTest {

@Test
    public void verifyProductPage(){
        String txt=pdp.checkProductItem();
        Assert.assertEquals(txt,"Add to Cart");
    }

    public void verifyAddToCart(){

    }
=======
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.ProductListPage;
import pages.ProductPage;
>>>>>>> 7f432014f63827d6aeb8ef92f230a8d408726435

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