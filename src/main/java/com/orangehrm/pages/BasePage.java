package com.orangehrm.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.orangehrm.utils.LocatorRepository;
import com.orangehrm.utils.Waits;

public abstract class BasePage {
    protected final Page page;
    private final String locatorFile;

    protected BasePage(Page page, String locatorFile) {
        this.page = page;
        this.locatorFile = locatorFile;
    }

    protected Locator locator(String key) {
        return page.locator(LocatorRepository.get(locatorFile, key));
    }

    protected void fill(String key, String value) {
        Locator locator = locator(key);
        Waits.visible(locator);
        locator.fill(value);
    }

    protected void click(String key) {
        Locator locator = locator(key);
        Waits.visible(locator);
        locator.click();
    }

    protected String text(String key) {
        Locator locator = locator(key);
        Waits.visible(locator);
        return locator.innerText().trim();
    }
}
