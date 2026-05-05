package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class CheckoutPage {
    private WebDriver driver;
    private static final int TIMEOUT = 10;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(id = "Select0")
    private WebElement countryDropdown;

    @FindBy(id = "TextField0")
    private WebElement firstNameInput;

    @FindBy(id = "TextField1")
    private WebElement lastNameInput;

    @FindBy(id = "shipping-address1")
    private WebElement addressInput;

    @FindBy(id = "TextField2")
    private WebElement apartmentInput;

    @FindBy(id = "TextField3")
    private WebElement cityInput;

    @FindBy(id = "Select1")
    private WebElement stateDropdown;

    @FindBy(id = "TextField4")
    private WebElement pincodeInput;

    @FindBy(id = "TextField5")
    private WebElement phoneInput;

    @FindBy(id = "save_shipping_information")
    private WebElement saveShippingInfoButton;

    @FindBy(xpath = "//input[contains(@id, 'Razorpay')]")
    private WebElement paymentRazorpay;

    @FindBy(xpath = "//input[contains(@id, 'EMI')]")
    private WebElement paymentEMI;

    @FindBy(id = "billing_address_selector-shipping_address")
    private WebElement sameAsShippingBillingAddress;

    @FindBy(id = "billing_address_selector-custom_billing_address")
    private WebElement customBillingAddress;

    @FindBy(id = "ReductionsInput0")
    private WebElement discountCodeInput;

    @FindBy(xpath = "//button[@aria-label='Apply Discount Code']")
    private WebElement applyDiscountButton;

    @FindBy(id = "marketing_opt_in")
    private WebElement emailMeCheckbox;

    @FindBy(id = "checkout-pay-button")
    private WebElement payNowButton;

    // Actions
//    public void selectCountry(String country) {
//        WaitUtils.waitForElement(driver, countryDropdown, TIMEOUT).sendKeys(country);
//    }

    public void enterFirstName(String firstName) {
        WaitUtils.waitForElement(driver, firstNameInput, TIMEOUT).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        WaitUtils.waitForElement(driver, lastNameInput, TIMEOUT).sendKeys(lastName);
    }

    public void enterAddress(String address) {
        WaitUtils.waitForElement(driver, addressInput, TIMEOUT).sendKeys(address);
    }

    public void enterApartment(String apartment) {
        WaitUtils.waitForElement(driver, apartmentInput, TIMEOUT).sendKeys(apartment);
    }

    public void enterCity(String city) {
        WaitUtils.waitForElement(driver, cityInput, TIMEOUT).sendKeys(city);
    }

    public void selectState(String state) {
        WaitUtils.waitForElement(driver, stateDropdown, TIMEOUT).sendKeys(state);
    }

    public void enterPincode(String pincode) {
        WaitUtils.waitForElement(driver, pincodeInput, TIMEOUT).sendKeys(pincode);
    }

    public void enterPhone(String phone) {
        WaitUtils.waitForElement(driver, phoneInput, TIMEOUT).sendKeys(phone);
    }

    public void clickSaveShippingInfo() {
        WaitUtils.waitForClickableElement(driver, saveShippingInfoButton, TIMEOUT).click();
    }

    public void selectRazorpayPayment() {
        WaitUtils.waitForClickableElement(driver, paymentRazorpay, TIMEOUT).click();
    }

    public void selectEMIPayment() {
        WaitUtils.waitForClickableElement(driver, paymentEMI, TIMEOUT).click();
    }

    public void selectSameAsShippingAddress() {
        WaitUtils.waitForClickableElement(driver, sameAsShippingBillingAddress, TIMEOUT).click();
    }

    public void selectCustomBillingAddress() {
        WaitUtils.waitForClickableElement(driver, customBillingAddress, TIMEOUT).click();
    }

    public void enterDiscountCode(String code) {
        WaitUtils.waitForElement(driver, discountCodeInput, TIMEOUT).sendKeys(code);
    }

    public void clickApplyDiscount() {
        WaitUtils.waitForClickableElement(driver, applyDiscountButton, TIMEOUT).click();
    }

    public void toggleEmailMeCheckbox() {
        WaitUtils.waitForClickableElement(driver, emailMeCheckbox, TIMEOUT).click();
    }

    public void clickPayNow() {
        WaitUtils.waitForClickableElement(driver, payNowButton, TIMEOUT).click();
    }
}
