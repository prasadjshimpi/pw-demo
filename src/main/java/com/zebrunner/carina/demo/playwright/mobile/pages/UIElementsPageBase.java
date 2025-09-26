package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

public abstract class UIElementsPageBase extends BasePage {

    public UIElementsPageBase(Page page) {
        super(page);
    }

    public abstract void typeText(String text);
    public abstract String getText();
    public abstract void typeDate(String date);
    public abstract String getDate();
    public abstract void typeEmail(String email);
    public abstract String getEmail();
    public abstract void swipeToFemaleRadioButton();
    public abstract void checkCopy();
    public abstract boolean isCopyChecked();
    public abstract void clickOnFemaleRadioButton();
    public abstract boolean isFemaleRadioButtonSelected();
    public abstract void clickOnOtherRadioButton();
    public abstract boolean isOthersRadioButtonSelected();
}
