package com.orangehrm.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.orangehrm.config.FrameworkConfig;

import java.nio.file.Path;

public final class ExtentManager {
    private static ExtentReports extentReports;

    private ExtentManager() {
    }

    public static synchronized ExtentReports getReporter() {
        if (extentReports == null) {
            String reportPath = FrameworkConfig.get("reportPath");
            Path.of(reportPath).getParent().toFile().mkdirs();
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setDocumentTitle("OrangeHRM Playwright Automation");
            spark.config().setReportName("Playwright Java TestNG Report");

            extentReports = new ExtentReports();
            extentReports.attachReporter(spark);
            extentReports.setSystemInfo("Application", "OrangeHRM Demo");
            extentReports.setSystemInfo("Browser", FrameworkConfig.get("browser"));
            extentReports.setSystemInfo("Headless", FrameworkConfig.get("headless"));
        }
        return extentReports;
    }
}
