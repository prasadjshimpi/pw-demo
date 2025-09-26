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

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.time.Duration;

/**
 * Base page class for Playwright page objects
 */
public abstract class BasePage {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    
    protected Page page;
    protected String pageUrl;
    
    public BasePage(Page page) {
        this.page = page;
    }
    
    public BasePage(Page page, String pageUrl) {
        this.page = page;
        this.pageUrl = pageUrl;
    }
    
    /**
     * Open the page
     */
    public void open() {
        if (pageUrl != null && !pageUrl.isEmpty()) {
            page.navigate(pageUrl);
            LOGGER.info("Navigated to: {}", pageUrl);
        }
    }
    
    /**
     * Open the page with specific URL
     */
    public void open(String url) {
        page.navigate(url);
        LOGGER.info("Navigated to: {}", url);
    }
    
    /**
     * Check if page is opened
     */
    public boolean isPageOpened() {
        try {
            return page != null && !page.isClosed();
        } catch (Exception e) {
            LOGGER.error("Error checking if page is opened: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Get page title
     */
    public String getPageTitle() {
        return page.title();
    }
    
    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return page.url();
    }
    
    /**
     * Wait for element to be visible
     */
    protected void waitForElementVisible(String selector, int timeoutSeconds) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(Duration.ofSeconds(timeoutSeconds).toMillis()));
        } catch (Exception e) {
            LOGGER.error("Element not visible within timeout: {}", selector);
            throw e;
        }
    }
    
    /**
     * Wait for element to be visible with default timeout
     */
    protected void waitForElementVisible(String selector) {
        waitForElementVisible(selector, 10);
    }
    
    /**
     * Wait for element to be attached to DOM
     */
    protected void waitForElementAttached(String selector, int timeoutSeconds) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.ATTACHED)
                    .setTimeout(Duration.ofSeconds(timeoutSeconds).toMillis()));
        } catch (Exception e) {
            LOGGER.error("Element not attached within timeout: {}", selector);
            throw e;
        }
    }
    
    /**
     * Wait for element to be attached with default timeout
     */
    protected void waitForElementAttached(String selector) {
        waitForElementAttached(selector, 10);
    }
    
    /**
     * Click element with retry mechanism
     */
    protected void click(String selector) {
        click(selector, 10, 3);
    }
    
    /**
     * Click element with timeout and retry
     */
    protected void click(String selector, int timeoutSeconds, int maxRetries) {
        int retries = 0;
        Exception lastException = null;
        
        while (retries < maxRetries) {
            try {
                waitForElementVisible(selector, timeoutSeconds);
                page.click(selector);
                LOGGER.info("Clicked element: {}", selector);
                return;
            } catch (Exception e) {
                lastException = e;
                retries++;
                LOGGER.warn("Click attempt {} failed for selector '{}': {}", retries, selector, e.getMessage());
                
                if (retries < maxRetries) {
                    try {
                        Thread.sleep(1000); // Wait 1 second before retry
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }
        
        throw new RuntimeException("Failed to click element after " + maxRetries + " attempts: " + selector, lastException);
    }
    
    /**
     * Click element with timeout
     */
    protected void click(String selector, int timeoutSeconds) {
        click(selector, timeoutSeconds, 1);
    }
    
    /**
     * Type text into element
     */
    protected void type(String selector, String text) {
        waitForElementVisible(selector);
        page.fill(selector, text);
        LOGGER.info("Typed text '{}' into element: {}", text, selector);
    }
    
    /**
     * Type text into element with timeout
     */
    protected void type(String selector, String text, int timeoutSeconds) {
        waitForElementVisible(selector, timeoutSeconds);
        page.fill(selector, text);
        LOGGER.info("Typed text '{}' into element: {}", text, selector);
    }
    
    /**
     * Get text from element
     */
    protected String getText(String selector) {
        waitForElementVisible(selector);
        String text = page.textContent(selector);
        LOGGER.info("Got text '{}' from element: {}", text, selector);
        return text;
    }
    
    /**
     * Get text from element with timeout
     */
    protected String getText(String selector, int timeoutSeconds) {
        waitForElementVisible(selector, timeoutSeconds);
        String text = page.textContent(selector);
        LOGGER.info("Got text '{}' from element: {}", text, selector);
        return text;
    }
    
    /**
     * Check if element is visible
     */
    protected boolean isElementVisible(String selector) {
        try {
            return page.isVisible(selector);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if element is visible with timeout
     */
    protected boolean isElementVisible(String selector, int timeoutSeconds) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(Duration.ofSeconds(timeoutSeconds).toMillis()));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get element count
     */
    protected int getElementCount(String selector) {
        return page.locator(selector).count();
    }
    
    /**
     * Get locator for element
     */
    protected Locator getLocator(String selector) {
        return page.locator(selector);
    }
    
    /**
     * Scroll to element
     */
    protected void scrollToElement(String selector) {
        page.locator(selector).scrollIntoViewIfNeeded();
        LOGGER.info("Scrolled to element: {}", selector);
    }
    
    /**
     * Scroll to bottom of page
     */
    protected void scrollToBottom() {
        page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
        LOGGER.info("Scrolled to bottom of page");
    }
    
    /**
     * Wait for page to load
     */
    protected void waitForPageLoad() {
        page.waitForLoadState();
        LOGGER.info("Page load completed");
    }
    
    /**
     * Take screenshot
     */
    protected String takeScreenshot(String name) {
        return PlaywrightFactory.takeScreenshot(name);
    }
}
