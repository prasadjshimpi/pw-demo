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

import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.agent.core.annotation.TestLabel;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;
import com.zebrunner.carina.core.registrar.tag.Priority;
import com.zebrunner.carina.core.registrar.tag.TestPriority;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Simple test to verify Playwright setup with Allure reporting
 */
@Epic("Playwright Framework")
@Feature("Setup and Configuration")
public class PlaywrightSetupTest extends BaseTest implements IAbstractTest {

    @Test
    @MethodOwner(owner = "qpsdemo")
    @TestPriority(Priority.P1)
    @TestLabel(name = "feature", value = {"playwright", "setup"})
    @Story("Playwright Setup Verification")
    @Description("This test verifies that Playwright framework is properly configured and can perform basic operations")
    @Severity(SeverityLevel.CRITICAL)
    @Issue("PW-001")
    @TmsLink("TMS-001")
    public void testPlaywrightSetup() {
        // Test basic Playwright functionality
        Allure.step("Verify page is opened", () -> {
            Assert.assertTrue(isPageOpened(), "Page should be opened");
        });
        
        Allure.step("Get page title", () -> {
            String pageTitle = getPageTitle();
            Assert.assertNotNull(pageTitle, "Page title should not be null");
            Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty");
            Allure.addAttachment("Page Title", pageTitle);
        });
        
        Allure.step("Get current URL", () -> {
            String currentUrl = getCurrentUrl();
            Assert.assertNotNull(currentUrl, "Current URL should not be null");
            Assert.assertTrue(currentUrl.contains("gsmarena.com"), "URL should contain gsmarena.com");
            Allure.addAttachment("Current URL", currentUrl);
        });
        
        Allure.step("Take screenshot", () -> {
            String screenshotPath = takeScreenshot("playwright_setup_test");
            Assert.assertNotNull(screenshotPath, "Screenshot should be taken");
            Allure.addAttachment("Screenshot", "image/png", 
                new java.io.File(screenshotPath).toPath().toString());
        });
        
        Allure.step("Log test completion", () -> {
            System.out.println("Playwright setup test completed successfully!");
        });
    }
}
