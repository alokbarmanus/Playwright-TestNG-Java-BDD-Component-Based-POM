package com.automation.components;

import com.microsoft.playwright.Page;

public abstract class UIComponent {
    protected final Page page;
    protected final String rootSelector;

    public UIComponent(Page page, String rootSelector) {
        this.page = page;
        this.rootSelector = rootSelector;
    }
}
