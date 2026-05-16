# Optimized Prompt To Recreate This Project

Use this prompt when you want an AI coding agent to create the same Playwright Java framework from scratch.

```text
You are a senior SDET architect and Playwright Java expert.

Goal:
Create a complete, working, production-style Playwright Java automation framework for OrangeHRM using Java, Maven, TestNG, Playwright, Page Object Model, ExtentReports, external locators, external test data, screenshots on failure, retry logic, trace support, and CLI documentation.

Application under test:
- URL: https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
- Username: Admin
- Password: admin123

Core requirements:
1. Create a Maven Java project that runs with:
   mvn test
2. Use Playwright Java, TestNG, Maven Surefire, ExtentReports, Gson, and SLF4J simple logging.
3. Use Java 17 compiler release.
4. Implement a layered framework with these packages:
   - com.orangehrm.base
   - com.orangehrm.config
   - com.orangehrm.factory
   - com.orangehrm.pages
   - com.orangehrm.reporting
   - com.orangehrm.utils
   - com.orangehrm.listeners
   - com.orangehrm.tests
5. Use Page Object Model.
6. Do not hardcode locators inside test classes.
7. Store locators externally in src/test/resources/locators.
8. Store runtime config in src/test/resources/config/config.properties.
9. Store test data in JSON files under src/test/resources/testdata.
10. Use TestNG DataProvider for data-driven tests.
11. Use @BeforeMethod and @AfterMethod in a BaseTest.
12. Support TestNG groups: smoke and regression.
13. Use testng.xml with parallel method execution.
14. Use BrowserContext and Page per test for isolation.
15. Support browser config values:
    - chromium
    - firefox
    - webkit
    - chrome
    - edge/msedge
16. Support command-line overrides:
    - -Dbrowser=chromium
    - -Dheadless=false
    - -DslowMoMs=500
    - -Dtrace=true
    - -DtimeoutMs=120000
    - -DviewportWidth=1920
    - -DviewportHeight=1080
    - -DretryCount=0
17. Use smart Playwright waits and Locator API.
18. Do not use Thread.sleep().
19. Capture screenshots on failure.
20. Generate an Extent HTML report at reports/extent-report.html.
21. Add Extent step-level logging for every common action:
    - fill
    - click
    - read text
    - business steps such as login, open PIM, add employee, search employee, update profile
22. Mask password values in report logs.
23. Support Playwright trace generation with -Dtrace=true.
24. Write trace output to trace.zip.
25. Configure Playwright browsers to use a project-local cache:
    .playwright-browsers
26. Add .gitignore entries for generated artifacts:
    - target/
    - reports/
    - screenshots/
    - .playwright-browsers/
    - trace.zip
    - .DS_Store
27. Add MCP config files:
    - mcp.json
    - .vscode/mcp.json
    Include Playwright MCP using npx @playwright/mcp@latest --isolated.
    Include GitHub MCP using ghcr.io/github/github-mcp-server through Docker.
28. Add .vscode/settings.json with Java build config setting.

Required test scenarios:

AuthenticationTests:
1. validLoginShowsDashboard
   - Group: smoke, regression
   - DataProvider from loginData.json
   - Login with valid credentials
   - Assert dashboard is visible
2. invalidLoginShowsError
   - Group: regression
   - DataProvider from loginData.json
   - Submit invalid credentials
   - Assert invalid login message
3. forgotPasswordFlowShowsResetConfirmation
   - Group: regression
   - DataProvider from loginData.json
   - Submit forgot password flow
   - Assert reset password confirmation/error page is shown
4. userCanLogoutAndReturnToLogin
   - Group: smoke, regression
   - Login, logout, assert login form is visible again

PimTests:
1. pimModuleOpensFromDashboard
   - Group: smoke, regression
   - Login and open PIM
   - Assert PIM page is visible
2. addEmployeeAndValidateProfile
   - Group: regression
   - DataProvider from pimData.json
   - Add employee with unique employee ID
   - Assert employee profile is visible
3. searchAndEditEmployeeLifecycle
   - Group: regression
   - Add employee
   - Search employee by ID
   - Open first result
   - Update a stable visible profile field
   - Assert profile remains visible
4. employeeFiltersCanBeReset
   - Group: regression
   - Open PIM
   - Search by generated employee ID
   - Reset filters
   - Assert PIM page remains visible

Files to generate:
- pom.xml
- testng.xml
- .gitignore
- README.md
- PROJECT_DOCUMENTATION.md
- COMMANDS.md
- mcp.json
- .vscode/mcp.json
- .vscode/settings.json
- src/main/java/com/orangehrm/base/BaseTest.java
- src/main/java/com/orangehrm/config/FrameworkConfig.java
- src/main/java/com/orangehrm/factory/PlaywrightFactory.java
- src/main/java/com/orangehrm/pages/BasePage.java
- src/main/java/com/orangehrm/pages/LoginPage.java
- src/main/java/com/orangehrm/pages/DashboardPage.java
- src/main/java/com/orangehrm/pages/PimPage.java
- src/main/java/com/orangehrm/pages/EmployeeProfilePage.java
- src/main/java/com/orangehrm/reporting/ExtentManager.java
- src/main/java/com/orangehrm/reporting/ExtentTestManager.java
- src/main/java/com/orangehrm/utils/LocatorRepository.java
- src/main/java/com/orangehrm/utils/TestDataReader.java
- src/main/java/com/orangehrm/utils/Waits.java
- src/main/java/com/orangehrm/utils/RetryAnalyzer.java
- src/test/java/com/orangehrm/listeners/TestListener.java
- src/test/java/com/orangehrm/tests/AuthenticationTests.java
- src/test/java/com/orangehrm/tests/PimTests.java
- src/test/resources/config/config.properties
- src/test/resources/locators/login.properties
- src/test/resources/locators/dashboard.properties
- src/test/resources/locators/pim.properties
- src/test/resources/testdata/loginData.json
- src/test/resources/testdata/pimData.json

COMMANDS.md requirements:
Add commented CLI commands for:
- default test run
- clean test run
- headed mode
- headless mode
- slow motion examples
- browser-specific runs
- multi-browser shell loops
- TestNG group runs
- class-level runs
- method-level runs
- trace generation
- trace viewer
- Extent report open commands
- runtime config overrides
- Playwright browser install commands
- cleanup commands

Quality rules:
- Keep code clean, maintainable, and reusable.
- Use page objects for UI workflows.
- Keep tests readable and business-focused.
- Keep locators and test data external.
- Add comments only where useful.
- Do not use Thread.sleep().
- Avoid monolithic test code.
- Avoid hardcoded test data in test methods.
- Ensure generated files are complete, not snippets.

Validation:
1. Install missing JDK/Maven if required, with user approval.
2. Run:
   mvn test
3. Fix compile/runtime failures.
4. Confirm:
   - build succeeds
   - Extent report is generated
   - step-level logs appear in reports/extent-report.html
5. Provide commands to run headed tests and open reports.

Optional GitHub publish:
If the user provides a GitHub repository URL, initialize git if needed, commit the complete project, add the remote, and push to main. Do not push generated artifacts.
```

## Would This Prompt Make The Project Faster?

Yes, somewhat.

A prompt like this would reduce discovery time because it already says:

- exact architecture
- exact files
- exact dependencies
- exact scenarios
- exact reporting behavior
- exact command docs
- exact validation steps

It would not remove all implementation time, because the agent still has to:

- write the files
- resolve dependency issues
- run Maven
- debug real OrangeHRM UI timing
- fix selectors and assertions
- validate reports
- optionally push to GitHub

The biggest speedup would be avoiding back-and-forth clarification. The real test execution and debugging would still take time, especially because live UI tests depend on network speed, browser downloads, and OrangeHRM demo site responsiveness.

Expected impact:

- First implementation: faster
- Fewer missed requirements: yes
- Browser/test runtime: mostly unchanged
- Debugging flaky UI behavior: still needed
- Final quality: better, because the acceptance criteria are explicit

Best use:

Use this prompt with Codex for project creation.
