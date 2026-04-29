package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.LoginPage;
import utils.ExcelReadUtility;

public class LoginPageTest extends BaseTest {

	private LoginPage lp;
	private ExcelReadUtility excelRead;

	@BeforeClass
	public void basic_setup() throws IOException {
		lp = new LoginPage(driver);
		excelRead = new ExcelReadUtility("LoginData");
		String currUrl = driver.getCurrentUrl();
		if (!currUrl.contains("login")) {
			String url = ConfigReader.getLoginPageURL("site.loginPage.url");
			driver.get(url);
		}
	}
	
	@DataProvider(name = "loginData")
	public String[][] getLoginData() throws IOException {
		String[][] data = excelRead.getData();
		return data;
//		return new String[][] { { "prabhatsingh27112001@gmail.com" , "Asdf@123" }};
		
		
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

}
