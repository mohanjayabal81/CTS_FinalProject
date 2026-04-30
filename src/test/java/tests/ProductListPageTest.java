
package tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.HomePage;
import pages.ProductListPage;

public class ProductListPageTest extends BaseTest{
	private HomePage homePage;
	private ProductListPage productListPage;
	@BeforeClass
	public void basic_setup(){
		String url = driver.getCurrentUrl();
		if(!url.contains("https://www.nilkamalfurniture.com/search")) {
			String homePageurl = ConfigReader.getBaseURL("");
			driver.get(homePageurl);
			homePage = new HomePage(driver);
			homePage.searchForProduct("bookshelves");
		}
		
		productListPage = new ProductListPage(driver);
	}
	
	@Test
	public void verifyFiltersAndSorting() throws InterruptedException {
	    //Thread.sleep(3000);
	    productListPage.filterByPrice("0", "15000");
	    
//	    Thread.sleep(3000);
	    productListPage.selectCategory("Storage Cabinets");
//	    Thread.sleep(3000);
	    
	   
	    productListPage.selectMaterial("Engineered Wood");
	    //Thread.sleep(3000);
	    
	    
	    productListPage.sortByHighToLow();
	    
	    
	    productListPage.printFirstThreeProducts();
	    
	}

}