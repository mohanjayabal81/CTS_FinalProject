package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.wait.pollingEvery(Duration.ofMillis(300));
        PageFactory.initElements(driver, this);
    }
    
    


    private By emailField = By.id("email");
    private By pincodeField = By.name("postalCode");
    private By phoneField = By.xpath("//input[@name='phone']");
//    private By appliedPromo = By.id("reduction-tags");

    @FindBy(name = "countryCode")
    private WebElement countryDropdown;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "reductions")
    private WebElement reductions;

    @FindBy(xpath = "//*[@id=\"Form2810\"]/div[1]/div/button")
    private WebElement applyDiscount;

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
            System.out.println("⚡ User already logged in");
        }
    }

    // ========= BASIC =========


    public void selectCountry(String country) {
        wait.until(ExpectedConditions.visibilityOf(countryDropdown)).sendKeys(country);
    }


    public boolean applyPromoCode(String code) {

        WebElement el = wait.until(ExpectedConditions.visibilityOf(reductions));

        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(code);
        el.sendKeys(Keys.ENTER);

        try {
            By applied = By.xpath("//span[text()='" + code + "']");

            wait.until(ExpectedConditions.visibilityOfElementLocated(applied));

            System.out.println("✅ Promo applied: " + code);
            return true;

        } catch (TimeoutException e) {
            System.out.println("❌ Promo failed: " + code);
            return false;
        }
    }

//    public void reductions(String code) {
//        WebElement el = wait.until(ExpectedConditions.visibilityOf(reductions));
//        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
//        el.sendKeys(code);
//        el.sendKeys(Keys.ENTER); try{Thread.sleep(10000);}catch (Exception e){}
//    }

    public void enterFirstName(String name) {
        WebElement el = wait.until(ExpectedConditions.visibilityOf(firstNameInput));
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(name);
    }

    public void enterLastName(String name) {
        WebElement el = wait.until(ExpectedConditions.visibilityOf(lastNameInput));
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(name);
    }

    public void enterAddress(String address) {
        WebElement el = wait.until(ExpectedConditions.visibilityOf(addressInput));
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(address);
        el.sendKeys(Keys.TAB);
    }

    public void enterApartment(String apartment) {
        if (apartment != null && !apartment.isEmpty()) {
            WebElement el = wait.until(ExpectedConditions.visibilityOf(apartmentInput));
            el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
            el.sendKeys(apartment);
        }
    }

    public void enterCity(String city) {
        WebElement el = wait.until(ExpectedConditions.visibilityOf(cityInput));
        el.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        el.sendKeys(city);
        el.sendKeys(Keys.TAB);
    }

    public void selectState(String state) {
        wait.until(ExpectedConditions.visibilityOf(stateDropdown)).sendKeys(state);
    }

    // ========= PIN =========

    public boolean enterPincodeWithRetry(String... pincodes) {

        WebElement pin = wait.until(
                ExpectedConditions.presenceOfElementLocated(pincodeField)
        );

        for (String code : pincodes) {
            try {
                pin.click();
                pin.sendKeys(Keys.CONTROL + "a", Keys.DELETE);

                Thread.sleep(100);

                pin.sendKeys(code);
                pin.sendKeys(Keys.TAB);

                Thread.sleep(200);

                String value = pin.getAttribute("value");
                String invalid = pin.getAttribute("aria-invalid");

                System.out.println(" PIN: " + code + " | field=" + value + " | status=" + invalid);

                if (!value.equals(code)) continue;

                if (invalid == null || invalid.equals("false")) {
                    System.out.println(" PIN VALID: " + code);
                    return true;
                }

            } catch (Exception e) {
                System.out.println(" PIN error: " + code);
            }
        }

        System.out.println("❌ No valid PIN found");
        return false;
    }

    // ========= PHONE =========

    public boolean enterPhoneWithRetry(String... phones) {

        WebElement phone = wait.until(
                ExpectedConditions.presenceOfElementLocated(phoneField)
        );

        for (String ph : phones) {
            try {
                phone.click();
                phone.sendKeys(Keys.CONTROL + "a", Keys.DELETE);

                Thread.sleep(100);

                phone.sendKeys(ph);
                phone.sendKeys(Keys.TAB);

                Thread.sleep(200);

                String value = phone.getAttribute("value");
                String invalid = phone.getAttribute("aria-invalid");

                System.out.println("👉 Phone: " + ph + " | field=" + value + " | status=" + invalid);

                if (!value.equals(ph)) continue;

                if (invalid == null || invalid.equals("false")) {
                    System.out.println("✅ Phone VALID: " + ph);
                    return true;
                }

            } catch (Exception e) {
                System.out.println("⚠ Phone error: " + ph);
            }
        }

        System.out.println("❌ No valid phone found");
        return false;
    }

    // ========= SAVE =========

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
        System.out.println("Shipping info saved");
    }
}