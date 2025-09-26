/*******************************************************************************
 * Copyright 2020-2023 Zebrunner Inc (https://www.zebrunner.com).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *******************************************************************************/
package com.zebrunner.carina.demo.playwright;

import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.utils.ExtentManager;
import com.zebrunner.carina.utils.R;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Base test class for Playwright tests with ExtentReports integration
 */
public abstract class BaseTest {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    
    protected Page page;
    protected ExtentTest extentTest;
    
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        LOGGER.info("Setting up test: {}", getClass().getSimpleName());
        page = PlaywrightFactory.getPage();
        
        // Get ExtentTest instance
        extentTest = ExtentManager.getTest();
        
        // Navigate to base URL if configured
        String baseUrl = R.CONFIG.get("url");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://www.gsmarena.com";
        }
        
        ExtentManager.addStep("Setup", "Navigating to base URL: " + baseUrl);
        PlaywrightFactory.navigateTo(baseUrl);
    }
    
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        LOGGER.info("Tearing down test: {}", getClass().getSimpleName());
        
        // Take screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshotOnFailure(result.getMethod().getMethodName());
        }
        
        // Add final step to ExtentReports
        ExtentManager.addStep("Teardown", "Test completed with status: " + getStatusString(result.getStatus()));
        
        // Cleanup resources
        PlaywrightFactory.cleanup();
    }
    
    /**
     * Take screenshot on test failure
     */
    private void takeScreenshotOnFailure(String testName) {
        try {
            String screenshotPath = PlaywrightFactory.takeScreenshot(testName + "_failure");
            if (screenshotPath != null && Files.exists(Paths.get(screenshotPath))) {
                attachScreenshotToAllure(screenshotPath, testName + " - Failure Screenshot");
                ExtentManager.addScreenshot(screenshotPath, testName + " - Failure Screenshot");
            }
        } catch (Exception e) {
            LOGGER.error("Failed to take screenshot on failure: {}", e.getMessage());
            ExtentManager.addLog("Failed to take screenshot: " + e.getMessage());
        }
    }
    
    /**
     * Attach screenshot to Allure report
     */
    @Attachment(value = "{name}", type = "image/png")
    public byte[] attachScreenshotToAllure(String screenshotPath, String name) {
        try {
            return Files.readAllBytes(Paths.get(screenshotPath));
        } catch (Exception e) {
            LOGGER.error("Failed to attach screenshot to Allure: {}", e.getMessage());
            return new byte[0];
        }
    }
    
    /**
     * Get current page instance
     */
    protected Page getPage() {
        return page;
    }
    
    /**
     * Navigate to URL
     */
    protected void navigateTo(String url) {
        ExtentManager.addStep("Navigation", "Navigating to: " + url);
        PlaywrightFactory.navigateTo(url);
    }
    
    /**
     * Get current page title
     */
    protected String getPageTitle() {
        String title = PlaywrightFactory.getPageTitle();
        ExtentManager.addLog("Page title: " + title);
        return title;
    }
    
    /**
     * Get current page URL
     */
    protected String getCurrentUrl() {
        String url = PlaywrightFactory.getCurrentUrl();
        ExtentManager.addLog("Current URL: " + url);
        return url;
    }
    
    /**
     * Check if page is opened
     */
    protected boolean isPageOpened() {
        boolean opened = PlaywrightFactory.isPageOpened();
        ExtentManager.addLog("Page opened: " + opened);
        return opened;
    }
    
    /**
     * Take screenshot
     */
    protected String takeScreenshot(String name) {
        String screenshotPath = PlaywrightFactory.takeScreenshot(name);
        if (screenshotPath != null) {
            ExtentManager.addScreenshot(screenshotPath, name);
        }
        return screenshotPath;
    }
    
    /**
     * Add step to ExtentReports
     */
    protected void addStep(String stepName, String description) {
        ExtentManager.addStep(stepName, description);
    }
    
    /**
     * Add log to ExtentReports
     */
    protected void addLog(String message) {
        ExtentManager.addLog(message);
    }
    
    /**
     * Get status string for ExtentReports
     */
    private String getStatusString(int status) {
        switch (status) {
            case ITestResult.SUCCESS:
                return "PASSED";
            case ITestResult.FAILURE:
                return "FAILED";
            case ITestResult.SKIP:
                return "SKIPPED";
            default:
                return "UNKNOWN";
        }
    }
}
