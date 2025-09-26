package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

public abstract class LoginPageBase extends BasePage {

    public LoginPageBase(Page page) {
        super(page);
    }

    public abstract boolean isLoginBtnActive();
    public abstract void typeName(String name);
    public abstract void typePassword(String password);
    public abstract void selectMaleSex();
    public abstract void checkPrivacyPolicyCheckbox();
    public abstract CarinaDescriptionPageBase clickLoginBtn();
    public abstract void login();
}
