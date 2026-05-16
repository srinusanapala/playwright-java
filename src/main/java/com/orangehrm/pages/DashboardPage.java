package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.orangehrm.utils.Waits;

public class DashboardPage extends BasePage {
    public DashboardPage(Page page) {
        super(page, "dashboard");
    }

    public boolean isLoaded() {
        Waits.visible(locator("dashboardHeader"));
        return locator("dashboardHeader").isVisible();
    }

    public PimPage openPim() {
        click("pimMenu");
        return new PimPage(page);
    }

    public LoginPage logout() {
        click("userDropdown");
        click("logoutLink");
        page.waitForURL("**/auth/login");
        return new LoginPage(page);
    }
}
