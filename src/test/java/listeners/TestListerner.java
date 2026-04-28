package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;


public class TestListerner implements ITestListener{
//	private static ExcelWriteUtility ex;
//	private void write(String r  ,String s) throws IOException {
//		if(ex == null) {
//			ex = new ExcelWriteUtility("Sheet1" , false);
//		}
//		write(r,s);
//	}
	@Override
	public void onTestSuccess(ITestResult result){
		
		System.out.println("test pass:- " + result.getName());
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
        System.out.println("test failed:- " + result.getName());
    }
}
