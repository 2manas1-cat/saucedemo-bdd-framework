# SauceDemo Selenium BDD Starter

This project reuses the framework setup from our Demoblaze learning project. The browser infrastructure is implemented; the login behavior is intentionally left for you to write.

## Included

- Java 25 and Maven, with the existing project's pinned library versions.
- Selenium, Cucumber 7, and TestNG integration.
- Scenario-scoped driver sharing through PicoContainer and `TestContext`.
- A fresh Chrome session per scenario, optional headless mode, and cleanup.
- Failure screenshot attachments before browser quit.
- SLF4J + Logback console/file logging.
- Cucumber HTML/JSON reports and the Allure Cucumber adapter/Maven plugin.
- Parallel scenario execution configured for up to two workers.
- A PageFactory-ready `LoginPage` and three pending step definitions.

There are no implemented application locators or login assertions yet. Pending steps deliberately prevent unfinished automation from appearing to pass.

## Open and configure

Open this exact folder in VS Code so it imports the `pom.xml` as a Maven project.

Edit `src/test/resources/config.properties`:

```properties
baseUrl=https://www.saucedemo.com/
headless=false
explicitWaitSeconds=10
```

`headless=false` shows Chrome while learning. Change it to `true` to run without a visible window. The current reader loads this file; JVM/environment overrides are not implemented.

## Your coding starting points

```text
src/test/java/com/endava/saucedemo/
├── core/        ConfigReader.java, TestContext.java
├── hooks/       Hooks.java
├── pages/       LoginPage.java        ← add @FindBy fields and page actions
├── runners/     RunCucumberTest.java
└── steps/       LoginSteps.java       ← call page actions and assert outcomes

src/test/resources/
├── config.properties
├── logback-test.xml
├── allure.properties
└── features/login.feature            ← refine/add scenarios here
```

Suggested first flow:

1. Inspect the login page and add its `@FindBy` locators to `LoginPage`.
2. Add `open()` and replace the Given step's `PendingException` with a call to it.
3. Add a login action accepting credentials as parameters and call it from When.
4. Model the products page if helpful, and assert a meaningful observable success state in Then.
5. Remove each `PendingException` only when that step actually performs its responsibility.

Create page objects inside step methods after the Before hook has started the browser. Do not create them in the step constructor using a driver that may not exist yet.

## Commands

Run from this project folder:

```powershell
# Compile the Java code without starting browser tests.
mvn test-compile

# Check feature matching without executing hooks, browser actions, or assertions.
mvn test "-Dcucumber.execution.dry-run=true"

# Run the selected scenarios. Until you implement the steps, this reports pending.
mvn test

# Generate and open Allure results after a real test run.
mvn allure:serve

# Generate saved Allure HTML output.
mvn allure:report
```

Use `mvn clean test` for a fresh real run when you do not need the old generated artifacts. Do not clean between running tests and viewing their results.

## Execution selection

The runner initially selects all feature files under `classpath:features`, with no tag filter. To run only smoke scenarios, add `tags = "@smoke"` to `@CucumberOptions`, or use the Cucumber filter property for a particular run.

The single starter scenario cannot demonstrate concurrency on its own. Additional independent scenarios/example rows can use the two configured workers. Each scenario gets a separate context and browser; avoid static drivers and shared mutable application data.

No `BaseTest` or `testng.xml` is needed for this setup. TestNG runs the Cucumber runner; Cucumber hooks manage the browser lifecycle.

## Outputs

| Location | Purpose |
| --- | --- |
| `target/logs/framework.log` | File logs |
| `target/cucumber-report.html` | Cucumber HTML report |
| `target/cucumber.json` | Cucumber JSON report |
| `target/surefire-reports` | Maven/TestNG results |
| `target/allure-results` | Raw Allure result files and attachments |
| `target/site/allure-maven` | Saved output from `mvn allure:report` |

A screenshot is attached only for failed scenarios when a driver is available. Pending starter steps are not a failure-screenshot demonstration. A dry run checks wiring only and can generate report data without executing the scenario; use a fresh real run for meaningful browser results.

For the reasoning behind these components, see [the extra setup guide](<../selenium-extra setup.md>) and [the framework structure reference](../SELENIUM_FRAMEWORK_QUICK_START.md).
