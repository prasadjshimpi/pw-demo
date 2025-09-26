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
 * Base home page class for Playwright
 */
public abstract class HomePageBase extends BasePage {

    private static final String ACCEPT_COOKIES_BUTTON = "//button[text()='Agree and proceed']";
    private static final String FOOTER_MENU = "#footmenu";

    public HomePageBase(Page page) {
        super(page);
    }

    public HomePageBase(Page page, String pageUrl) {
        super(page, pageUrl);
    }

    @Override
    public void open() {
        super.open();
        // Click accept cookies if present
        if (isElementVisible(ACCEPT_COOKIES_BUTTON, 3)) {
            click(ACCEPT_COOKIES_BUTTON);
        }
    }

    public abstract BrandModelsPageBase selectBrand(String brandName);

    public abstract FooterMenuBase getFooterMenu();

    public abstract CompareModelsPageBase openComparePage();

    public abstract AllBrandsPageBase openAllBrandsPage();

    public abstract NewsPageBase openNewsPage();

    public abstract ModelInfoPageBase openModelInfoPage(String brandName, String modelName);

    @Override
    public boolean isPageOpened() {
        try {
            return page != null && !page.isClosed() && page.title().contains("GSMArena");
        } catch (Exception e) {
            return false;
        }
    }
}
