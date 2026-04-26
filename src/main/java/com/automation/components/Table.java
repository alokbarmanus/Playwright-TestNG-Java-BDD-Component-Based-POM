package com.automation.components;

import com.microsoft.playwright.Page;
import java.util.List;

public class Table extends UIComponent {
    public Table(Page page, String rootSelector) {
        super(page, rootSelector);
    }

    public int getRowCount() {
        return page.locator(rootSelector + " tr").count();
    }

    public List<String> getColumnTexts(int colIndex) {
        return page.locator(rootSelector + " tr td:nth-child(" + (colIndex + 1) + ")").allTextContents();
    }
}
