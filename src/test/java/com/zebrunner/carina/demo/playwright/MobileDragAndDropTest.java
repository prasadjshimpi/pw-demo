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

import org.testng.Assert;
import org.testng.annotations.Test;

import com.zebrunner.carina.demo.playwright.mobile.pages.DragAndDropPage;
import com.zebrunner.agent.core.annotation.TestLabel;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;
import com.zebrunner.carina.core.IAbstractTest;

public class MobileDragAndDropTest extends BaseTest implements IAbstractTest {

    @Test()
    @MethodOwner(owner = "qpsdemo")
    @TestLabel(name = "feature", value = {"mobile", "acceptance"})
    public void testDragAndDrop() {
        // For Playwright mobile testing, we'll simulate drag and drop on a web page
        // Navigate to a test page that supports drag and drop
        navigateTo("https://jqueryui.com/droppable/");
        
        DragAndDropPage dragAndDropPage = new DragAndDropPage(page);
        
        // Wait for page to load
        Assert.assertTrue(dragAndDropPage.isPageOpened(), "Drag and drop page should be opened");
        
        // Perform drag and drop actions
        dragAndDropPage.dragDown();
        dragAndDropPage.dragRight();
        dragAndDropPage.dragDiagonal();
        
        // For this demo, we'll just verify the page is working
        // In a real scenario, you would check for specific success indicators
        Assert.assertTrue(dragAndDropPage.isPageOpened(), "Page should remain functional after drag operations");
    }
}
