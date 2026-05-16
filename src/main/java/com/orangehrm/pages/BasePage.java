package com.orangehrm.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.orangehrm.reporting.ExtentTestManager;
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
        String fieldName = displayName(key);
        try {
            ExtentTestManager.info("Fill " + fieldName + " with " + printableValue(key, value));
            Waits.visible(locator);
            locator.fill(value);
            ExtentTestManager.pass("Filled " + fieldName);
        } catch (RuntimeException e) {
            ExtentTestManager.fail("Failed to fill " + fieldName + ": " + e.getMessage());
            throw e;
        }
    }

    protected void click(String key) {
        Locator locator = locator(key);
        String elementName = displayName(key);
        try {
            ExtentTestManager.info("Click " + elementName);
            Waits.visible(locator);
            locator.click();
            ExtentTestManager.pass("Clicked " + elementName);
        } catch (RuntimeException e) {
            ExtentTestManager.fail("Failed to click " + elementName + ": " + e.getMessage());
            throw e;
        }
    }

    protected String text(String key) {
        Locator locator = locator(key);
        String elementName = displayName(key);
        try {
            ExtentTestManager.info("Read text from " + elementName);
            Waits.visible(locator);
            String value = locator.innerText().trim();
            ExtentTestManager.pass("Read text from " + elementName + ": " + value);
            return value;
        } catch (RuntimeException e) {
            ExtentTestManager.fail("Failed to read text from " + elementName + ": " + e.getMessage());
            throw e;
        }
    }

    private String displayName(String key) {
        String spaced = key.replaceAll("([a-z])([A-Z])", "$1 $2").replace('-', ' ').replace('_', ' ');
        return locatorFile + " " + spaced;
    }

    private String printableValue(String key, String value) {
        if (key.toLowerCase().contains("password")) {
            return "********";
        }
        return "'" + value + "'";
    }
}
