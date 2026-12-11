package com.qa.saucedemo.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.qa.saucedemo.driver.DriverFactory;
import com.qa.saucedemo.reports.ExtentManager;
import com.qa.saucedemo.utils.ScreenshotUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Arrays;

/**
 * Writes every test into the Extent report and attaches a screenshot when a
 * test fails. Registered in testng.xml.
 */
public class TestListener implements ITestListener {

    private static final Logger LOG = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        if (result.getParameters().length > 0) {
            name += " " + Arrays.toString(result.getParameters());
        }
        ExtentTest test = ExtentManager.getInstance()
                .createTest(name, result.getMethod().getDescription())
                .assignCategory(result.getTestClass().getRealClass().getSimpleName());
        ExtentManager.setTest(test);
        LOG.info("START  {}", name);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().log(Status.PASS, "Test passed");
        LOG.info("PASS   {}", result.getMethod().getMethodName());
        ExtentManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        test.log(Status.FAIL, result.getThrowable());
        try {
            String shot = ScreenshotUtil.capture(DriverFactory.getDriver(), result.getMethod().getMethodName());
            test.fail("Screenshot at failure", MediaEntityBuilder.createScreenCaptureFromPath(shot).build());
        } catch (RuntimeException e) {
            test.warning("Screenshot could not be captured: " + e.getMessage());
        }
        LOG.error("FAIL   {} -> {}", result.getMethod().getMethodName(), result.getThrowable().getMessage());
        ExtentManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.log(Status.SKIP, result.getThrowable() != null ? result.getThrowable().getMessage() : "Skipped");
        }
        ExtentManager.removeTest();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
    }
}
