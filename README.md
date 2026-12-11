# SauceDemo – Selenium Java Test Automation Framework

![UI Tests](../../actions/workflows/ui-tests.yml/badge.svg)

An end-to-end UI test automation framework for the demo e-commerce site **[saucedemo.com](https://www.saucedemo.com)**, built with **Selenium WebDriver, Java, TestNG and Maven** using the **Page Object Model**.

It covers the main user journeys of an online store (login, product listing, sorting, cart and checkout) and is designed the way a real project framework should be: reusable, data-driven, parallel and CI-ready.

---

## Tech Stack

| Area | Tool |
|---|---|
| Language | Java 21 |
| Browser automation | Selenium WebDriver 4 (Selenium Manager – no driver downloads) |
| Test runner | TestNG (groups, DataProviders, parallel execution, listeners) |
| Build | Maven |
| Reporting | ExtentReports 5 – HTML report with screenshots on failure |
| Logging | SLF4J + Logback |
| CI/CD | GitHub Actions (on push, pull request and nightly schedule) |

## Framework Features

- **Page Object Model** – one class per page, locators kept out of tests
- **Explicit waits only** – no `Thread.sleep()`, stable runs
- **Data-driven tests** with TestNG `@DataProvider` (negative login, form validation)
- **Parallel execution** – thread-safe `ThreadLocal` WebDriver
- **Cross-browser** – Chrome, Firefox, Edge; headed or headless
- **Config-driven** – `config.properties`, overridable from the command line
- **Smoke and Regression suites** via TestNG groups
- **Extent HTML report** with test steps, categories and failure screenshots
- **CI pipeline** – runs on every push and uploads the report as an artifact

## Project Structure

```
src/test/java/com/qa/saucedemo
├── base/        BaseTest            – browser setup/teardown per test
├── config/      ConfigReader        – properties + -D overrides
├── driver/      DriverFactory       – ThreadLocal WebDriver, browser options
├── pages/       BasePage, LoginPage, InventoryPage, ProductDetailsPage,
│                CartPage, CheckoutInfoPage, CheckoutOverviewPage, CheckoutCompletePage
├── listeners/   TestListener        – Extent logging + screenshot on failure
├── reports/     ExtentManager
├── utils/       ScreenshotUtil
└── tests/       LoginTests, InventoryTests, CartTests, CheckoutTests
src/test/resources/config.properties
testng.xml   – full regression suite (parallel)
smoke.xml    – smoke suite
```

## Test Coverage (22 test executions)

| ID | Scenario | Suite |
|---|---|---|
| TC_LOGIN_01 | Valid login lands on Products page | Smoke |
| TC_LOGIN_02 | Locked-out user is blocked with error | Regression |
| TC_LOGIN_03 | Negative login – 5 data sets (wrong password, unknown user, blank fields) | Regression |
| TC_LOGIN_04 | Logout ends session; direct URL access is blocked | Regression |
| TC_INV_01 | All 6 products are listed | Smoke |
| TC_INV_02/03 | Sort by price low→high / high→low | Regression |
| TC_INV_04 | Sort by name Z→A | Regression |
| TC_INV_05 | Add/remove updates cart badge and buttons | Smoke |
| TC_INV_06 | Product details match the listing | Regression |
| TC_CART_01 | Added products appear in cart | Smoke |
| TC_CART_02 | Remove item from cart | Regression |
| TC_CART_03 | Cart persists after Continue Shopping | Regression |
| TC_CHK_01 | End-to-end purchase with order confirmation | Smoke |
| TC_CHK_02 | Item total, 8% tax and grand total are calculated correctly | Regression |
| TC_CHK_03 | Checkout form validation – 3 mandatory fields | Regression |

## How to Run

Prerequisites: **JDK 21+**, **Maven 3.9+**, Chrome (or Firefox/Edge).

```bash
# Full regression (Chrome, visible browser)
mvn clean test

# Headless
mvn clean test -Dheadless=true

# Smoke suite only
mvn clean test -Dsuite=smoke.xml

# Another browser
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=firefox -Dheadless=true
```

## Report

After a run, open:

```
test-output/extent-report/TestReport.html
```

The report shows each test with its steps, pass/fail status, category and – for failures – the error and a screenshot. In GitHub Actions the report is attached to each run under **Artifacts → extent-report**.

---

*The application under test is a public demo site provided by Sauce Labs for practising test automation. The credentials used are the public demo credentials shown on its login page.*
