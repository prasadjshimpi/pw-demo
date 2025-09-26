package com.zebrunner.carina.demo.playwright.regression.esg;

import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.demo.playwright.pages.HomePageBase;
import com.zebrunner.carina.demo.playwright.pages.HomePage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.lang.invoke.MethodHandles;

/**
 * DevTools test for Playwright.
 * Note: Playwright has built-in DevTools support through CDP (Chrome DevTools Protocol).
 */
public class DevToolsTest extends com.zebrunner.carina.demo.playwright.BaseTest implements IAbstractTest {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Test
    public void browserDevToolsTest() {
        HomePageBase homePage = new HomePage(page);
        homePage.open();
        Assert.assertTrue(homePage.isPageOpened(), "Home page is not opened");

        LOGGER.info("Trying to get Playwright CDP connection...");
        
        // Playwright has built-in CDP support
        // This is a simplified version for demonstration
        try {
            // In Playwright, you can access CDP through the browser context
            String userAgent = page.evaluate("navigator.userAgent").toString();
            LOGGER.info("Got browser user agent: {}", userAgent);
            
            // You can also evaluate JavaScript directly
            String jsVersion = page.evaluate("navigator.appVersion").toString();
            LOGGER.info("Got browser version: {}", jsVersion);
            
        } catch (Exception e) {
            LOGGER.error("Error accessing browser DevTools: {}", e.getMessage());
            Assert.fail("Failed to access browser DevTools: " + e.getMessage());
        }
    }

    @Test
    public void pageDevToolsTest() {
        HomePageBase homePage = new HomePage(page);
        homePage.open();
        Assert.assertTrue(homePage.isPageOpened(), "Home page is not opened");

        LOGGER.info("Trying to get Playwright CDP connection...");
        
        try {
            // Take a screenshot using Playwright's built-in functionality
            byte[] screenshot = page.screenshot();
            LOGGER.info("Screenshot taken, size: {} bytes", screenshot.length);
            
            // You can also evaluate JavaScript for debugging
            String pageTitle = page.evaluate("document.title").toString();
            LOGGER.info("Page title: {}", pageTitle);
            
        } catch (Exception e) {
            LOGGER.error("Error accessing page DevTools: {}", e.getMessage());
            Assert.fail("Failed to access page DevTools: " + e.getMessage());
        }
    }
}
