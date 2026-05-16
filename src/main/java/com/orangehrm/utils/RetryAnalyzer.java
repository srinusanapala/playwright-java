package com.orangehrm.utils;

import com.orangehrm.config.FrameworkConfig;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempt;
    private final int maxAttempts = FrameworkConfig.getInt("retryCount");

    @Override
    public boolean retry(ITestResult result) {
        if (attempt < maxAttempts) {
            attempt++;
            return true;
        }
        return false;
    }
}
