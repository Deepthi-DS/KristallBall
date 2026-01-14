package assignment.tests;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListnersTestNG implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        TestCases.takeScreenshot(TestCases.driver, "onTestStart", result.getName());

    }
    @Override
    public void onTestSuccess(ITestResult result) {
        TestCases.takeScreenshot(TestCases.driver, "onTestSuccess", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        TestCases.takeScreenshot(TestCases.driver, "onTestFailure", result.getName());
    }
    
}
