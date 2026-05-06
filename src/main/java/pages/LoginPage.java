package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import config.ConfigReader;

public class LoginPage {
	private WebDriver driver;
//	private WebDriverWait wait;
	public LoginPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
//	@FindBy(id = "customer_email")
//    private WebElement email_area;
	By email_area=By.id("customer_email");
	
//	@FindBy(id = "customer_password")
//    private WebElement password_area;
	By password_area=By.id("customer_password");
	
//	@FindBy(xpath = "//input[@value='Login']")
//    private WebElement loginBtn;
	By loginBtn=By.xpath("//input[@value='Login']");
	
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

		driver.findElement(email_area).clear();
//		email_area.clear();
		driver.findElement(email_area).sendKeys(email_address);
//		password_area.clear();
		driver.findElement(password_area).clear();
		
		driver.findElement(password_area).sendKeys(password);
		driver.findElement(loginBtn).click();
		
//		wait.until(ExpectedConditions.visibilityOf(email_area)).sendKeys(email_address);
//        password_area.sendKeys(password);
//        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

		
	}
	
	
	
}
