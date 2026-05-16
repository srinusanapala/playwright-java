# Playwright Java CLI Commands

Run all commands from the project root:

```bash
cd /Users/abhishek/Desktop/playwright-java
```

## Basic Test Runs

```bash
# Run the complete TestNG suite in default mode from config.properties.
mvn test
```

```bash
# Run the complete suite after deleting old compiled classes and test outputs.
mvn clean test
```

```bash
# Run the complete suite in headed mode so the browser window is visible.
mvn test -Dheadless=false
```

```bash
# Run the complete suite in headless mode explicitly.
mvn test -Dheadless=true
```

## Slow Motion Runs

```bash
# Run in headed mode with 250 ms slow motion after each Playwright action.
mvn test -Dheadless=false -DslowMoMs=250
```

```bash
# Run in headed mode with 500 ms slow motion for easier visual debugging.
mvn test -Dheadless=false -DslowMoMs=500
```

```bash
# Run in headed mode with 1000 ms slow motion for demo or training sessions.
mvn test -Dheadless=false -DslowMoMs=1000
```

```bash
# Run Chromium in headed mode with slow motion and a longer timeout.
mvn test -Dbrowser=chromium -Dheadless=false -DslowMoMs=500 -DtimeoutMs=120000
```

## Browser Selection

```bash
# Run all tests on bundled Playwright Chromium.
mvn test -Dbrowser=chromium
```

```bash
# Run all tests on bundled Playwright Firefox.
mvn test -Dbrowser=firefox
```

```bash
# Run all tests on bundled Playwright WebKit.
mvn test -Dbrowser=webkit
```

```bash
# Run all tests on locally installed Google Chrome.
mvn test -Dbrowser=chrome
```

```bash
# Run all tests on locally installed Microsoft Edge.
mvn test -Dbrowser=edge
```

```bash
# Run Chromium in headed mode.
mvn test -Dbrowser=chromium -Dheadless=false
```

```bash
# Run Firefox in headed mode.
mvn test -Dbrowser=firefox -Dheadless=false
```

```bash
# Run WebKit in headed mode.
mvn test -Dbrowser=webkit -Dheadless=false
```

```bash
# Run Chrome in headed mode with slow motion.
mvn test -Dbrowser=chrome -Dheadless=false -DslowMoMs=500
```

```bash
# Run Edge in headed mode with slow motion.
mvn test -Dbrowser=edge -Dheadless=false -DslowMoMs=500
```

## Multi-Browser Runs

```bash
# Run the full suite once on Chromium, once on Firefox, and once on WebKit.
for browser in chromium firefox webkit; do mvn test -Dbrowser=$browser; done
```

```bash
# Run the full suite in headed mode across Chromium, Firefox, and WebKit.
for browser in chromium firefox webkit; do mvn test -Dbrowser=$browser -Dheadless=false; done
```

```bash
# Run the smoke group across Chromium, Firefox, and WebKit.
for browser in chromium firefox webkit; do mvn test -Dgroups=smoke -Dbrowser=$browser; done
```

```bash
# Run regression tests across Chromium, Firefox, and WebKit with slow motion.
for browser in chromium firefox webkit; do mvn test -Dgroups=regression -Dbrowser=$browser -Dheadless=false -DslowMoMs=250; done
```

## TestNG Groups

```bash
# Run only tests tagged with the smoke group.
mvn test -Dgroups=smoke
```

```bash
# Run only tests tagged with the regression group.
mvn test -Dgroups=regression
```

```bash
# Run smoke tests in headed mode.
mvn test -Dgroups=smoke -Dheadless=false
```

```bash
# Run regression tests in headed mode with slow motion.
mvn test -Dgroups=regression -Dheadless=false -DslowMoMs=500
```

```bash
# Run smoke tests on Firefox.
mvn test -Dgroups=smoke -Dbrowser=firefox
```

```bash
# Run regression tests on WebKit.
mvn test -Dgroups=regression -Dbrowser=webkit
```

## Test Classes

```bash
# Run only the authentication test class.
mvn test -Dtest=AuthenticationTests
```

```bash
# Run only the PIM test class.
mvn test -Dtest=PimTests
```

```bash
# Run authentication tests in headed mode.
mvn test -Dtest=AuthenticationTests -Dheadless=false
```

```bash
# Run PIM tests in headed mode with slow motion.
mvn test -Dtest=PimTests -Dheadless=false -DslowMoMs=500
```

```bash
# Run the authentication test class on Firefox.
mvn test -Dtest=AuthenticationTests -Dbrowser=firefox
```

```bash
# Run the PIM test class on Chromium with a longer timeout.
mvn test -Dtest=PimTests -Dbrowser=chromium -DtimeoutMs=120000
```

## Single Test Methods

```bash
# Run only the valid login test.
mvn test -Dtest=AuthenticationTests#validLoginShowsDashboard
```

```bash
# Run only the invalid login test.
mvn test -Dtest=AuthenticationTests#invalidLoginShowsError
```

```bash
# Run only the forgot password test.
mvn test -Dtest=AuthenticationTests#forgotPasswordFlowShowsResetConfirmation
```

