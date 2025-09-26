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

import com.zebrunner.agent.core.annotation.TestLabel;
import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;
import com.zebrunner.carina.demo.playwright.pages.*;
import com.zebrunner.carina.demo.playwright.components.compare.ModelSpecs;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * This sample shows how to use Playwright with Carina framework and Allure reporting.
 * 
 * @author qpsdemo
 */
@Epic("Playwright Framework")
@Feature("Web Testing")
public class WebSampleSingleDriver extends BaseTest {

    private HomePage homePage = null;
    private CompareModelsPageBase comparePage = null;
    private List<ModelSpecs> specs = new ArrayList<>();

    @Test()
    @MethodOwner(owner = "qpsdemo")
    @TestLabel(name = "feature", value = {"web", "regression"})
    @Story("Page Navigation")
    @Description("This test verifies that the home page can be opened and is properly loaded")
    @Severity(SeverityLevel.CRITICAL)
    @Issue("PW-002")
    @TmsLink("TMS-002")
    public void testOpenPage() {
        Allure.step("Open GSM Arena home page", () -> {
            homePage = new HomePage(page);
            homePage.open();
        });
        
        Allure.step("Verify home page is opened", () -> {
            Assert.assertTrue(homePage.isPageOpened(), "Home page is not opened");
            Allure.addAttachment("Page Status", "Home page successfully opened");
        });
    }
    
    @Test(dependsOnMethods="testOpenPage")
    @MethodOwner(owner = "qpsdemo")
    @TestLabel(name = "feature", value = {"web", "regression"})
    @Story("Model Comparison")
    @Description("This test verifies the model comparison functionality")
    @Severity(SeverityLevel.NORMAL)
    @Issue("PW-003")
    @TmsLink("TMS-003")
    public void testCompareModels() {
        Allure.step("Open compare page", () -> {
            comparePage = homePage.openComparePage();
        });
        
        Allure.step("Verify compare page is opened", () -> {
            Assert.assertTrue(comparePage.isPageOpened(), "Compare page is not opened");
            Allure.addAttachment("Compare Page Status", "Compare page successfully opened");
        });
        
        Allure.step("Get model specifications", () -> {
            specs = comparePage.getModelSpecs();
            Assert.assertNotNull(specs, "Model specs should not be null");
            Allure.addAttachment("Model Specs Count", String.valueOf(specs.size()));
        });
    }
}
