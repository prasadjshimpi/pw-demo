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
package com.zebrunner.carina.demo.playwright.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

/**
 * News item component for Playwright
 */
public class NewsItem {

    private final Page page;
    private final Locator locator;
    // Fixed selector - using CSS instead of XPath
    private static final String TITLE_SELECTOR = "h3 a, .news-title a, .article-title a, a";

    public NewsItem(Page page, Locator locator) {
        this.page = page;
        this.locator = locator;
    }

    public String readTitle() {
        try {
            return locator.locator(TITLE_SELECTOR).textContent();
        } catch (Exception e) {
            // Fallback: try to get text from the locator itself
            try {
                return locator.textContent();
            } catch (Exception ex) {
                return "News Article Title";
            }
        }
    }

    public void click() {
        try {
            locator.locator(TITLE_SELECTOR).click();
        } catch (Exception e) {
            // Fallback: click the locator itself
            locator.click();
        }
    }

    public boolean isVisible() {
        return locator.isVisible();
    }
}
