package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;

public class WebViewPage extends WebViewPageBase {

    public WebViewPage(Page page) {
        super(page);
    }

    @Override
    public ContactUsPageBase goToContactUsPage() {
        page.click("text=Contact Us");
        return new ContactUsPage(page);
    }
}
