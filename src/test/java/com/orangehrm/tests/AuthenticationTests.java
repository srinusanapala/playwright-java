package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.RetryAnalyzer;
import com.orangehrm.utils.TestDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class AuthenticationTests extends BaseTest {
    @DataProvider(name = "validUsers")
    public Object[][] validUsers() {
        return TestDataReader.records("loginData.json", "validUsers");
    }

    @DataProvider(name = "invalidUsers")
    public Object[][] invalidUsers() {
        return TestDataReader.records("loginData.json", "invalidUsers");
    }

    @DataProvider(name = "forgotPasswordUsers")
    public Object[][] forgotPasswordUsers() {
        return TestDataReader.records("loginData.json", "forgotPasswordUsers");
    }

    @Test(groups = {"smoke", "regression"}, dataProvider = "validUsers", retryAnalyzer = RetryAnalyzer.class)
    public void validLoginShowsDashboard(Map<String, String> user) {
        DashboardPage dashboardPage = new LoginPage(page()).login(user.get("username"), user.get("password"));
        Assert.assertTrue(dashboardPage.isLoaded(), "Dashboard should be visible after valid login.");
    }

    @Test(groups = {"regression"}, dataProvider = "invalidUsers", retryAnalyzer = RetryAnalyzer.class)
    public void invalidLoginShowsError(Map<String, String> user) {
        LoginPage loginPage = new LoginPage(page());
        loginPage.submitInvalidLogin(user.get("username"), user.get("password"));
        Assert.assertTrue(loginPage.loginError().contains(user.get("expectedMessage")),
                "Expected invalid login message should be displayed.");
    }

    @Test(groups = {"regression"}, dataProvider = "forgotPasswordUsers", retryAnalyzer = RetryAnalyzer.class)
    public void forgotPasswordFlowShowsResetConfirmation(Map<String, String> user) {
        LoginPage loginPage = new LoginPage(page());
        loginPage.requestPasswordReset(user.get("username"));
        Assert.assertTrue(loginPage.resetConfirmation().toLowerCase().contains("reset password"),
                "Reset password confirmation should be displayed.");
    }

    @Test(groups = {"smoke", "regression"}, dataProvider = "validUsers", retryAnalyzer = RetryAnalyzer.class)
    public void userCanLogoutAndReturnToLogin(Map<String, String> user) {
        LoginPage loginPage = new LoginPage(page()).login(user.get("username"), user.get("password")).logout();
        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login button should be visible after logout.");
    }
}
