package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.orangehrm.utils.Waits;

public class EmployeeProfilePage extends BasePage {
    public EmployeeProfilePage(Page page) {
        super(page, "pim");
    }

    public boolean isLoaded() {
        Waits.visible(locator("personalDetailsHeader"));
        return locator("personalDetailsHeader").isVisible();
    }

    public void updateNickname(String nickname) {
        fill("nicknameInput", nickname);
        click("personalDetailsSaveButton");
        Waits.visible(locator("successToast"));
    }

    public void updateMiddleName(String middleName) {
        fill("employeeMiddleName", middleName);
        click("saveButton");
        Waits.visible(locator("successToast"));
    }
}
