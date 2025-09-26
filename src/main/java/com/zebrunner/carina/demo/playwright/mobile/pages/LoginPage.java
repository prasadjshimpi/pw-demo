package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;

public class LoginPage extends LoginPageBase {

    public LoginPage(Page page) {
        super(page);
    }

    @Override
    public boolean isLoginBtnActive() {
        // For Playwright, this would be a simplified implementation
        return page.isVisible("button[type='submit']");
    }

    @Override
    public void typeName(String name) {
        page.fill("input[name='name']", name);
    }

    @Override
    public void typePassword(String password) {
        page.fill("input[name='password']", password);
    }

    @Override
    public void selectMaleSex() {
        page.check("input[value='male']");
    }

    @Override
    public void checkPrivacyPolicyCheckbox() {
        page.check("input[name='privacy']");
    }

    @Override
    public CarinaDescriptionPageBase clickLoginBtn() {
        page.click("button[type='submit']");
        return new CarinaDescriptionPage(page);
    }

    @Override
    public void login() {
        // Simplified login for demo
        typeName("testuser");
        typePassword("testpass");
        selectMaleSex();
        checkPrivacyPolicyCheckbox();
        clickLoginBtn();
    }
}
