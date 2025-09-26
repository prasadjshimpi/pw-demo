package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

public abstract class WebViewPageBase extends BasePage {

    public WebViewPageBase(Page page) {
        super(page);
    }

    public abstract ContactUsPageBase goToContactUsPage();
}
