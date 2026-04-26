package com.automation.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Button extends UIComponent {
    
    public Button(Page page, String rootSelector) {
        super(page, rootSelector);
    }

    public void click() {
        page.locator(rootSelector).click();
    }

    public String getText() {
        return page.locator(rootSelector).textContent();
    }

    // Add this method
    public Locator getLocator() {
        return page.locator(rootSelector);
    }
}