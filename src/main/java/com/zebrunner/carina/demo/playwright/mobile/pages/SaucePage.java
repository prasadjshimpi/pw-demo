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
package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

/**
 * Sauce page for mobile testing with Playwright
 */
public class SaucePage extends BasePage {

    private static final String ELEMENT_TEXT = "#i_am_an_id";
    private static final String COMMENT_INPUT = "#comments";
    private static final String SUBMIT_BUTTON = "#submit";

    public SaucePage(Page page) {
        super(page);
    }

    public SaucePage(Page page, String pageUrl) {
        super(page, pageUrl);
    }

    public void openURL(String url) {
        open(url);
    }

    public void verifyElementText() {
        String text = getText(ELEMENT_TEXT);
        System.out.println("Element text: " + text);
    }

    public void sendComment() {
        type(COMMENT_INPUT, "This is a test comment");
        click(SUBMIT_BUTTON);
    }

    @Override
    public boolean isPageOpened() {
        return isElementVisible(ELEMENT_TEXT);
    }
}
