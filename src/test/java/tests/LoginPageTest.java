package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.LoginPage;

public class LoginPageTest extends BaseTest {

	private LoginPage lp;

	@BeforeClass
	public void basic_setup() {
		lp = new LoginPage(driver);
		String currUrl = driver.getCurrentUrl();
		if (!currUrl.contains("login")) {
			String url = ConfigReader.getLoginPageURL("site.loginPage.url");
			driver.get(url);
		}
	}

	@DataProvider(name = "loginData")
	public String[][] getLoginData() {
		return new String[][] { { "prabhatsingh27112001@gmail.com" , "Asdf@123" }};
	}

	@Test(priority = 0)
	public void LoginPageVerification() {
		boolean verifyPage = lp.verifyLoginPage();
		Assert.assertTrue(verifyPage);
	}


	@Test(priority = 1, dataProvider = "loginData")
	public void login(String email, String password){
		   lp.loginWithData(email, password);
		   Assert.assertTrue(driver.getCurrentUrl().contains("account"));
	}


	public void clickSignOut() {
		
	}
}
