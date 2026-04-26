package com.automation.components;

import com.microsoft.playwright.Page;

public class Checkbox extends UIComponent {
    public Checkbox(Page page, String rootSelector) {
        super(page, rootSelector);
    }

    public void check() {
        page.locator(rootSelector).check();
    }

    public void uncheck() {
        page.locator(rootSelector).uncheck();
    }

    public boolean isChecked() {
        return page.locator(rootSelector).isChecked();
    }
}
