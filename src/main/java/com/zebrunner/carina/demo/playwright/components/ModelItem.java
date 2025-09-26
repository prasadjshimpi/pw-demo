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
package com.zebrunner.carina.demo.playwright.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

/**
 * Model item component for Playwright
 */
public class ModelItem {

    private final Page page;
    private final Locator locator;

    public ModelItem(Page page, Locator locator) {
        this.page = page;
        this.locator = locator;
    }

    public String readModel() {
        return locator.textContent();
    }

    public void click() {
        locator.click();
    }

    public boolean isVisible() {
        return locator.isVisible();
    }
}
