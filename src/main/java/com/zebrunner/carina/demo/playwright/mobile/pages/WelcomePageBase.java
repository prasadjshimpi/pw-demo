package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

public abstract class WelcomePageBase extends BasePage {

    public WelcomePageBase(Page page) {
        super(page);
    }

    public abstract LoginPageBase clickNextBtn();
}
