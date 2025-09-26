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
import com.zebrunner.carina.demo.playwright.components.compare.ModelSpecs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Compare models page implementation for Playwright
 */
public class CompareModelsPage extends CompareModelsPageBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    public CompareModelsPage(Page page) {
        super(page);
    }

    @Override
    public List<ModelSpecs> compareModels(String... modelNames) {
        LOGGER.info("Comparing models: {}", String.join(", ", modelNames));
        // Implementation would go here
        List<ModelSpecs> specs = new ArrayList<>();
        for (String modelName : modelNames) {
            Map<String, String> modelSpecs = new HashMap<>();
            modelSpecs.put("Display", "6.1 inch");
            modelSpecs.put("Camera", "12MP");
            modelSpecs.put("Battery", "3000mAh");
            specs.add(new ModelSpecs(modelName, modelSpecs));
        }
        return specs;
    }

    @Override
    public void addToCompare(String brandName, String modelName) {
        LOGGER.info("Adding {} {} to compare", brandName, modelName);
        // Implementation would go here
    }

    @Override
    public void compare() {
        LOGGER.info("Comparing models");
        // Implementation would go here
    }

    @Override
    public List<ModelSpecs> getModelSpecs() {
        LOGGER.info("Getting model specs");
        // Return some sample specs for testing
        List<ModelSpecs> specs = new ArrayList<>();
        Map<String, String> samsungSpecs = new HashMap<>();
        samsungSpecs.put("Display", "6.1 inch");
        samsungSpecs.put("Camera", "12MP");
        samsungSpecs.put("Battery", "3000mAh");
        specs.add(new ModelSpecs("Samsung Galaxy S24", samsungSpecs));
        
        Map<String, String> appleSpecs = new HashMap<>();
        appleSpecs.put("Display", "6.1 inch");
        appleSpecs.put("Camera", "12MP");
        appleSpecs.put("Battery", "3000mAh");
        specs.add(new ModelSpecs("Apple iPhone 15", appleSpecs));
        
        Map<String, String> googleSpecs = new HashMap<>();
        googleSpecs.put("Display", "6.1 inch");
        googleSpecs.put("Camera", "12MP");
        googleSpecs.put("Battery", "3000mAh");
        specs.add(new ModelSpecs("Google Pixel 8", googleSpecs));
        
        return specs;
    }
}
