package tests;


import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.HomePage;
import pages.ProductListPage;

@Test(groups="filter")
public class ProductListPageTest extends BaseTest {

    private HomePage homePage;
    private ProductListPage productListPage;

    @BeforeClass
    public void setup() {
    	
    	Assert.assertNotNull(driver, "Driver is NULL in ProductListPageTest!");

        String currentUrl = driver.getCurrentUrl();

        if (!currentUrl.contains("https://www.nilkamalfurniture.com/search")) {
            String baseUrl = ConfigReader.getBaseURL();
            driver.get(baseUrl);

            homePage = new HomePage(driver);
            homePage.searchForProduct("bookshelves");
        }
//        else if(!currentUrl.equals("https://www.nilkamalfurniture.com/")) {
//        	driver.
//        }
        productListPage = new ProductListPage(driver);
    }

    // ---------------- TEST CASE 1 ----------------
    // Price Filter Smoke Test
    
    @Test(priority=0)
    public void verifyProductList(){
    	productListPage = new ProductListPage(driver);
        String s=productListPage.checkProductList();
        Assert.assertNotEquals(s,"0","Products list should be available");
    }
    
    @Test(priority = 1)
    public void verifyPriceFilterWorks() {

        productListPage.filterByPrice("0", "20000");
        
//        Assert.assertTrue(false);
        Assert.assertTrue(
        		productListPage.getFilterList().contains(ConfigReader.getPrice()),
                "Price filter caused page navigation issue"
        );

    }

    // ---------------- TEST CASE 2 ----------------
    // Category Filter Smoke Test
    @Test(priority = 2 )
    public void verifyCategoryFilterWorks() {

        productListPage.selectCategory("Storage Cabinets");
        
//        Assert.assertEquals(, null);

		String filter_list = productListPage.getFilterList();
//		System.out.println(filter_list);
		boolean f = filter_list.contains(ConfigReader.getCategory());
//		System.out.println(f);
        Assert.assertTrue(f,"Category filter did not show products");
    }

    // ---------------- TEST CASE 3 ----------------
    // Material Filter Smoke Test
    @Test(priority = 3)
    public void verifyMaterialFilterWorks() {

        productListPage.selectMaterial("Engineered Wood");
//        productListPage.printFirstThreeProducts();
        
        Assert.assertTrue(
        		productListPage.getFilterList().contains(ConfigReader.getMaterial()),
                "Material filter did not render prices"
        );
    }

    // ---------------- TEST CASE 4 ----------------
//     Sorting Smoke Test
    @Test(priority = 4)
    public void verifySortBy() {

        productListPage.sortByHighToLow();
        productListPage.printFirstThreeProducts();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("sort_by"),
                "Sort action caused unexpected page state"
        );
    }

    // ---------------- TEST CASE 5 ----------------
    // End-to-End Filter + Sort Flow (Optional)
//    @Test(priority = 5)
//    public void verifyCompleteFilterAndSortFlow() {
//
//        productListPage.filterByPrice("0", "25000");
//        productListPage.selectCategory("Storage Cabinets");
//        productListPage.selectMaterial("Engineered Wood");
//        productListPage.sortByLowToHigh();
//
//        productListPage.printFirstThreeProducts();
//
//        Assert.assertTrue(
//                driver.getCurrentUrl().contains("bookshelves"),
//                "Complete flow failed due to navigation issue"
//        );
//    }
    

    


		@Test(priority = 5,groups="clickon")
		public void navigatesToProductPage() {
		
		    
//		    if(!url.contains("checkouts")) {
			String url = null;
	        	for (int i = 0; i < 1; i++) {
	        	    try {
	        	    	if(i == 0) {
	        	    		productListPage.clickOnFirstProductAndWait();
	        	    	}
	        	    	else {
	        	    		driver.get(url);
	        	    	}
	        	    	url=driver.getCurrentUrl();
	        	        break;
	        	    } catch (Exception e) {
	        	        driver.navigate().refresh();
	        	    }
	        	}
//		    }
//		    Assert.assertTrue(
//		            driver.getCurrentUrl().contains("/products/"),
//		            "User was not navigated to product detail page"
//		    );
		
		   
		}



}