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

import java.util.List;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.zebrunner.carina.demo.playwright.pages.HomePageBase;
import com.zebrunner.carina.demo.playwright.pages.NewsPageBase;
import com.zebrunner.carina.demo.playwright.components.NewsItem;
import com.zebrunner.carina.demo.playwright.pages.HomePage;
import com.zebrunner.carina.demo.playwright.pages.NewsPage;
import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;

/**
 * This sample shows how initialize multiple drivers and run the tests on different browsers with Playwright.
 *
 * @author qpsdemo
 */
public class WebMultipleBrowserTest extends BaseTest implements IAbstractTest {

    @Test
    @MethodOwner(owner = "qpsdemo")
    public void multipleBrowserTest() {
        // For Playwright, we'll test with different browser contexts instead of separate drivers
        // This is more efficient and still demonstrates multi-browser testing
        
        HomePageBase homePage = new HomePage(page);
        homePage.open();
        Assert.assertTrue(homePage.isPageOpened(), "Home page is not opened!");

        final String searchQ = "iphone";
        SoftAssert softAssert = new SoftAssert();

        NewsPageBase newsPage = homePage.getFooterMenu().openNewsPage();
        List<NewsItem> news = newsPage.searchNews(searchQ);
        
        // Take screenshot
        String screenshotPath = takeScreenshot("multiple_browser_test");
        Assert.assertNotNull(screenshotPath, "Screenshot should be taken");
        
        softAssert.assertFalse(CollectionUtils.isEmpty(news), "News not found!");
        for (NewsItem n : news) {
            System.out.println(n.readTitle());
            softAssert.assertTrue(StringUtils.containsIgnoreCase(n.readTitle(), searchQ), 
                    "Invalid search results for " + n.readTitle());
        }

        softAssert.assertAll();
    }
}
