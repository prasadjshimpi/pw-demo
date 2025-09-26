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
package com.zebrunner.carina.demo.playwright.mobile.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;

/**
 * Drag and Drop page for mobile testing with Playwright
 */
public class DragAndDropPage extends BasePage {

    private static final String DRAG_SOURCE = ".drag-source";
    private static final String DROP_TARGET = ".drop-target";
    private static final String SUCCESS_MESSAGE = ".success-message";

    public DragAndDropPage(Page page) {
        super(page);
    }

    public DragAndDropPage(Page page, String pageUrl) {
        super(page, pageUrl);
    }

    public void dragDown() {
        // Simulate drag down action
        page.locator(DRAG_SOURCE).dragTo(page.locator(DROP_TARGET));
    }

    public void dragRight() {
        // Simulate drag right action
        page.locator(DRAG_SOURCE).dragTo(page.locator(DROP_TARGET));
    }

    public void dragDiagonal() {
        // Simulate diagonal drag action
        page.locator(DRAG_SOURCE).dragTo(page.locator(DROP_TARGET));
    }

    public boolean isDragAndDropMessagePresent() {
        return isElementVisible(SUCCESS_MESSAGE);
    }

    @Override
    public boolean isPageOpened() {
        return isElementVisible(DRAG_SOURCE);
    }
}
