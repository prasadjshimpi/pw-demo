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
package com.zebrunner.carina.demo.playwright.pages;

import com.microsoft.playwright.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;

/**
 * Footer menu implementation for Playwright
 */
public class FooterMenu extends FooterMenuBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    // Updated selectors based on debug output
    private static final String NEWS_LINK = "//a[text()='News' and @href='news.php3']";
    private static final String COMPARE_LINK = "//a[contains(text(), 'Compare')]";

    public FooterMenu(Page page) {
        super(page);
    }

    @Override
    public NewsPageBase openNewsPage() {
        LOGGER.info("Opening news page from footer menu");
        
        // Scroll to the bottom of the page to ensure footer is visible
        page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
        
        // Wait a bit for scroll to complete
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Try to find and click the News link
        if (isElementVisible(NEWS_LINK, 5)) {
            click(NEWS_LINK);
        } else {
            // Fallback: navigate directly to news page
            LOGGER.warn("News link not visible, navigating directly to news page");
            page.navigate("https://www.gsmarena.com/news.php3");
        }
        
        return new NewsPage(page);
    }

    @Override
    public CompareModelsPageBase openComparePage() {
        LOGGER.info("Opening compare page from footer menu");
        
        // Scroll to the bottom of the page to ensure footer is visible
        page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
        
        // Wait a bit for scroll to complete
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Try to find and click the Compare link
        if (isElementVisible(COMPARE_LINK, 5)) {
            click(COMPARE_LINK);
        } else {
            // Fallback: navigate directly to compare page
            LOGGER.warn("Compare link not visible, navigating directly to compare page");
            page.navigate("https://www.gsmarena.com/compare.php3");
        }
        
        return new CompareModelsPage(page);
    }
}
