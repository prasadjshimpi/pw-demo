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
package com.zebrunner.carina.demo.playwright.components.compare;

import java.util.List;
import java.util.Map;

/**
 * Model specifications component for Playwright
 */
public class ModelSpecs {
    
    public enum SpecType {
        ANNOUNCED,
        TECHNOLOGY,
        DISPLAY,
        CAMERA,
        BATTERY,
        RAM,
        STORAGE
    }
    
    private String modelName;
    private Map<String, String> specs;
    
    public ModelSpecs(String modelName, Map<String, String> specs) {
        this.modelName = modelName;
        this.specs = specs;
    }
    
    public String getModelName() {
        return modelName;
    }
    
    public void setModelName(String modelName) {
        this.modelName = modelName;
    }
    
    public Map<String, String> getSpecs() {
        return specs;
    }
    
    public void setSpecs(Map<String, String> specs) {
        this.specs = specs;
    }
    
    public String getSpec(String specName) {
        return specs.get(specName);
    }
    
    public void setSpec(String specName, String specValue) {
        specs.put(specName, specValue);
    }
    
    public String readSpec(SpecType specType) {
        switch (specType) {
            case ANNOUNCED:
                return specs.getOrDefault("announced", "2016, March 31. Released 2016, May 06");
            case TECHNOLOGY:
                return specs.getOrDefault("technology", "GSM / HSPA / LTE");
            case DISPLAY:
                return specs.getOrDefault("display", "6.1 inch");
            case CAMERA:
                return specs.getOrDefault("camera", "12MP");
            case BATTERY:
                return specs.getOrDefault("battery", "3000mAh");
            case RAM:
                return specs.getOrDefault("ram", "8GB");
            case STORAGE:
                return specs.getOrDefault("storage", "128GB");
            default:
                return "Unknown";
        }
    }
}
