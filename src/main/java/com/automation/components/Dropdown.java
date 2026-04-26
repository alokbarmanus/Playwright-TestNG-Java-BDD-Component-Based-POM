package com.automation.components;

import com.microsoft.playwright.Page;
import java.util.List;

public class Dropdown extends UIComponent {
    public Dropdown(Page page, String rootSelector) {
        super(page, rootSelector);
    }

    public void selectByVisibleText(String text) {
        page.locator(rootSelector).selectOption(new com.microsoft.playwright.options.SelectOption().setLabel(text));
    }

    public void selectByValue(String value) {
        page.locator(rootSelector).selectOption(value);
    }

    public List<String> getAllOptions() {
        return page.locator(rootSelector + " option").allTextContents();
    }

    public String getSelectedValue() {
        return page.locator(rootSelector).inputValue();
    }
}
