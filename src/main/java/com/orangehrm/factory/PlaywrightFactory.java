package com.orangehrm.factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.orangehrm.config.FrameworkConfig;
import com.orangehrm.utils.AuthStateManager;

import java.nio.file.Paths;

public class PlaywrightFactory {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    public Page createPage() {
        return createPage(false);
    }

    public Page createPage(boolean useStorageState) {
        playwright = Playwright.create();
        browser = launchBrowser();
        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setViewportSize(FrameworkConfig.getInt("viewportWidth"), FrameworkConfig.getInt("viewportHeight"));
        if (useStorageState) {
            contextOptions.setStorageStatePath(AuthStateManager.ensureStorageState());
        }
        context = browser.newContext(contextOptions);
        context.setDefaultTimeout(FrameworkConfig.getInt("timeoutMs"));

        if (FrameworkConfig.getBoolean("trace")) {
            context.tracing().start(new com.microsoft.playwright.Tracing.StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true)
                    .setSources(true));
        }

        page = context.newPage();
        return page;
    }

    public void close() {
        if (context != null) {
            if (FrameworkConfig.getBoolean("trace")) {
                context.tracing().stop(new com.microsoft.playwright.Tracing.StopOptions()
                        .setPath(Paths.get("trace.zip")));
            }
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    private Browser launchBrowser() {
        String browserName = FrameworkConfig.get("browser", "chromium").toLowerCase();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(FrameworkConfig.getBoolean("headless"))
                .setSlowMo(FrameworkConfig.getInt("slowMoMs"));

        return switch (browserName) {
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            case "chrome" -> playwright.chromium().launch(options.setChannel("chrome"));
            case "msedge", "edge" -> playwright.chromium().launch(options.setChannel("msedge"));
            default -> playwright.chromium().launch(options);
        };
    }
}
