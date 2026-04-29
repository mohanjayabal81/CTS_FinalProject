package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountPage {
	@FindBy(linkText = "LOGOUT")
	private WebElement logoutBtn;
	
	@FindBy(className = "new_logo")
	private WebElement homePageLogo;
	
	public void clickLogoutBtn() {
		logoutBtn.click();
	}
	
	public void goToHomePage() {
		homePageLogo.click();
	}
}
