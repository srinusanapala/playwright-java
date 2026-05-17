package com.orangehrm.base;

import com.microsoft.playwright.Page;
import com.orangehrm.config.FrameworkConfig;
import com.orangehrm.factory.PlaywrightFactory;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public abstract class BaseTest {
    private static final ThreadLocal<PlaywrightFactory> FACTORY = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        PlaywrightFactory factory = new PlaywrightFactory();
        FACTORY.set(factory);
        PAGE.set(factory.createPage(useStorageState()));
        page().navigate(FrameworkConfig.get("baseUrl"),
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        PlaywrightFactory factory = FACTORY.get();
        if (factory != null) {
            factory.close();
        }
        PAGE.remove();
        FACTORY.remove();
    }

    protected Page page() {
        Page currentPage = PAGE.get();
        if (currentPage == null) {
            throw new IllegalStateException("Playwright page has not been initialized for this thread.");
        }
        return currentPage;
    }

    public static Page currentPage() {
        return PAGE.get();
    }

    protected boolean useStorageState() {
        return false;
    }
}
