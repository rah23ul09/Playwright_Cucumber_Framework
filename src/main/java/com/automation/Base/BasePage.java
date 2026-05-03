package com.automation.Base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BasePage {
    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void navigateTo(String url) {
        page.navigate(url);
    }

    public Locator getElement(String selector) {
        return page.locator(selector);
    }

    public void click(String selector) {
        page.locator(selector).click();
    }

    public void fill(String selector, String value) {
        page.locator(selector).fill(value);
    }

    public String getText(String selector) {
        return page.locator(selector).textContent();
    }

    public boolean isVisible(String selector) {
        return page.locator(selector).isVisible();
    }

    public void waitForLoadState() {
        page.waitForLoadState();
    }

}
