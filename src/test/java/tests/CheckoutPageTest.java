package tests;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductPage;
import utils.ExcelUtility;

public class CheckoutPageTest extends BaseTest {

    private CheckoutPage checkoutPage;
//    private ProductPage productPage;
//    private CartPage cartPage;

    @BeforeClass

    public void setup() {
        checkoutPage = new CheckoutPage(driver);
//        driver.get("https://www.nilkamalfurniture.com/checkouts/cn/hWNBcZVTfdDA1mPDrDT9Kt8c/en-in?_r=AQABxVwq793YjgtUiH8-cNqNDsBPQVs-1FbkMWPe3tESu3M");
    }


    @DataProvider(name = "checkoutData")
    public String[][] getData() throws IOException {
        return new ExcelUtility("checkoutData").getData();

    }

    @Test(dataProvider = "checkoutData")
    public void testCheckoutFlow(String email, String country, String firstName,
                                 String lastName, String address, String apartment,
                                 String city, String state, String pincode,
                                 String phone,String Promo) {

        System.out.println("\n--------------------------------");

      //  checkoutPage.handleEmailIfNotLoggedIn(email);
        checkoutPage.selectCountry(country);
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterAddress(address);
        checkoutPage.enterApartment(apartment);
        checkoutPage.enterCity(city);
        checkoutPage.selectState(state);
        checkoutPage.enterPincodeWithRetry(pincode.split(","));
        checkoutPage.enterPhoneWithRetry(phone.split(","));
       // checkoutPage.applyPromoCode(Promo);
        checkoutPage.clickSave();

        System.out.println("TEST COMPLETED\n");
    }
}