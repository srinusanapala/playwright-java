package com.orangehrm.utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.LoadState;

public final class Waits {
    private Waits() {
    }

    public static void visible(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(com.microsoft.playwright.options.WaitForSelectorState.VISIBLE));
    }

    public static void networkIdle(com.microsoft.playwright.Page page) {
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }
}
