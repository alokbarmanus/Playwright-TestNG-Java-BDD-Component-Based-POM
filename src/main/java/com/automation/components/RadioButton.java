package com.automation.components;

import com.microsoft.playwright.Page;

public class RadioButton extends UIComponent {
    public RadioButton(Page page, String rootSelector) {
        super(page, rootSelector);
    }

    public void select() {
        page.locator(rootSelector).check();
    }

    public boolean isSelected() {
        return page.locator(rootSelector).isChecked();
    }
}
