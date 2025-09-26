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
import com.zebrunner.carina.demo.playwright.BasePage;

/**
 * Wikipedia locale page for Playwright
 */
public class WikipediaLocalePage extends BasePage {

    private static final String MORE_BUTTON = "#ca-more";
    private static final String CONTRIB_ELEM = "#pt-contributions";
    private static final String DISCUSSION_BTN = "#ca-talk";
    private static final String CREATE_ACCOUNT_ELEM = "#pt-createaccount";
    private static final String WELCOME_TEXT = "#mp-welcome";
    private static final String HEADERS = ".mw-headline";

    public WikipediaLocalePage(Page page) {
        super(page);
    }

    public WikipediaLocalePage(Page page, String pageUrl) {
        super(page, pageUrl);
    }

    public void clickMoreButton() {
        click(MORE_BUTTON);
    }

    public void hoverContribElem() {
        page.hover(CONTRIB_ELEM);
    }

    public void clickDiscussionBtn() {
        click(DISCUSSION_BTN);
    }

    public void hoverCreateAccountElem() {
        page.hover(CREATE_ACCOUNT_ELEM);
    }

    public void hoverWelcomeText() {
        page.hover(WELCOME_TEXT);
    }

    public void hoverHeaders() {
        page.hover(HEADERS);
    }

    public boolean isWelcomeTextPresent() {
        return isElementVisible(WELCOME_TEXT);
    }

    public String getDiscussionText() {
        return getText(DISCUSSION_BTN);
    }

    @Override
    public boolean isPageOpened() {
        return isElementVisible(WELCOME_TEXT);
    }
}
