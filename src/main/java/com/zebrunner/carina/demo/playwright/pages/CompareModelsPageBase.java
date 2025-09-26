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
package com.zebrunner.carina.demo.playwright.pages;

import com.microsoft.playwright.Page;
import com.zebrunner.carina.demo.playwright.BasePage;
import com.zebrunner.carina.demo.playwright.components.compare.ModelSpecs;

import java.util.List;

/**
 * Base compare models page class for Playwright
 */
public abstract class CompareModelsPageBase extends BasePage {

    public CompareModelsPageBase(Page page) {
        super(page);
    }

    public CompareModelsPageBase(Page page, String pageUrl) {
        super(page, pageUrl);
    }

    public abstract List<ModelSpecs> compareModels(String... modelNames);
    
    public abstract void addToCompare(String brandName, String modelName);
    
    public abstract void compare();
    
    public abstract List<ModelSpecs> getModelSpecs();
}
