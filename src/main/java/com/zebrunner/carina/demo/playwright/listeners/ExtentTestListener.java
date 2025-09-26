package com.zebrunner.carina.demo.playwright.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.zebrunner.carina.demo.playwright.utils.ExtentManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.lang.invoke.MethodHandles;

/**
 * TestNG listener for ExtentReports integration
 */
public class ExtentTestListener implements ITestListener {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("Test suite started: {}", context.getName());
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = getTestDescription(result);
        
        ExtentTest test = ExtentManager.createTest(testName, description);
        ExtentManager.setTest(test);
        
        // Add test class information
        String className = result.getTestClass().getName();
        test.assignCategory(className);
        
        LOGGER.info("Test started: {} - {}", testName, description);
        ExtentManager.addStep("Test Start", "Test method: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.log(Status.PASS, MarkupHelper.createLabel("TEST PASSED", ExtentColor.GREEN));
            ExtentManager.addStep("Test Result", "Test passed successfully");
        }
        LOGGER.info("Test passed: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.log(Status.FAIL, MarkupHelper.createLabel("TEST FAILED", ExtentColor.RED));
            
            // Add failure details
            Throwable throwable = result.getThrowable();
            if (throwable != null) {
                test.fail("Failure Details: " + throwable.getMessage());
                test.fail(throwable);
            }
            
            ExtentManager.addStep("Test Result", "Test failed: " + throwable.getMessage());
        }
        LOGGER.error("Test failed: {} - {}", result.getMethod().getMethodName(), result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.log(Status.SKIP, MarkupHelper.createLabel("TEST SKIPPED", ExtentColor.YELLOW));
            ExtentManager.addStep("Test Result", "Test was skipped");
        }
        LOGGER.warn("Test skipped: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LOGGER.info("Test suite finished: {}", context.getName());
        ExtentManager.flushReport();
    }

    /**
     * Get test description from annotations or method name
     */
    private String getTestDescription(ITestResult result) {
        // Try to get description from @Description annotation
        try {
            io.qameta.allure.Description description = result.getMethod().getConstructorOrMethod()
                    .getMethod().getAnnotation(io.qameta.allure.Description.class);
            if (description != null && !description.value().isEmpty()) {
                return description.value();
            }
        } catch (Exception e) {
            // Ignore if annotation is not present
        }
        
        // Fallback to method name
        return "Test method: " + result.getMethod().getMethodName();
    }
}
