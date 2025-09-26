package com.zebrunner.carina.demo.playwright.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.zebrunner.carina.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * ExtentReports manager for handling report creation and test management
 */
public class ExtentManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static ExtentReports extent;
    private static final Map<String, ExtentTest> testMap = new HashMap<>();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    /**
     * Initialize ExtentReports with configuration
     */
    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String reportPath = R.CONFIG.get("extent.report.path");
            if (reportPath == null || reportPath.isEmpty()) {
                reportPath = "target/extent-reports/";
            }
            String reportName = "ExtentReport_" + timestamp + ".html";
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath + reportName);
            
            // Configure the reporter
            sparkReporter.config().setDocumentTitle("Carina Demo - Playwright Test Report");
            sparkReporter.config().setReportName("Playwright Automation Test Report");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            sparkReporter.config().setCss(".nav-wrapper { background-color: #1f4e79; }");
            sparkReporter.config().setCss(".brand-logo { color: #ffffff; }");
            
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            
            // Set system information
            extent.setSystemInfo("Project", "Carina Demo - Playwright");
            extent.setSystemInfo("Framework", "Playwright + TestNG");
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("Browser", R.CONFIG.get("browserName"));
            extent.setSystemInfo("Environment", R.CONFIG.get("env"));
            
            LOGGER.info("ExtentReports initialized successfully");
        }
        return extent;
    }

    /**
     * Create a new test in the report
     */
    public static synchronized ExtentTest createTest(String testName, String description) {
        ExtentTest test = getInstance().createTest(testName, description);
        testMap.put(testName, test);
        ExtentManager.test.set(test);
        LOGGER.info("Created test: {} - {}", testName, description);
        return test;
    }

    /**
     * Get the current test instance
     */
    public static ExtentTest getTest() {
        return test.get();
    }

    /**
     * Set the current test instance
     */
    public static void setTest(ExtentTest testInstance) {
        test.set(testInstance);
    }

    /**
     * Get test by name
     */
    public static ExtentTest getTest(String testName) {
        return testMap.get(testName);
    }

    /**
     * Flush the report
     */
    public static synchronized void flushReport() {
        if (extent != null) {
            extent.flush();
            LOGGER.info("ExtentReports flushed successfully");
        }
    }

    /**
     * Close the report
     */
    public static synchronized void closeReport() {
        if (extent != null) {
            testMap.clear();
            test.remove();
            LOGGER.info("ExtentReports closed successfully");
        }
    }

    /**
     * Add screenshot to the current test
     */
    public static void addScreenshot(String screenshotPath, String title) {
        ExtentTest currentTest = getTest();
        if (currentTest != null) {
            currentTest.addScreenCaptureFromPath(screenshotPath, title);
            LOGGER.info("Added screenshot to report: {}", title);
        }
    }

    /**
     * Add log message to the current test
     */
    public static void addLog(String message) {
        ExtentTest currentTest = getTest();
        if (currentTest != null) {
            currentTest.info(message);
            LOGGER.info("Added log to report: {}", message);
        }
    }

    /**
     * Add step to the current test
     */
    public static void addStep(String stepName, String description) {
        ExtentTest currentTest = getTest();
        if (currentTest != null) {
            currentTest.info("<b>" + stepName + ":</b> " + description);
            LOGGER.info("Added step to report: {} - {}", stepName, description);
        }
    }
}
