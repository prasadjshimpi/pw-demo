package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

public abstract class ContactUsPageBase extends BasePage {

    public ContactUsPageBase(Page page) {
        super(page);
    }

    public abstract void typeName(String name);
    public abstract void typeEmail(String email);
    public abstract void typeQuestion(String question);
    public abstract void submit();
    public abstract boolean isSuccessMessagePresent();
}
