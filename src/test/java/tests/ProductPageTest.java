package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.ProductPage;
import utils.ExcelUtility;

	public class ProductPageTest extends BaseTest {
		private ProductPage pdp;
		
		@BeforeClass
		public void setup()  {
//			driver.get("https://www.nilkamalfurniture.com/collections/best-sellers/products/nilkamal-willy-3-door-wardrobe-with-mirror-new-wenge");
			pdp = new ProductPage(driver);
		}


	
		
		
	@Test(priority=6)
	public void verifyProductPage(){
			
	        String txt=pdp.checkProductItem();
	        Assert.assertEquals(txt,"ADD TO CART");
	    }
	
	@DataProvider(name = "pincodeData")
	public String[][] getData() throws IOException {
	    return new ExcelUtility("PincodeData").getData();
	}
	
	@Test(priority=7,dataProvider = "pincodeData")
	public void testPinCodeTest(String pincode, String expectedMessage) {
	
	    pdp.fillpincode(pincode);
	    String actualMessage = pdp.getDeliveryMessage();
	
	    Assert.assertTrue(actualMessage.contains(expectedMessage),
	            "Pincode validation failed for: " + pincode);
	}
	@Test(priority=8)
	public void verifyWishlistCnt() {
		pdp.clickWishList();
		String exp = pdp.getWishlistCountText();
		String act = "1";
		
		Assert.assertEquals(act, exp);	
	}
	
	@Test(priority=9,dependsOnMethods = {"verifyWishlistCnt"})
	public void verifyWishlistPage() {
		pdp.WishlistPage();
		Assert.assertTrue(driver.getCurrentUrl().contains("wishlist/"));
	}
	
	@Test(priority=10)
	    public void addToCart(){
	    	pdp.addItemToCart();
	    	pdp.closeSideCart();
	    }
		
	}