package tests;

import base.BaseTest;
import org.testng.Assert;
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

}
