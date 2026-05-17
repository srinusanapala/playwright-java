package com.orangehrm.utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitUntilState;
import com.orangehrm.config.FrameworkConfig;

import java.nio.file.Files;
import java.nio.file.Path;

public final class AuthStateManager {
    private static final Object LOCK = new Object();

    private AuthStateManager() {
    }

    public static Path ensureStorageState() {
        Path storageStatePath = Path.of(FrameworkConfig.get("storageStatePath"));
        if (Files.exists(storageStatePath)) {
            return storageStatePath;
        }
        synchronized (LOCK) {
            if (Files.exists(storageStatePath)) {
                return storageStatePath;
            }
            createStorageState(storageStatePath);
            return storageStatePath;
        }
    }

    private static void createStorageState(Path storageStatePath) {
        try {
            Files.createDirectories(storageStatePath.getParent());
            try (Playwright playwright = Playwright.create()) {
                Browser browser = launchBrowser(playwright);
                BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                        .setViewportSize(FrameworkConfig.getInt("viewportWidth"), FrameworkConfig.getInt("viewportHeight")));
                context.setDefaultTimeout(FrameworkConfig.getInt("timeoutMs"));
                Page page = context.newPage();
                page.navigate(FrameworkConfig.get("baseUrl"),
                        new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
                page.locator(LocatorRepository.get("login", "usernameInput")).fill(FrameworkConfig.get("username"));
                page.locator(LocatorRepository.get("login", "passwordInput")).fill(FrameworkConfig.get("password"));
                page.locator(LocatorRepository.get("login", "loginButton")).click();
                page.locator(LocatorRepository.get("dashboard", "dashboardHeader")).waitFor();
                context.storageState(new BrowserContext.StorageStateOptions().setPath(storageStatePath).setIndexedDB(true));
                context.close();
                browser.close();
            }
        } catch (Exception e) {
            throw new IllegalStateException("Unable to create Playwright storage state at " + storageStatePath, e);
        }
    }

    private static Browser launchBrowser(Playwright playwright) {
        String browserName = FrameworkConfig.get("browser", "chromium").toLowerCase();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(true)
                .setSlowMo(0);

        return switch (browserName) {
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            case "chrome" -> playwright.chromium().launch(options.setChannel("chrome"));
            case "msedge", "edge" -> playwright.chromium().launch(options.setChannel("msedge"));
            default -> playwright.chromium().launch(options);
        };
    }
}
