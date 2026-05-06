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
	public void setup() throws InterruptedException {
		pdp = new ProductPage(driver);
//		driver.get("https://www.nilkamalfurniture.com/collections/best-sellers/products/nilkamal-willy-3-door-wardrobe-with-mirror-new-wenge");
	}

//    if(!url.contains("products")) {
//    	for (int i = 0; i < 1; i++) {
//    	    try {
//    	        driver.get(ConfigReader.getProductPageUrl());
//    	        break;
//    	    } catch (Exception e) {
//    	        driver.navigate().refresh();
//    	    }
//    	}
////    	driver.get(ConfigReader.getProductPageUrl());
//    	pdp = new ProductPage(driver);
//    }
	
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
    public void verifyAddToCart(){
    	pdp.addItemToCart();
    	
    	pdp.closeSideCart();
    }
	
}