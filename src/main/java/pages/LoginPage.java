package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import config.ConfigReader;

public class LoginPage {
	private WebDriver driver;
	private WebDriverWait wait;
	public LoginPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id = "customer_email")
    private WebElement email_area;
	
	@FindBy(id = "customer_password")
    private WebElement password_area;
	
	@FindBy(xpath = "//input[@value='Login']")
    private WebElement loginBtn;
	
	
	public boolean verifyLoginPage() {
		String currUrl = driver.getCurrentUrl();
		String expectedUrl = ConfigReader.getLoginPageURL("site.loginPage.url");
		boolean urlMatch = currUrl.equals(expectedUrl);
		
		String currTitle = driver.getTitle();
		String expectedTitle = ConfigReader.getLoginPageTitle("site.loginPage.title");
		boolean titleMatch = currTitle.equals(expectedTitle);
		
		return  (titleMatch && urlMatch);
	}
	
	public void loginWithData(String email_address , String password) {

		
		email_area.sendKeys(email_address);
		password_area.sendKeys(password);
		loginBtn.click();
		

//		wait.until(ExpectedConditions.visibilityOf(email_area)).sendKeys(email_address);
//        password_area.sendKeys(password);
//        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

		
	}
	
	
	
}
