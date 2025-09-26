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

import com.microsoft.playwright.*;
import com.zebrunner.carina.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Thread-safe Playwright factory for browser management
 */
public class PlaywrightFactory {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    
    private static final ThreadLocal<Playwright> playwrightThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThreadLocal = new ThreadLocal<>();
    
    private static final String DEFAULT_BROWSER = "chrome";
    private static final String DEFAULT_BASE_URL = "https://www.gsmarena.com";
    
    /**
     * Initialize Playwright instance
     */
    public static Playwright getPlaywright() {
        Playwright playwright = playwrightThreadLocal.get();
        if (playwright == null) {
            playwright = Playwright.create();
            playwrightThreadLocal.set(playwright);
            LOGGER.info("Playwright instance created for thread: " + Thread.currentThread().getName());
        }
        return playwright;
    }
    
    /**
     * Get browser instance
     */
    public static Browser getBrowser() {
        Browser browser = browserThreadLocal.get();
        if (browser == null) {
            Playwright playwright = getPlaywright();
            String browserName = R.CONFIG.get("capabilities.browserName");
            if (browserName == null || browserName.isEmpty()) {
                browserName = DEFAULT_BROWSER;
            }
            boolean headless = Boolean.parseBoolean(R.CONFIG.get("headless"));
            
            BrowserType browserType = getBrowserType(playwright, browserName);
            BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                    .setHeadless(headless)
                    .setArgs(getBrowserArgs(browserName));
            
            browser = browserType.launch(launchOptions);
            browserThreadLocal.set(browser);
            LOGGER.info("Browser {} launched for thread: {}", browserName, Thread.currentThread().getName());
        }
        return browser;
    }
    
    /**
     * Get browser context
     */
    public static BrowserContext getBrowserContext() {
        BrowserContext context = contextThreadLocal.get();
        if (context == null) {
            Browser browser = getBrowser();
            Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                    .setViewportSize(1920, 1080)
                    .setUserAgent("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36")
                    .setLocale("en-US")
                    .setTimezoneId("America/New_York");
            
            // Add extra HTTP headers if configured
            Map<String, String> extraHeaders = getExtraHeaders();
            if (!extraHeaders.isEmpty()) {
                contextOptions.setExtraHTTPHeaders(extraHeaders);
            }
            
            context = browser.newContext(contextOptions);
            contextThreadLocal.set(context);
            LOGGER.info("Browser context created for thread: " + Thread.currentThread().getName());
        }
        return context;
    }
    
    /**
     * Get page instance
     */
    public static Page getPage() {
        Page page = pageThreadLocal.get();
        if (page == null) {
            BrowserContext context = getBrowserContext();
            page = context.newPage();
            pageThreadLocal.set(page);
            LOGGER.info("New page created for thread: " + Thread.currentThread().getName());
        }
        return page;
    }
    
    /**
     * Get browser type based on browser name
     */
    private static BrowserType getBrowserType(Playwright playwright, String browserName) {
        switch (browserName.toLowerCase()) {
            case "chrome":
            case "chromium":
                return playwright.chromium();
            case "firefox":
                return playwright.firefox();
            case "safari":
            case "webkit":
                return playwright.webkit();
            case "edge":
                return playwright.chromium();
            default:
                LOGGER.warn("Unknown browser: {}, defaulting to Chrome", browserName);
                return playwright.chromium();
        }
    }
    
    /**
     * Get browser-specific arguments
     */
    private static List<String> getBrowserArgs(String browserName) {
        String chromeArgs = R.CONFIG.get("chrome_args");
        if (browserName.toLowerCase().equals("chrome") && chromeArgs != null && !chromeArgs.isEmpty()) {
            return Arrays.asList(chromeArgs.split(","));
        }
        return Arrays.asList();
    }
    
    /**
     * Get extra HTTP headers from configuration
     */
    private static Map<String, String> getExtraHeaders() {
        Map<String, String> headers = new HashMap<>();
        // Add any custom headers from configuration if needed
        return headers;
    }
    
    /**
     * Take screenshot
     */
    public static String takeScreenshot(String name) {
        try {
            Page page = getPage();
            String screenshotPath = String.format("target/screenshots/%s_%s_%d.png", 
                    name, Thread.currentThread().getName(), System.currentTimeMillis());
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
            LOGGER.info("Screenshot saved: {}", screenshotPath);
            return screenshotPath;
        } catch (Exception e) {
            LOGGER.error("Failed to take screenshot: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * Navigate to URL
     */
    public static void navigateTo(String url) {
        Page page = getPage();
        page.navigate(url);
        LOGGER.info("Navigated to: {}", url);
    }
    
    /**
     * Get current page title
     */
    public static String getPageTitle() {
        return getPage().title();
    }
    
    /**
     * Get current page URL
     */
    public static String getCurrentUrl() {
        return getPage().url();
    }
    
    /**
     * Close current page
     */
    public static void closePage() {
        Page page = pageThreadLocal.get();
        if (page != null) {
            page.close();
            pageThreadLocal.remove();
            LOGGER.info("Page closed for thread: " + Thread.currentThread().getName());
        }
    }
    
    /**
     * Close browser context
     */
    public static void closeContext() {
        BrowserContext context = contextThreadLocal.get();
        if (context != null) {
            context.close();
            contextThreadLocal.remove();
            LOGGER.info("Browser context closed for thread: " + Thread.currentThread().getName());
        }
    }
    
    /**
     * Close browser
     */
    public static void closeBrowser() {
        Browser browser = browserThreadLocal.get();
        if (browser != null) {
            browser.close();
            browserThreadLocal.remove();
            LOGGER.info("Browser closed for thread: " + Thread.currentThread().getName());
        }
    }
    
    /**
     * Close Playwright instance
     */
    public static void closePlaywright() {
        Playwright playwright = playwrightThreadLocal.get();
        if (playwright != null) {
            playwright.close();
            playwrightThreadLocal.remove();
            LOGGER.info("Playwright instance closed for thread: " + Thread.currentThread().getName());
        }
    }
    
    /**
     * Cleanup all resources for current thread
     */
    public static void cleanup() {
        closePage();
        closeContext();
        closeBrowser();
        closePlaywright();
        LOGGER.info("All Playwright resources cleaned up for thread: " + Thread.currentThread().getName());
    }
    
    /**
     * Check if page is opened
     */
    public static boolean isPageOpened() {
        try {
            Page page = getPage();
            return page != null && !page.isClosed();
        } catch (Exception e) {
            return false;
        }
    }
}
