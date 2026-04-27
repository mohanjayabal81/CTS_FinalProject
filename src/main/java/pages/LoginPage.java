package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import config.ConfigReader;

public class LoginPage {
	private WebDriver driver;
	public LoginPage(WebDriver driver){
		this.driver = driver;
	}
	@FindBy(id = "customer_email")
	private WebElement email_area;
	
	@FindBy(id = "customer_password")
	private WebElement password_area;
	
	@FindBy(xpath = "//*[@id=\"customer_login\"]/input[5]")
	private WebElement loginBtn;
	
	public boolean verifyLoginPage() {
		String currUrl = driver.getCurrentUrl();
		String expectedUrl = ConfigReader.getLoginPageURL();
		boolean urlMatch = currUrl.equals(expectedUrl);
		
		String currTitle = driver.getTitle();
		String expectedTitle = ConfigReader.getLoginPageTitle();
		boolean titleMatch = currTitle.equals(expectedTitle);
		
		return  (titleMatch && urlMatch);
	}
	
	public void loginWithData(String email_address , String password) {
		email_area.sendKeys(email_address);
		password_area.sendKeys(password);
		loginBtn.click();
	}
	
	
	
}
