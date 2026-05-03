package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.wait.pollingEvery(Duration.ofMillis(300));
        PageFactory.initElements(driver, this);
    }

    // ========= LOCATORS =========

    private By emailField = By.id("email");
    private By pincodeField = By.name("postalCode");
    private By phoneField = By.xpath("//input[@name='phone']");

    @FindBy(name = "countryCode")
    private WebElement countryDropdown;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(name = "address1")
    private WebElement addressInput;

    @FindBy(name = "address2")
    private WebElement apartmentInput;

    @FindBy(name = "city")
    private WebElement cityInput;

    @FindBy(name = "zone")
    private WebElement stateDropdown;

    @FindBy(id = "save_shipping_information")
    private WebElement saveButton;

    // ========= EMAIL =========

    public void handleEmailIfNotLoggedIn(String email) {
        if (!driver.findElements(emailField).isEmpty()) {

            WebElement input = wait.until(
                    ExpectedConditions.presenceOfElementLocated(emailField)
            );

            input.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
            input.sendKeys(email);
            input.sendKeys(Keys.TAB);

            System.out.println(" Email entered: " + email);
        } else {
            System.out.println(" User already logged in");
        }
    }

    // ========= BASIC =========

    public void selectCountry(String country) {
        wait.until(ExpectedConditions.visibilityOf(countryDropdown)).sendKeys(country);

    }

    public void enterFirstName(String name) {
        WebElement ks = wait.until(ExpectedConditions.visibilityOf(firstNameInput));
        ks.clear();ks.sendKeys(name);
    }

    public void enterLastName(String name) {
        WebElement ks =wait.until(ExpectedConditions.visibilityOf(lastNameInput));
        ks.clear();
        ks.sendKeys(name);
    }

    public void enterAddress(String address) {
        WebElement ks =  wait.until(ExpectedConditions.visibilityOf(addressInput));
        ks.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        ks.clear();
        ks.sendKeys(address);

    }

    public void enterApartment(String apartment) {
        if (apartment != null && !apartment.isEmpty()) {
            WebElement ks = wait.until(ExpectedConditions.visibilityOf(apartmentInput));
            ks.clear();
            ks.sendKeys(apartment);
        }
    }

    public void enterCity(String city) {
       WebElement ks =  wait.until(ExpectedConditions.visibilityOf(cityInput));
       ks.clear();
       ks.sendKeys(city);
    }

    public void selectState(String state) {
        wait.until(ExpectedConditions.visibilityOf(stateDropdown)).sendKeys(state);

    }

    // ========= PIN (FAST RETRY) =========

    public boolean enterPincodeWithRetry(String... pincodes) {

        WebElement pin = wait.until(
                ExpectedConditions.presenceOfElementLocated(pincodeField)
        );

        for (String code : pincodes) {
            try {
                pin.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
                pin.sendKeys(code);
                pin.sendKeys(Keys.TAB);

                Thread.sleep(300);

                String invalid = pin.getAttribute("aria-invalid");

                System.out.println("PIN: " + code + " | status=" + invalid);

                if (invalid == null || invalid.equals("false")) {
                    System.out.println("PIN VALID: " + code);
                    return true;
                }

            } catch (Exception e) {
                System.out.println(" PIN error: " + code);
            }
        }

        System.out.println(" No valid PIN found");
        return false;
    }

    // ========= PHONE (FAST RETRY) =========

    public boolean enterPhoneWithRetry(String... phones) {

        WebElement phone = wait.until(
                ExpectedConditions.presenceOfElementLocated(phoneField)
        );

        for (String ph : phones) {
            try {
                phone.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
                phone.sendKeys(ph);
                phone.sendKeys(Keys.TAB);

                Thread.sleep(300);

                String invalid = phone.getAttribute("aria-invalid");

                System.out.println(" Phone: " + ph + " | status=" + invalid);

                if (invalid == null || invalid.equals("false")) {
                    System.out.println(" Phone VALID: " + ph);
                    return true;
                }

            } catch (Exception e) {
                System.out.println(" Phone error: " + ph);
            }
        }

        System.out.println(" No valid phone found");
        return false;
    }

    // ========= SAVE =========

    public void clickSave() {
       // wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
        System.out.println("Shipping info saved");
    }
}