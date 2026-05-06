package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {
	private WebDriver driver;

	public AccountPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//	@FindBy(className = "log_out_opt")
	private By logoutBtn=By.className("log_out_opt");

//	@FindBy(className = "new_logo")
	private By homePageLogo=By.className("new_logo");

	
	public boolean verifyAccountPage() {
		String url = driver.getCurrentUrl();
		boolean urlMatch = url.contains("https://www.nilkamalfurniture.com/account");
		return urlMatch;
	}
	public void clickLogoutBtn() {
		driver.findElement(logoutBtn).click();
	}

	public void goToHomePage() {
		driver.findElement(homePageLogo).click();
	}
}
