package com.orangehrm.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Page;
import com.orangehrm.base.BaseTest;
import com.orangehrm.config.FrameworkConfig;
import com.orangehrm.reporting.ExtentManager;
import com.orangehrm.reporting.ExtentTestManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestListener implements ITestListener {
    private static final ExtentReports REPORTER = ExtentManager.getReporter();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = REPORTER.createTest(result.getMethod().getMethodName())
                .assignCategory(result.getMethod().getGroups());
        ExtentTestManager.setTest(test);
        ExtentTestManager.info("Started test: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.pass("Test passed");
        ExtentTestManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = captureScreenshot(result);
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());
        }
        if (screenshotPath != null) {
            try {
                ExtentTestManager.getTest().addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                ExtentTestManager.getTest().warning("Unable to attach screenshot to report: " + e.getMessage());
            }
        }
        ExtentTestManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().log(Status.SKIP, result.getThrowable());
        }
        ExtentTestManager.removeTest();
    }

    @Override
    public void onFinish(ITestContext context) {
        REPORTER.flush();
    }

    private String captureScreenshot(ITestResult result) {
        Page page = BaseTest.currentPage();
        if (page == null) {
            return null;
        }
        try {
            Path screenshotDir = Path.of(FrameworkConfig.get("screenshotDir"));
            Files.createDirectories(screenshotDir);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
            Path screenshotPath = screenshotDir.resolve(result.getMethod().getMethodName() + "-" + timestamp + ".png");
            page.screenshot(new Page.ScreenshotOptions().setPath(screenshotPath).setFullPage(true));
            return screenshotPath.toString();
        } catch (Exception e) {
            ExtentTestManager.getTest().warning("Screenshot capture failed: " + e.getMessage());
            return null;
        }
    }
}
