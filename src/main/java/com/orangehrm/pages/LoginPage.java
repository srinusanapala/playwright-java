package com.orangehrm.pages;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {
    public LoginPage(Page page) {
        super(page, "login");
    }

    public DashboardPage login(String username, String password) {
        fill("usernameInput", username);
        fill("passwordInput", password);
        click("loginButton");
        return new DashboardPage(page);
    }

    public void submitInvalidLogin(String username, String password) {
        fill("usernameInput", username);
        fill("passwordInput", password);
        click("loginButton");
    }

    public String loginError() {
        return text("loginError");
    }

    public void requestPasswordReset(String username) {
        click("forgotPasswordLink");
        fill("resetUsernameInput", username);
        click("resetButton");
    }

    public String resetConfirmation() {
        return text("resetSuccess");
    }

    public boolean isLoginFormVisible() {
        com.orangehrm.utils.Waits.visible(locator("loginButton"));
        return locator("loginButton").isVisible();
    }
}
