package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.orangehrm.reporting.ExtentTestManager;
import com.orangehrm.utils.Waits;

public class DashboardPage extends BasePage {
    public DashboardPage(Page page) {
        super(page, "dashboard");
    }

    public boolean isLoaded() {
        ExtentTestManager.info("Validate dashboard page is loaded");
        Waits.visible(locator("dashboardHeader"));
        return locator("dashboardHeader").isVisible();
    }

    public PimPage openPim() {
        ExtentTestManager.info("Open PIM module from dashboard");
        click("pimMenu");
        return new PimPage(page);
    }

    public LoginPage logout() {
        ExtentTestManager.info("Logout from OrangeHRM");
        click("userDropdown");
        click("logoutLink");
        page.waitForURL("**/auth/login");
        return new LoginPage(page);
    }
}
