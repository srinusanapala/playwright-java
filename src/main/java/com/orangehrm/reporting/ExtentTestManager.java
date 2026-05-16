package com.orangehrm.reporting;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public final class ExtentTestManager {
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentTestManager() {
    }

    public static void setTest(ExtentTest test) {
        TEST.set(test);
    }

    public static ExtentTest getTest() {
        return TEST.get();
    }

    public static void pass(String message) {
        log(Status.PASS, message);
    }

    public static void info(String message) {
        log(Status.INFO, message);
    }

    public static void fail(String message) {
        log(Status.FAIL, message);
    }

    public static void removeTest() {
        TEST.remove();
    }

    private static void log(Status status, String message) {
        ExtentTest test = TEST.get();
        if (test != null) {
            test.log(status, message);
        }
    }
}
