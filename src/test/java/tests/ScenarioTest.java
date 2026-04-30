package tests;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import utils.ExcelUtility;
import utils.ScreenshotUtils;

public class ScenarioTest extends BaseTest {
	private HomePage homePage;
	private LoginPage loginPage;
	private AccountPage accountPage;
	
	@BeforeClass()
	public void basic_setup() {
		String url = ConfigReader.getBaseURL("site.homePage.url");
		driver.get(url);
		homePage = new HomePage(driver);
		loginPage = new LoginPage(driver);
		accountPage = new AccountPage(driver);	
	}
	
	@Test
	public void authorizationScenerio() {
		Assert.assertTrue(homePage.verifyHomePage());
		homePage.clickLoginIcon();
		loginPage.verifyLoginPage();
		try {
			String [][]data = new ExcelUtility("LoginData").getData();
			for(String [] cred: data) {
				loginPage.loginWithData(cred[0], cred[1]);
				int errorMsg = driver.findElements(By.xpath("//*[text()='Incorrect email or password.']")).size();
				if(errorMsg == 0) {
					accountPage.clickLogoutBtn();
					homePage.clickLoginIcon();
				}
				else {
					String sName = "login with : " + cred[0] + " " + cred[1];
					ScreenshotUtils.takeScreenshot(driver , sName);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
			throw new AssertionError("not able to login, problem in login area");
		}
	}
}
