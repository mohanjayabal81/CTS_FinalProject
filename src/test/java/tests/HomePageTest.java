package tests;
 
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.HomePage;

public class HomePageTest extends BaseTest {
	
	private HomePage homePage;
	
	@BeforeClass
	public void basic_setup() {
		homePage = new HomePage(driver);
		String currUrl = driver.getCurrentUrl();
		String url = ConfigReader.getBaseURL("site.homePage.url");
		if(!currUrl.equals("https://www.nilkamalfurniture.com/")) {
			driver.get(url);
		}
	}
	
 
 
	    @Test(priority = 1)
	    public void verifyHomePageLogo() {
	    	homePage = new HomePage(driver);
	        boolean homePageVerified = homePage.verifyHomePage();
	        Assert.assertTrue(homePageVerified , "Home page logo is not displayed!");
	    }
 
	    @Test(priority = 2)
	    public void verifySearchFunctionality() {
	        String searchItem = ConfigReader.getSearchData();
	        System.out.println(searchItem);
	        homePage.searchForProduct(searchItem);
	        Assert.assertTrue(driver.getTitle().contains(searchItem),"Search result page title does not contain the search term.");
	    }
 
//	    @Test(priority = 3)
//	    public void verifyLoginNavigation() {
//	        homePage.clickLoginIcon();
//	        
//	    }
}