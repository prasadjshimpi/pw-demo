package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;

public class ContactUsPage extends ContactUsPageBase {

    public ContactUsPage(Page page) {
        super(page);
    }

    @Override
    public void typeName(String name) {
        page.fill("input[name='name']", name);
    }

    @Override
    public void typeEmail(String email) {
        page.fill("input[name='email']", email);
    }

    @Override
    public void typeQuestion(String question) {
        page.fill("textarea[name='question']", question);
    }

    @Override
    public void submit() {
        page.click("button[type='submit']");
    }

    @Override
    public boolean isSuccessMessagePresent() {
        return page.isVisible("text=Success");
    }
}
