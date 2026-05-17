package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.config.FrameworkConfig;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.EmployeeProfilePage;
import com.orangehrm.pages.PimPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.RetryAnalyzer;
import com.orangehrm.utils.TestDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Instant;
import java.util.Map;

public class PimTests extends BaseTest {
    @DataProvider(name = "employees")
    public Object[][] employees() {
        return TestDataReader.records("pimData.json", "employees");
    }

    @Test(groups = {"smoke", "regression"}, retryAnalyzer = RetryAnalyzer.class)
    public void pimModuleOpensFromDashboard() {
        PimPage pimPage = loginAndOpenPim();
        Assert.assertTrue(pimPage.isLoaded(), "PIM page should open from the dashboard.");
    }

    @Test(groups = {"regression"}, dataProvider = "employees", retryAnalyzer = RetryAnalyzer.class)
    public void addEmployeeAndValidateProfile(Map<String, String> employee) {
        PimPage pimPage = loginAndOpenPim();
        EmployeeProfilePage profilePage = pimPage.addEmployee(employee, uniqueEmployeeId());
        Assert.assertTrue(profilePage.isLoaded(), "Employee profile should load after creating employee.");
    }

    @Test(groups = {"regression"}, dataProvider = "employees", retryAnalyzer = RetryAnalyzer.class)
    public void searchAndEditEmployeeLifecycle(Map<String, String> employee) {
        PimPage pimPage = loginAndOpenPim();
        String employeeId = uniqueEmployeeId();
        pimPage.addEmployee(employee, employeeId);

        pimPage = new DashboardPage(page()).openPim();
        pimPage.searchByEmployeeId(employeeId);

        Assert.assertTrue(pimPage.hasResults(), "Newly created employee should appear in search results.");
        EmployeeProfilePage profilePage = pimPage.openFirstResult();
        profilePage.updateMiddleName(employee.get("middleName") + employeeId);
        Assert.assertTrue(profilePage.isLoaded(), "Employee profile should remain loaded after edit.");
    }

    @Test(groups = {"regression"}, dataProvider = "employees", retryAnalyzer = RetryAnalyzer.class)
    public void employeeFiltersCanBeReset(Map<String, String> employee) {
        PimPage pimPage = loginAndOpenPim();
        pimPage.searchByEmployeeId(uniqueEmployeeId());
        pimPage.resetFilters();
        Assert.assertTrue(pimPage.isLoaded(), "PIM page should remain loaded after filters reset.");
    }

    private PimPage loginAndOpenPim() {
        if (page().url().contains("/auth/login")) {
            return new LoginPage(page())
                    .login(FrameworkConfig.get("username"), FrameworkConfig.get("password"))
                    .openPim();
        }
        return new DashboardPage(page()).openPim();
    }

    private String uniqueEmployeeId() {
        long seed = Instant.now().toEpochMilli() + Thread.currentThread().getId();
        return String.valueOf(seed).substring(4);
    }

    @Override
    protected boolean useStorageState() {
        return FrameworkConfig.getBoolean("useStorageState");
    }
}
