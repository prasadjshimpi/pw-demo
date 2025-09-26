package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

public class PreferencesPage extends BasePage {

    public PreferencesPage(Page page) {
        super(page);
    }

    public void clickGeneralBtn() {
        // For Playwright, this would be a simplified implementation
        // In a real scenario, you would click on the general settings button
        page.click("text=General");
    }
}
