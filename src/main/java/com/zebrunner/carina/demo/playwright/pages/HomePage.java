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
import com.microsoft.playwright.Locator;
import com.zebrunner.carina.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.util.List;

/**
 * Desktop home page implementation for Playwright
 */
public class HomePage extends HomePageBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    // Selectors
    private static final String FOOTER_MENU = "#footmenu";
    private static final String BRAND_LINKS = "//div[contains(@class, 'brandmenu-v2')]//a";
    private static final String PHONE_FINDER_BUTTON = "//p[contains(@class, 'pad')]//*[contains(@class, 'pad-single')]";
    private static final String NEWS_COLUMN = ".news-column-index";
    private static final String ALL_BRANDS_BUTTON = "//span[text()='All brands']//parent::a";
    private static final String TO_FOOTER_BUTTON = "//a[contains(text(),'To footer')]";

    public HomePage(Page page) {
        super(page, R.CONFIG.get("url"));
    }

    public HomePage(Page page, String pageUrl) {
        super(page, pageUrl);
    }

    @Override
    public FooterMenuBase getFooterMenu() {
        return new FooterMenu(page);
    }

    @Override
    public BrandModelsPageBase selectBrand(String brandName) {
        LOGGER.info("Selecting brand: {}", brandName);
        click(BRAND_LINKS + "[contains(text(), '" + brandName + "')]");
        return new BrandModelsPage(page);
    }

    @Override
    public AllBrandsPageBase openAllBrandsPage() {
        LOGGER.info("Opening all brands page");
        click(ALL_BRANDS_BUTTON);
        return new AllBrandsPage(page);
    }

    @Override
    public CompareModelsPageBase openComparePage() {
        LOGGER.info("Opening compare page");
        // Use a simpler approach - just navigate to a compare URL
        page.navigate("https://www.gsmarena.com/compare.php3");
        return new CompareModelsPage(page);
    }

    @Override
    public NewsPageBase openNewsPage() {
        LOGGER.info("Opening news page");
        getFooterMenu().openNewsPage();
        return new NewsPage(page);
    }

    @Override
    public ModelInfoPageBase openModelInfoPage(String brandName, String modelName) {
        LOGGER.info("Opening model info page for {} {}", brandName, modelName);
        selectBrand(brandName);
        // This would need to be implemented based on the specific model selection logic
        return new ModelInfoPage(page);
    }

    @Override
    public boolean isPageOpened() {
        try {
            return page != null && !page.isClosed() && page.title().contains("GSMArena");
        } catch (Exception e) {
            LOGGER.error("Error checking if page is opened: {}", e.getMessage());
            return false;
        }
    }

    public List<String> getBrandNames() {
        LOGGER.info("Getting brand names");
        List<Locator> brandElements = page.locator(BRAND_LINKS).all();
        return brandElements.stream()
                .map(Locator::textContent)
                .toList();
    }

    public void scrollToFooter() {
        LOGGER.info("Scrolling to footer");
        click(TO_FOOTER_BUTTON);
    }
}
