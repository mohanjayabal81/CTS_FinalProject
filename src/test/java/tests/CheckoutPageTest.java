package tests;

<<<<<<< HEAD
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
=======
import org.testng.annotations.*;
>>>>>>> bb0ccf6 (fixed checkout issues)
import pages.CheckoutPage;
import base.BaseTest;
import utils.ExcelUtility;

import java.io.IOException;

public class CheckoutPageTest extends BaseTest {

    private CheckoutPage checkoutPage;

    @BeforeClass
<<<<<<< HEAD
    public void basic_setup() {
        WebDriver webDriver = driver;
        String url = "https://www.nilkamalfurniture.com/checkouts/cn/hWNBX36HS5xJ4uJQ01aTD8yq/en-in?_r=AQABtkNkU2N3pvIgjwBjN7wyKCRYSYOAPNdlX_YUSoZLmxI";
        driver.get(url);
=======
    public void setup() {
>>>>>>> bb0ccf6 (fixed checkout issues)
        checkoutPage = new CheckoutPage(driver);
        driver.get("https://www.nilkamalfurniture.com/checkouts/cn/hWNBcZVTfdDA1mPDrDT9Kt8c/en-in?_r=AQABO6gvz5yEZWxqDRfODas0YTnr0ScL4Zxjkqusygug14I");
    }

    @DataProvider(name = "checkoutData")
    public String[][] getData() throws IOException {
        return new ExcelUtility("checkoutData").getData();
    }

    @Test(dataProvider = "checkoutData")
    public void testCheckoutFlow(String email, String country, String firstName,
                                 String lastName, String address, String apartment,
                                 String city, String state, String pincode,
                                 String phone) {

        System.out.println("\n--------------------------------");

        checkoutPage.handleEmailIfNotLoggedIn(email);
        checkoutPage.selectCountry(country);
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterAddress(address);
        checkoutPage.enterApartment(apartment);
        checkoutPage.enterCity(city);
        checkoutPage.selectState(state);

        checkoutPage.enterPincodeWithRetry(pincode.split(","));
        checkoutPage.enterPhoneWithRetry(phone.split(","));

        checkoutPage.clickSave();

        System.out.println("TEST COMPLETED\n");
    }
}