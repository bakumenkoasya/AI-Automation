# SauceDemo Automation Project

This project is a sample UI automation suite for the [SauceDemo](https://www.saucedemo.com/) website.

## Tech Stack
- **Java 8**
- **Selenide** (Concise UI tests)
- **Firefox** (Chosen for stability and to avoid Chrome-specific popup issues)
- **JUnit 5** (Testing framework)
- **Allure Report** (Detailed reporting)
- **SLF4J + Logback** (Logging)
- **AssertJ** (Fluent assertions)

## Project Structure
- `src/main/java/com/saucedemo/pages` — **PageObject** implementation. Each class represents a specific page.
- `src/main/java/com/saucedemo/data` — **Constants and Test Data**. All URLs, credentials, and product names are centralized here.
- `src/test/java/com/saucedemo/tests` — Test classes and **BaseTest** configuration.
- `src/test/resources` — Configuration files (logging).

## Configuration Highlights
- **Browser**: Switched to **Firefox** to avoid persistent "Change password" and other Chrome-specific automation detection popups.
- **Popup Handling**: Configured `FirefoxOptions` and `unhandledPromptBehavior` to automatically handle or suppress alerts, notifications, and save-password prompts.
- **Timeouts**: Increased default Selenide timeout to 10 seconds for better stability on slower page loads.
- **Refactoring**: Eliminated hardcoded strings by moving all test data and application constants to `com.saucedemo.data.Constants`.

## Implemented Scenarios
1. Successful authorization.
2. Login failure with incorrect credentials.
3. Adding a product to the cart.
4. Verifying cart badge count.
5. Full purchase cycle (from selection to completion).

## How to Run

### Prerequisites
- JDK 8 installed.
- Maven installed.
- **Firefox** installed on the local machine.

### Execute Tests
To run all tests, use the following command:
```bash
mvn clean test
```

### Generate Allure Report
After the test run completes, execute:
```bash
mvn allure:serve
```
Or to generate a static report:
```bash
mvn allure:report
```
The report will be available at `target/site/allure-maven-plugin/index.html`.

## Logging
The project implements two levels of logging:
1. **Console Logging (SLF4J)**: Detailed information about actions (opening pages, clicks, assertions) is displayed in the console during execution.
2. **Allure Steps**: Every action within PageObjects is marked with the `@Step` annotation, providing a detailed execution flow in the Allure report.
