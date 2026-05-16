# Playwright Java OrangeHRM Framework Documentation

## Purpose
This repository is a Playwright-based automation framework for OrangeHRM demo application. It is built using Java, Maven, TestNG, and Playwright. The framework is designed to be easy to understand for beginners, with page objects, external locators, test data files, and reusable utilities.

## What this project does
- Launches a browser with Playwright
- Navigates to the OrangeHRM demo login page
- Executes authentication tests and PIM (employee management) tests
- Uses page objects to separate UI operations from test logic
- Loads locators and test data from external files
- Generates HTML reports with ExtentReports
- Captures screenshots on test failure
- Supports browser and runtime configuration through properties

## Key Dependencies
The dependencies are defined in `pom.xml`:

- `com.microsoft.playwright:playwright` — browser automation engine
- `org.testng:testng` — test framework and annotations
- `com.aventstack:extentreports` — HTML test report generation
- `com.google.code.gson:gson` — parsing JSON test data
- `org.slf4j:slf4j-simple` — simple logging implementation

Build plugins:
- `maven-compiler-plugin` — compiles Java source
- `maven-surefire-plugin` — runs TestNG tests

## Project Structure

### Root files
- `pom.xml` — Maven build config, dependencies, compiler target, and surefire configuration
- `README.md` — high-level project overview and run instructions
- `PROJECT_DOCUMENTATION.md` — detailed project documentation
- `testng.xml` — TestNG suite definition and listener registration

### Source folders
- `src/main/java` — framework and page object code
- `src/test/java` — test cases and listeners
- `src/test/resources` — external test data, locators, and config

## Package breakdown

### `com.orangehrm.base`
- `BaseTest.java`
  - Initializes Playwright and opens the application before each test
  - Closes browser resources after each test
  - Provides thread-safe access to the current Playwright `Page`

### `com.orangehrm.config`
- `FrameworkConfig.java`
  - Reads values from `src/test/resources/config/config.properties`
  - Supports system property overrides using `-Dkey=value`
  - Provides helper methods: `get()`, `getInt()`, and `getBoolean()`

### `com.orangehrm.factory`
- `PlaywrightFactory.java`
  - Creates the Playwright browser, context, and page
  - Reads browser settings from config (`browser`, `headless`, `slowMoMs`, `viewportWidth`, `viewportHeight`, `timeoutMs`)
  - Supports Chrome, Firefox, WebKit, Edge, and Chromium
  - Starts tracing when `trace=true`

### `com.orangehrm.pages`
- `BasePage.java`
  - Central page abstraction for locator lookup and common actions
  - Uses `LocatorRepository` and `Waits` utilities
- `LoginPage.java`
  - Handles login actions: valid login, invalid login, forgot password
  - Returns `DashboardPage` after successful login
- `DashboardPage.java`
  - Verifies dashboard load and opens the PIM module
  - Supports logout to return to `LoginPage`
- `PimPage.java`
  - Adds employees, searches by employee ID, resets filters, and opens employee profiles
- `EmployeeProfilePage.java`
  - Updates profile fields like nickname and middle name

### `com.orangehrm.utils`
- `LocatorRepository.java`
  - Loads locators from property files in `src/test/resources/locators`
  - Caches loaded locator files for reuse
- `Waits.java`
  - Provides reusable Playwright wait operations like `visible()` and `networkIdle()`
- `RetryAnalyzer.java`
  - Implements TestNG retry logic based on `retryCount` in config
- `TestDataReader.java`
  - Reads JSON test data from `src/test/resources/testdata`
  - Returns data providers for TestNG tests

### `com.orangehrm.reporting`
- `ExtentManager.java`
  - Creates and configures the ExtentReports reporter
  - Writes reports to the configured path from `config.properties`

### `com.orangehrm.listeners`
- `TestListener.java`
  - Hooks into TestNG lifecycle events
  - Logs pass/fail/skip status to ExtentReports
  - Captures screenshots on failure and attaches them to the report
