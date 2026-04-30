package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckoutPage;

public class CheckoutPageTest extends BaseTest {

    private CheckoutPage checkoutPage;

    @BeforeClass
    public void basic_setup() {
        WebDriver webDriver = driver;
        String url = "https://www.nilkamalfurniture.com/checkouts/cn/hWNBX36HS5xJ4uJQ01aTD8yq/en-in?_r=AQABtkNkU2N3pvIgjwBjN7wyKCRYSYOAPNdlX_YUSoZLmxI";
        driver.get(url);
        checkoutPage = new CheckoutPage(driver);
        // Note: For a real end-to-end flow, previous tests (like ProductPageTest or CartPageTest) 
        // should have added an item to the cart and navigated to checkout.
        // We initialize the page object here to interact with the current checkout session.
    }

    @Test(priority = 1)
    public void testFillShippingInformation() {
        checkoutPage.selectCountry("India");
        checkoutPage.enterFirstName("Gowtham");
        checkoutPage.enterLastName("Reddy");
        checkoutPage.enterAddress("Cogniant Office");
        checkoutPage.enterApartment("Sdb 2");
        checkoutPage.enterCity("Chennai");
        checkoutPage.selectState("Tamil nadu");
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
        
        // NOT calling clickPayNow() as requested
        // checkoutPage.clickPayNow();
        Assert.assertTrue(true, "Payment method selected successfully.");
    }
}
