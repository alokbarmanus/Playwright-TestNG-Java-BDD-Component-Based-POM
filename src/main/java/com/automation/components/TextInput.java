package com.automation.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class TextInput extends UIComponent {
    public TextInput(Page page, String rootSelector) {
        super(page, rootSelector);
    }

    public void fill(String value) {
        page.locator(rootSelector).fill(value);
    }

    public String getValue() {
        return page.locator(rootSelector).inputValue();
    }

    public void clear() {
        page.locator(rootSelector).clear();
    }

    // Add this method
    public Locator getLocator() {
        return page.locator(rootSelector);
    }
}