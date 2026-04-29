package listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.ExcelUtility;

public class TestListener implements ITestListener {

    private ExcelUtility ex;

    @Override
    public void onStart(ITestContext context) {
        try {
            ex = new ExcelUtility();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void write(String testName, String status) {
        try {
            ex.write(testName, status);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("test pass:- " + result.getName());
        write(result.getName(), "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("test failed:- " + result.getName());
        write(result.getName(), "FAIL");
    }

    @Override
    public void onFinish(ITestContext context) {
        try {
            ex.closeExcelFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}