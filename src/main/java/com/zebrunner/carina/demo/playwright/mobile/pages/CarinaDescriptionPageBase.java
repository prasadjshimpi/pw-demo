package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

public abstract class CarinaDescriptionPageBase extends BasePage {

    public CarinaDescriptionPageBase(Page page) {
        super(page);
    }

    public abstract UIElementsPageBase navigateToUIElementsPage();
}
