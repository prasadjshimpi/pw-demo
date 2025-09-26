package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;

public class UIElementsPage extends UIElementsPageBase {

    public UIElementsPage(Page page) {
        super(page);
    }

    @Override
    public void typeText(String text) {
        page.fill("input[type='text']", text);
    }

    @Override
    public String getText() {
        return page.inputValue("input[type='text']");
    }

    @Override
    public void typeDate(String date) {
        page.fill("input[type='date']", date);
    }

    @Override
    public String getDate() {
        return page.inputValue("input[type='date']");
    }

    @Override
    public void typeEmail(String email) {
        page.fill("input[type='email']", email);
    }

    @Override
    public String getEmail() {
        return page.inputValue("input[type='email']");
    }

    @Override
    public void swipeToFemaleRadioButton() {
        // For Playwright, this would be a simplified implementation
        // In a real scenario, you would perform a swipe gesture
        page.click("input[value='female']");
    }

    @Override
    public void checkCopy() {
        page.check("input[name='copy']");
    }

    @Override
    public boolean isCopyChecked() {
        return page.isChecked("input[name='copy']");
    }

    @Override
    public void clickOnFemaleRadioButton() {
        page.check("input[value='female']");
    }

    @Override
    public boolean isFemaleRadioButtonSelected() {
        return page.isChecked("input[value='female']");
    }

    @Override
    public void clickOnOtherRadioButton() {
        page.check("input[value='other']");
    }

    @Override
    public boolean isOthersRadioButtonSelected() {
        return page.isChecked("input[value='other']");
    }
}