- `ExtentTestManager.java`
  - Provides thread-safe step logging for the active test
  - Allows page objects to write business and action-level steps into ExtentReports

## Test classes

### `AuthenticationTests.java`
Contains tests for login-related flows:
- `validLoginShowsDashboard` — verifies dashboard appears after valid login
- `invalidLoginShowsError` — checks invalid credential error messages
- `forgotPasswordFlowShowsResetConfirmation` — validates password reset confirmation
- `userCanLogoutAndReturnToLogin` — verifies logout returns to the login page

### `PimTests.java`
Contains PIM workflow tests:
- `pimModuleOpensFromDashboard` — opens PIM from dashboard
- `addEmployeeAndValidateProfile` — creates an employee and validates profile load
- `searchAndEditEmployeeLifecycle` — creates an employee, searches it, edits it, and validates profile load
- `employeeFiltersCanBeReset` — verifies filter reset behavior

## Resource files

### `src/test/resources/config/config.properties`
Contains runtime settings such as:
- `baseUrl` — application URL
- `username`, `password` — default credentials
- `browser`, `headless`, `slowMoMs` — browser launch options
- `viewportWidth`, `viewportHeight` — browser window size
- `timeoutMs` — default Playwright wait timeout
- `retryCount` — number of test retries
- `screenshotDir`, `reportPath` — output locations
- `trace` — whether Playwright tracing is enabled

### `src/test/resources/locators`
Locator files map keys to CSS selectors for each page:
- `login.properties`
- `dashboard.properties`
- `pim.properties`

### `src/test/resources/testdata`
JSON files for data-driven tests:
- `loginData.json`
- `pimData.json`

## How the framework works
1. TestNG loads `testng.xml` and registers `TestListener`
2. Each test class extends `BaseTest`, so `@BeforeMethod` opens a browser page before a test
3. Test methods use page objects like `LoginPage`, `DashboardPage`, and `PimPage`
4. Page objects read locators from external `.properties` files and interact with the UI
5. Shared page actions log step-level details into ExtentReports
6. Test data is provided from JSON files using `TestDataReader`
7. On failure, `TestListener` captures a screenshot and logs it into ExtentReports
8. After each test, `@AfterMethod` closes the browser cleanly

## Running the project
Use Maven from the repository root:

```bash
mvn test
```

Override runtime values with system properties:

```bash
mvn test -Dbrowser=firefox -Dheadless=false
mvn test -Dgroups=smoke
```

## Notes for rookies
- `BaseTest` is the common parent for all tests. It manages browser start/stop.
- Page objects hide selector details and expose actions like `login()` or `addEmployee()`.
- External locators mean selector changes do not require Java code edits.
- Config values are centralized in `config.properties`; use `-Dkey=value` when needed.
- `TestDataReader` allows you to add more test cases simply by editing JSON files.
- `RetryAnalyzer` helps rerun flaky tests automatically once or more if configured.

## Quick file guide
- `pom.xml` — dependencies and test runner config
- `README.md` — quick start and structure overview
- `PROJECT_DOCUMENTATION.md` — this detailed guide
- `testng.xml` — defines suite, listeners, and test classes
- `src/main/java/com/orangehrm/base/BaseTest.java` — browser lifecycle and page access
- `src/main/java/com/orangehrm/factory/PlaywrightFactory.java` — browser/context/page creation
- `src/main/java/com/orangehrm/pages/*` — page object methods and navigation flows
- `src/main/java/com/orangehrm/utils/*` — common helpers for waits, locators, test data, retry logic
- `src/main/java/com/orangehrm/reporting/ExtentManager.java` — HTML report setup
- `src/main/java/com/orangehrm/reporting/ExtentTestManager.java` — per-test step logging
- `src/test/java/com/orangehrm/listeners/TestListener.java` — screenshot/report listener
- `src/test/java/com/orangehrm/tests/*` — actual automation test scenarios
- `src/test/resources/config/config.properties` — runtime settings
- `src/test/resources/locators/*.properties` — element selectors per page
- `src/test/resources/testdata/*.json` — data-driven test inputs
