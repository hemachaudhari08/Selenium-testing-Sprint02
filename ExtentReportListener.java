
package com.shopping.tests;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ExtentReportListener implements ITestListener {

    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = ExtentReportManager.getReportInstance()
                .createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, "Test Failed");
        test.log(Status.FAIL, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onFinish(
            org.testng.ITestContext context) {

        ExtentReportManager.getReportInstance().flush();
    }
}
