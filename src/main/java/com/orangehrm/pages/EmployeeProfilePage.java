package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.orangehrm.reporting.ExtentTestManager;
import com.orangehrm.utils.Waits;

public class EmployeeProfilePage extends BasePage {
    public EmployeeProfilePage(Page page) {
        super(page, "pim");
    }

    public boolean isLoaded() {
        ExtentTestManager.info("Validate employee profile page is loaded");
        Waits.visible(locator("personalDetailsHeader"));
        return locator("personalDetailsHeader").isVisible();
    }

    public void updateNickname(String nickname) {
        ExtentTestManager.info("Update employee nickname");
        fill("nicknameInput", nickname);
        click("personalDetailsSaveButton");
        Waits.visible(locator("successToast"));
    }

    public void updateMiddleName(String middleName) {
        ExtentTestManager.info("Update employee middle name");
        fill("employeeMiddleName", middleName);
        click("saveButton");
        Waits.visible(locator("successToast"));
    }
}
