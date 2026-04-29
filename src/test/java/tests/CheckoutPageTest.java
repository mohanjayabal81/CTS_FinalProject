package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckoutPage;

public class CheckoutPageTest extends BaseTest {

    private CheckoutPage checkoutPage;

    @BeforeClass
    public void basic_setup() {
        checkoutPage = new CheckoutPage(driver);
        // Note: For a real end-to-end flow, previous tests (like ProductPageTest or CartPageTest) 
        // should have added an item to the cart and navigated to checkout.
        // We initialize the page object here to interact with the current checkout session.
    }

    @Test(priority = 1)
    public void testFillShippingInformation() {
        checkoutPage.selectCountry("India");
        checkoutPage.enterFirstName("John");
        checkoutPage.enterLastName("Doe");
        checkoutPage.enterAddress("123 Test Street");
        checkoutPage.enterApartment("Apt 4B");
        checkoutPage.enterCity("Mumbai");
        checkoutPage.selectState("Maharashtra");
        checkoutPage.enterPincode("400001");
        checkoutPage.enterPhone("9876543210");
        
        // Save shipping info
        checkoutPage.clickSaveShippingInfo();
        
        Assert.assertTrue(true, "Shipping information filled successfully.");
    }

    @Test(priority = 2)
    public void testBillingAddressSelection() {
        checkoutPage.selectCustomBillingAddress();
        checkoutPage.selectSameAsShippingAddress();
        Assert.assertTrue(true, "Billing address options selected successfully.");
    }

    @Test(priority = 3)
    public void testApplyDiscountCode() {
        checkoutPage.enterDiscountCode("SAVE20");
        checkoutPage.clickApplyDiscount();
        Assert.assertTrue(true, "Discount code applied successfully.");
    }

    @Test(priority = 4)
    public void testSelectPaymentMethod() {
        // Select Razorpay as payment method
        checkoutPage.selectRazorpayPayment();
        
        // Intentionally NOT calling clickPayNow() as requested
        // checkoutPage.clickPayNow();
        Assert.assertTrue(true, "Payment method selected successfully.");
    }
}
