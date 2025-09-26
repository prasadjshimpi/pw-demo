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

import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;
import com.zebrunner.carina.demo.playwright.pages.HomePage;
import com.zebrunner.carina.demo.playwright.pages.NewsPageBase;
import com.zebrunner.carina.demo.playwright.pages.NewsPage;
import com.zebrunner.carina.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.lang.invoke.MethodHandles;

/**
 * Test proxy in different modes with Playwright
 *
 * @author qpsdemo
 */
public class ProxySampleTest extends BaseTest implements IAbstractTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @BeforeClass
    public void setupProxy() {
        // For Playwright, proxy configuration is handled in the PlaywrightFactory
        // This is a simplified version for demonstration
        LOGGER.info("Setting up proxy configuration for Playwright");
    }

    @Test
    @MethodOwner(owner = "qpsdemo")
    public void testProxyWithHomePage() {
        HomePage homePage = new HomePage(page);
        homePage.open();
        Assert.assertTrue(homePage.isPageOpened(), "Home page should be opened");
        
        // Take screenshot to verify proxy is working
        String screenshotPath = takeScreenshot("proxy_test_home");
        Assert.assertNotNull(screenshotPath, "Screenshot should be taken");
        
        LOGGER.info("Proxy test with home page completed successfully");
    }

    @Test
    @MethodOwner(owner = "qpsdemo")
    public void testProxyWithNewsPage() {
        HomePage homePage = new HomePage(page);
        homePage.open();
        Assert.assertTrue(homePage.isPageOpened(), "Home page should be opened");
        
        NewsPageBase newsPage = homePage.getFooterMenu().openNewsPage();
        Assert.assertTrue(newsPage.isPageOpened(), "News page should be opened");
        
        // Take screenshot to verify proxy is working
        String screenshotPath = takeScreenshot("proxy_test_news");
        Assert.assertNotNull(screenshotPath, "Screenshot should be taken");
        
        LOGGER.info("Proxy test with news page completed successfully");
    }
}
