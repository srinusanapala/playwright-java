package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.orangehrm.utils.Waits;

import java.util.Map;

public class PimPage extends BasePage {
    public PimPage(Page page) {
        super(page, "pim");
    }

    public boolean isLoaded() {
        Waits.visible(locator("pimHeader"));
        return locator("pimHeader").isVisible();
    }

    public EmployeeProfilePage addEmployee(Map<String, String> employee, String employeeId) {
        click("addEmployeeButton");
        fill("employeeFirstName", employee.get("firstName"));
        fill("employeeMiddleName", employee.get("middleName"));
        fill("employeeLastName", employee.get("lastName"));
        locator("employeeId").fill(employeeId);
        click("saveButton");
        Waits.visible(locator("successToast"));
        Waits.visible(locator("personalDetailsHeader"));
        return new EmployeeProfilePage(page);
    }

    public void searchByEmployeeId(String employeeId) {
        fill("employeeIdFilter", employeeId);
        click("searchButton");
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
    }

    public void resetFilters() {
        click("resetButton");
    }

    public boolean hasResults() {
        Waits.visible(locator("recordsFound"));
        return locator("firstResultRow").isVisible();
    }

    public EmployeeProfilePage openFirstResult() {
        click("firstResultEditButton");
        return new EmployeeProfilePage(page);
    }
}
