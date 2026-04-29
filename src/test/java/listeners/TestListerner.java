package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import utils.ScreenshotUtils;


public class TestListerner implements ITestListener{
//	private static ExcelWriteUtility ex;
//	private void write(String r  ,String s) throws IOException {
//		if(ex == null) {
//			ex = new ExcelWriteUtility("Sheet1" , false);
//		}
//		write(r,s);
//	}
	
	@Override
    public void onTestFailure(ITestResult result) {


		Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).getDriver();


            if (driver != null) {
                ScreenshotUtils.takeScreenshot(driver, result.getName());
                System.out.println("Screenshot captured for failed test: " + result.getName());
            } else {
                System.out.println("Driver is null. Screenshot not captured.");
            }
        
    }
	
	@Override
	public void onTestSuccess(ITestResult result){
		
		System.out.println("test pass:- " + result.getName());
	}
	

}
