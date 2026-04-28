package tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class CartPageTest extends BaseTest {

    @Test
    public void verifyCartPage(){
        cartPage.getCartCount();
        cartPage.openCart();
    }

    @Test
    public void verifyCheckOutPage(){
        cartPage.proceedToCheckout();
    }
}
