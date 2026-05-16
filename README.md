# Playwright Java OrangeHRM Framework

Enterprise-style Playwright Java framework generated from the supplied prompt. It uses Maven, TestNG, Page Object Model, external locators and test data, config-driven execution, parallel tests, retry logic, screenshots on failure, and Extent reporting.

## Prerequisites

- JDK 17+
- Maven 3.9+
- Node.js 18+ for the Playwright MCP server
- Docker only if you want to run the official GitHub MCP server from `.vscode/mcp.json`

## Run

```bash
mvn test
```

Useful overrides:

```bash
mvn test -Dbrowser=firefox -Dheadless=false
mvn test -Dgroups=smoke
```

Reports are written to `reports/extent-report.html`. Failure screenshots are written to `screenshots/`.

## Structure

- `src/main/java/com/orangehrm/base` - Test lifecycle and inheritance base.
- `src/main/java/com/orangehrm/factory` - Playwright/browser/context/page creation.
- `src/main/java/com/orangehrm/pages` - Encapsulated Page Object Model classes.
- `src/main/java/com/orangehrm/utils` - Config, locators, data providers, waits, retry.
- `src/main/java/com/orangehrm/reporting` - Extent report manager.
- `src/test/java/com/orangehrm/tests` - Scenario 1 Authentication and Scenario 2 PIM tests.
- `src/test/resources` - External config, locators, and test data.

## MCP

Workspace MCP setup is available in `.vscode/mcp.json` and root `mcp.json`.

- Playwright MCP uses the official Microsoft package: `npx @playwright/mcp@latest`.
- GitHub MCP uses GitHub's official server image: `ghcr.io/github/github-mcp-server`.
