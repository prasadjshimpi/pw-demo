/*******************************************************************************
 * Copyright 2020-2023 Zebrunner Inc (https://www.zebrunner.com).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *******************************************************************************/
package com.zebrunner.carina.demo.playwright;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.demo.playwright.mobile.pages.CarinaDescriptionPage;
import com.zebrunner.carina.demo.playwright.mobile.pages.ContactUsPage;
import com.zebrunner.carina.demo.playwright.mobile.pages.LoginPage;
import com.zebrunner.carina.demo.playwright.mobile.pages.UIElementsPage;
import com.zebrunner.carina.demo.playwright.mobile.pages.WebViewPage;
import com.zebrunner.carina.demo.playwright.mobile.pages.WelcomePage;
import com.zebrunner.agent.core.annotation.TestLabel;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;

/**
 * Mobile sample test for Playwright
 *
 * @author qpsdemo
 */
public class MobileSampleTest extends BaseTest implements IAbstractTest {

    @Test()
    @MethodOwner(owner = "qpsdemo")
    @TestLabel(name = "feature", value = {"mobile", "regression"})
    public void testLoginUser() {
        String username = "Test user";
        String password = RandomStringUtils.randomAlphabetic(10);
        
        WelcomePage welcomePage = new WelcomePage(page);
        Assert.assertTrue(welcomePage.isPageOpened(), "Welcome page isn't opened");
        
        LoginPage loginPage = (LoginPage) welcomePage.clickNextBtn();
        Assert.assertFalse(loginPage.isLoginBtnActive(), "Login button is active when it should be disabled");
        
        loginPage.typeName(username);
        loginPage.typePassword(password);
        loginPage.selectMaleSex();
        loginPage.checkPrivacyPolicyCheckbox();
        
        CarinaDescriptionPage carinaDescriptionPage = (CarinaDescriptionPage) loginPage.clickLoginBtn();
        Assert.assertTrue(carinaDescriptionPage.isPageOpened(), "Carina description page isn't opened");
    }

    @Test()
    @MethodOwner(owner = "qpsdemo")
    @TestLabel(name = "feature", value = {"mobile", "regression"})
    public void testWebView() {
        WelcomePage welcomePage = new WelcomePage(page);
        LoginPage loginPage = (LoginPage) welcomePage.clickNextBtn();
        loginPage.login();
        
        WebViewPage webViewPageBase = new WebViewPage(page);
        
        // For Playwright, we can simulate mobile context switching
        // This is a simplified version for demonstration
        ContactUsPage contactUsPage = (ContactUsPage) webViewPageBase.goToContactUsPage();
        
        contactUsPage.typeName("John Doe");
        contactUsPage.typeEmail("some@email.com");
        contactUsPage.typeQuestion("This is a message");
        contactUsPage.submit();
        
        Assert.assertTrue(contactUsPage.isSuccessMessagePresent());
    }

    @Test()
    @MethodOwner(owner = "qpsdemo")
    @TestLabel(name = "feature", value = {"mobile", "acceptance"})
    public void testUIElements() {
        WelcomePage welcomePage = new WelcomePage(page);
        LoginPage loginPage = (LoginPage) welcomePage.clickNextBtn();
        CarinaDescriptionPage carinaDescriptionPage = (CarinaDescriptionPage) loginPage.clickLoginBtn();
        
        UIElementsPage uiElements = (UIElementsPage) carinaDescriptionPage.navigateToUIElementsPage();
        
        final String text = "some text";
        final String date = "22/10/2018";
        final String email = "some@email.com";
        
        uiElements.typeText(text);
        Assert.assertEquals(uiElements.getText(), text, "Text was not typed");
        
        uiElements.typeDate(date);
        Assert.assertEquals(uiElements.getDate(), date, "Date was not typed");
        
        uiElements.typeEmail(email);
        Assert.assertEquals(uiElements.getEmail(), email, "Email was not typed");
        
        uiElements.swipeToFemaleRadioButton();
        uiElements.checkCopy();
        Assert.assertTrue(uiElements.isCopyChecked(), "Copy checkbox was not checked");
        
        uiElements.clickOnFemaleRadioButton();
        Assert.assertTrue(uiElements.isFemaleRadioButtonSelected(), "Female radio button was not selected!");
        
        uiElements.clickOnOtherRadioButton();
        Assert.assertTrue(uiElements.isOthersRadioButtonSelected(), "Others radio button was not selected!");
    }
}
