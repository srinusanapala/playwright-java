package com.orangehrm.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Page;
import com.orangehrm.base.BaseTest;
import com.orangehrm.config.FrameworkConfig;
import com.orangehrm.reporting.ExtentManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestListener implements ITestListener {
    private static final ExtentReports REPORTER = ExtentManager.getReporter();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        TEST.set(REPORTER.createTest(result.getMethod().getMethodName())
                .assignCategory(result.getMethod().getGroups()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = captureScreenshot(result);
        TEST.get().log(Status.FAIL, result.getThrowable());
        if (screenshotPath != null) {
            try {
                TEST.get().addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                TEST.get().warning("Unable to attach screenshot to report: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().log(Status.SKIP, result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        REPORTER.flush();
        TEST.remove();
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
            TEST.get().warning("Screenshot capture failed: " + e.getMessage());
            return null;
        }
    }
}
