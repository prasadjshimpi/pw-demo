package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;

public class CarinaDescriptionPage extends CarinaDescriptionPageBase {

    public CarinaDescriptionPage(Page page) {
        super(page);
    }

    @Override
    public UIElementsPageBase navigateToUIElementsPage() {
        page.click("text=UI Elements");
        return new UIElementsPage(page);
    }
}