```bash
# Run only the logout test in headed mode.
mvn test -Dtest=AuthenticationTests#userCanLogoutAndReturnToLogin -Dheadless=false
```

```bash
# Run only the PIM navigation test.
mvn test -Dtest=PimTests#pimModuleOpensFromDashboard
```

```bash
# Run only the add employee test.
mvn test -Dtest=PimTests#addEmployeeAndValidateProfile
```

```bash
# Run only the employee lifecycle test in headed mode with slow motion.
mvn test -Dtest=PimTests#searchAndEditEmployeeLifecycle -Dheadless=false -DslowMoMs=500
```

```bash
# Run only the PIM filter reset test.
mvn test -Dtest=PimTests#employeeFiltersCanBeReset
```

## Trace Generation

```bash
# Run all tests with Playwright tracing enabled.
mvn test -Dtrace=true
```

```bash
# Run tests in headed mode with tracing enabled.
mvn test -Dheadless=false -Dtrace=true
```

```bash
# Run tests in headed mode with tracing and slow motion.
mvn test -Dheadless=false -Dtrace=true -DslowMoMs=500
```

```bash
# Run only authentication tests with tracing enabled.
mvn test -Dtest=AuthenticationTests -Dtrace=true
```

```bash
# Run only PIM tests with tracing enabled.
mvn test -Dtest=PimTests -Dtrace=true
```

```bash
# Run a single employee lifecycle test with tracing, headed browser, and slow motion.
mvn test -Dtest=PimTests#searchAndEditEmployeeLifecycle -Dheadless=false -Dtrace=true -DslowMoMs=500
```

```bash
# Run smoke tests with tracing enabled.
mvn test -Dgroups=smoke -Dtrace=true
```

```bash
# Run regression tests with tracing enabled.
mvn test -Dgroups=regression -Dtrace=true
```

## Trace Viewer

```bash
# Open the generated Playwright trace.zip in Trace Viewer.
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace trace.zip"
```

```bash
# Open Trace Viewer after running a headed trace test.
mvn test -Dheadless=false -Dtrace=true && mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace trace.zip"
```

```bash
# Open Trace Viewer after running one slow-motion lifecycle test.
mvn test -Dtest=PimTests#searchAndEditEmployeeLifecycle -Dheadless=false -DslowMoMs=500 -Dtrace=true && mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace trace.zip"
```

## Report Commands

```bash
# Open the Extent HTML report generated by the latest test run.
open reports/extent-report.html
```

```bash
# Run the full suite and open the Extent report after completion.
mvn test && open reports/extent-report.html
```

```bash
# Run headed tests and open the Extent report after completion.
mvn test -Dheadless=false && open reports/extent-report.html
```

```bash
# Run a traced test, open the Extent report, then open Trace Viewer.
mvn test -Dtrace=true && open reports/extent-report.html && mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace trace.zip"
```

## Runtime Configuration Overrides

```bash
# Run with a larger browser viewport.
mvn test -DviewportWidth=1920 -DviewportHeight=1080
```

```bash
# Run headed Chromium with a 1920x1080 viewport.
mvn test -Dbrowser=chromium -Dheadless=false -DviewportWidth=1920 -DviewportHeight=1080
```

```bash
# Run with a longer Playwright action timeout.
mvn test -DtimeoutMs=180000
```

```bash
# Disable retry for the current run.
mvn test -DretryCount=0
```

```bash
# Retry failed tests up to two times for the current run.
mvn test -DretryCount=2
```

```bash
# Override the OrangeHRM username and password for the current run.
mvn test -Dusername=Admin -Dpassword=admin123
```

```bash
# Override the application URL for the current run.
mvn test -DbaseUrl=https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
```

## Playwright Browser Install Commands

```bash
# Install Playwright browser binaries into the project-local browser cache.
PLAYWRIGHT_BROWSERS_PATH=.playwright-browsers mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

```bash
# Install only Chromium into the project-local browser cache.
PLAYWRIGHT_BROWSERS_PATH=.playwright-browsers mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

```bash
# Install only Firefox into the project-local browser cache.
PLAYWRIGHT_BROWSERS_PATH=.playwright-browsers mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install firefox"
```

```bash
# Install only WebKit into the project-local browser cache.
PLAYWRIGHT_BROWSERS_PATH=.playwright-browsers mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install webkit"
```

## Cleanup Commands

```bash
# Remove compiled classes and Surefire outputs through Maven.
mvn clean
```

```bash
# Remove old Extent report files.
rm -rf reports
```

```bash
# Remove old screenshots.
rm -rf screenshots
```

```bash
# Remove the latest Playwright trace file.
rm -f trace.zip
```

## Notes

- Playwright Java tests are run through Maven and TestNG, so `mvn test` is the correct equivalent of `npx playwright test` for this project.
- `browser` supports `chromium`, `firefox`, `webkit`, `chrome`, `edge`, and `msedge`.
- `trace=true` writes to `trace.zip`. Because the current framework uses one trace file, parallel tests can overwrite it with the last completed trace.
- TestNG retry can make the summary show skipped retry attempts even when the final build is successful.
- The Extent report is written to `reports/extent-report.html`.
