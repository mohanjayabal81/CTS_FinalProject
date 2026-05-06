package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtils;


public class CheckoutPage {

    private WebDriver driver;
    private static final int TIMEOUT = 5;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    


    private final By emailField = By.id("email");
    private final By pincodeField = By.name("postalCode");
    private final By phoneField = By.xpath("//input[@name='phone']");
//    private By appliedPromo = By.id("reduction-tags");

//    @FindBy(name = "countryCode")
//    private WebElement countryDropdown;
    
    private final By countryDropdown = By.name("countryCode");

//    @FindBy(name = "firstName")
//    private WebElement firstNameInput;
    private final By firstNameInput = By.name("countryCode");

//    @FindBy(name = "lastName")
//    private WebElement lastNameInput;
    
    private final By lastNameInput = By.name("countryCode");

//    @FindBy(name = "address1")
//    private WebElement addressInput;
    
    private final By addressInput = By.name("countryCode");

//    @FindBy(name = "address2")
//    private WebElement apartmentInput;
    
    private final By apartmentInput = By.name("countryCode");

//    @FindBy(name = "city")
//    private WebElement cityInput;
    
    private final By cityInput = By.name("countryCode");

//    @FindBy(name = "zone")
//    private WebElement stateDropdown;
    
    private final By stateDropdown = By.name("countryCode");

//    @FindBy(name = "reductions")
//    private WebElement reductions;
    
    private final By reductions = By.name("countryCode");

//    @FindBy(id = "save_shipping_information")
//    private WebElement saveButton;
    
    private final By saveButton = By.name("countryCode");


    public void handleEmailIfNotLoggedIn(String email) {
        if (!driver.findElements(emailField).isEmpty()) {

            WebElement input = WaitUtils.waitForVisibility(driver, emailField, TIMEOUT);

            input.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
            input.sendKeys(email);
            input.sendKeys(Keys.TAB);

            System.out.println("Email entered: " + email);
        } else {
            System.out.println("User already logged in");
        }
    }



    public void selectCountry(String country) {
        WaitUtils.waitForVisibility(driver, countryDropdown, TIMEOUT).sendKeys(country);
    }

    public void enterFirstName(String name) {
        WebElement el = WaitUtils.waitForVisibility(driver, firstNameInput, TIMEOUT);
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(name);
    }

    public void enterLastName(String name) {
        WebElement el = WaitUtils.waitForVisibility(driver, lastNameInput, TIMEOUT);
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(name);
    }

    public void enterAddress(String address) {
        WebElement el = WaitUtils.waitForVisibility(driver, addressInput, TIMEOUT);
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(address);
        el.sendKeys(Keys.TAB);
    }

    public void enterApartment(String apartment) {
        if (apartment != null && !apartment.isEmpty()) {
            WebElement el = WaitUtils.waitForVisibility(driver, apartmentInput, TIMEOUT);
            el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
            el.sendKeys(apartment);
        }
    }

    public void enterCity(String city) {
        WebElement el = WaitUtils.waitForVisibility(driver, cityInput, TIMEOUT);
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(city);
        el.sendKeys(Keys.TAB);
    }

    public void selectState(String state) {
        WaitUtils.waitForVisibility(driver, stateDropdown, TIMEOUT).sendKeys(state);
    }

    // ========= PROMO =========

    public boolean applyPromoCode(String code) {

        WebElement el = WaitUtils.waitForVisibility(driver, reductions, TIMEOUT);

        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(code);
        el.sendKeys(Keys.ENTER);

        try {
            By applied = By.xpath("//span[text()='" + code + "']");

            WaitUtils.waitForVisibility(driver, applied, TIMEOUT);

            System.out.println("Promo applied: " + code);
            return true;

        } catch (Exception e) {
            System.out.println("Promo failed: " + code);
            return false;
        }
    }


    public boolean enterPincodeWithRetry(String... pincodes) {

        WebElement pin = WaitUtils.waitForPresence(driver, pincodeField, TIMEOUT);

        for (String code : pincodes) {
            try {
                pin.click();
                pin.sendKeys(Keys.CONTROL + "a", Keys.DELETE);

                pin.sendKeys(code);
                pin.sendKeys(Keys.TAB);

                String value = pin.getAttribute("value");
                String invalid = pin.getAttribute("aria-invalid");

                System.out.println("PIN: " + code + " | value=" + value + " | status=" + invalid);

                if (!value.equals(code)) continue;

                if (invalid == null || invalid.equals("false")) {
                    System.out.println("PIN valid: " + code);
                    return true;
                }

            } catch (Exception e) {
                System.out.println("PIN error: " + code);
            }
        }

        return false;
    }



    public boolean enterPhoneWithRetry(String... phones) {

        WebElement phone = WaitUtils.waitForPresence(driver, phoneField, TIMEOUT);

        for (String ph : phones) {
            try {
                phone.click();
                phone.sendKeys(Keys.CONTROL + "a", Keys.DELETE);

                phone.sendKeys(ph);
                phone.sendKeys(Keys.TAB);

                String value = phone.getAttribute("value");
                String invalid = phone.getAttribute("aria-invalid");

                System.out.println("Phone: " + ph + " | value=" + value + " | status=" + invalid);

                if (!value.contains(ph.substring(5))) continue;

                if (invalid == null || invalid.equals("false")) {
                    System.out.println("Phone valid: " + ph);
                    return true;
                }

            } catch (Exception e) {
                System.out.println("Phone error: " + ph);
            }
        }

        return false;
    }

    public void clickSave() {
        WaitUtils.waitForClickable(driver, saveButton, TIMEOUT).click();
        System.out.println("Shipping info saved");
    }
}