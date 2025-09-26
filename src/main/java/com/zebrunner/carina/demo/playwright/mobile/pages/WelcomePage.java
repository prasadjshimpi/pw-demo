package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;

public class WelcomePage extends WelcomePageBase {

    public WelcomePage(Page page) {
        super(page);
    }

    @Override
    public LoginPageBase clickNextBtn() {
        // For Playwright, this would be a simplified implementation
        // In a real scenario, you would click on the next button
        page.click("text=Next");
        return new LoginPage(page);
    }
}
