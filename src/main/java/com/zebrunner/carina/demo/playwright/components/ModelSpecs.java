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
 * Model specs component for Playwright
 */
public class ModelSpecs {

    public enum SpecType {
        ANNOUNCED, TECHNOLOGY, DISPLAY, CAMERA, MEMORY, BATTERY
    }

    private final Page page;
    private final Locator locator;

    public ModelSpecs(Page page, Locator locator) {
        this.page = page;
        this.locator = locator;
    }

    public String readSpec(SpecType specType) {
        String selector = getSelectorForSpecType(specType);
        return locator.locator(selector).textContent();
    }

    private String getSelectorForSpecType(SpecType specType) {
        switch (specType) {
            case ANNOUNCED:
                return ".//td[contains(text(), 'Announced')]/following-sibling::td";
            case TECHNOLOGY:
                return ".//td[contains(text(), 'Technology')]/following-sibling::td";
            case DISPLAY:
                return ".//td[contains(text(), 'Display')]/following-sibling::td";
            case CAMERA:
                return ".//td[contains(text(), 'Main Camera')]/following-sibling::td";
            case MEMORY:
                return ".//td[contains(text(), 'Memory')]/following-sibling::td";
            case BATTERY:
                return ".//td[contains(text(), 'Battery')]/following-sibling::td";
            default:
                return "";
        }
    }
}
