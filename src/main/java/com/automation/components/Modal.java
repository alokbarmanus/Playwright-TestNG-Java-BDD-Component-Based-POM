package com.automation.components;

import com.microsoft.playwright.Page;

public class Modal extends UIComponent {
    public Modal(Page page, String rootSelector) {
        super(page, rootSelector);
    }

    public boolean isVisible() {
        return page.locator(rootSelector).isVisible();
    }

    public void close(String closeBtnSelector) {
        page.locator(rootSelector + " " + closeBtnSelector).click();
    }
}
