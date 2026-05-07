package tests;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.HomePage;
import pages.LoginPage;
import utils.ExcelUtility;


@Test(groups="login")
public class LoginPageTest extends BaseTest {

	private LoginPage lp;
	private ExcelUtility excelRead;
	private HomePage homePage;
	

	@BeforeClass
	public void basic_setup() throws IOException {
		lp = new LoginPage(driver);
		excelRead = new ExcelUtility("LoginData");
		String currUrl = driver.getCurrentUrl();
		if (!currUrl.contains("login")) {
			homePage = new HomePage(driver);
			driver.get(ConfigReader.getBaseURL());
//			String url = ConfigReader.getLoginPageURL("site.loginPage.url");
//			driver.get(url);
		}
	}

	@DataProvider(name = "loginData")
	public String[][] getLoginData() throws IOException {
		String[][] data = excelRead.getData();
		return data;
//		return new String[][] { { "prabhatsingh27112001@gmail.com" , "Asdf@123" }};

	}

	@Test(priority = 1)
	public void LoginPageVerification() {
		boolean verifyPage = lp.verifyLoginPage();
		Assert.assertTrue(verifyPage);

	}

	@Test(priority = 2, dataProvider = "loginData")
	public void login(String email, String password) {
		lp.loginWithData(email, password);
		Reporter.getCurrentTestResult().setAttribute("email", email);
		Assert.assertTrue(driver.getCurrentUrl().contains("account"));
	}

	@Test(priority = 3)
	public void clickLogo() {
		driver.findElement(By.xpath("//div[@class='new_logo']")).click();
	}
	
	@Test(priority = 0)
    public void verifyLoginNavigation() {
        homePage.clickLoginIcon();
        
    }

}
