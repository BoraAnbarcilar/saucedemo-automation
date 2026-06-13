# SauceDemo UI Automation Framework

![CI](https://github.com/BoraAnbarcilar/saucedemo-automation/actions/workflows/ci.yml/badge.svg)
![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.43-green)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-brightgreen)

A BDD-driven UI test automation framework for [SauceDemo](https://www.saucedemo.com/), built with Java, Selenium, and Cucumber. It demonstrates a clean Page Object architecture, thread-safe driver management, explicit-wait reliability, data-driven scenarios, Allure reporting, and a GitHub Actions CI pipeline that runs the suite headlessly on every push.

---

## Tech Stack

| Tool | Purpose |
|------|---------|
| **Java 21** | Programming language |
| **Maven** | Build & dependency management (with Maven Wrapper) |
| **Selenium 4.43** | Browser automation (Selenium Manager handles drivers) |
| **Cucumber 7 (BDD)** | Gherkin feature files & step definitions |
| **TestNG** | Test runner (via `cucumber-testng`) |
| **Allure** | Test reporting with failure screenshots |
| **GitHub Actions** | Continuous Integration |

---

## Test Coverage

The suite automates the core SauceDemo user journeys:

- **Authentication** – successful login and negative cases with error-message validation
- **Product sorting** – verifies items are correctly ordered by name (A–Z, Z–A) and price (low–high, high–low)
- **Cart operations** – add/remove products, cart-badge count validation, badge appearance/disappearance
- **End-to-end checkout** – full flow from cart through customer info to order completion
- **Social links** – opens external links in new tabs and validates the target page

---

## Key Design Decisions

These are the architectural choices that make the framework maintainable and reliable:

- **Page Object Model with a shared `BasePage`** – common driver, wait, and interaction helpers (`click`, `sendKeys`, `getText`, `clickBy`, `isDisappeared`) live in one place, so page classes stay short and DRY.
- **Thread-safe driver** – the `Driver` class uses a `ThreadLocal<WebDriver>` singleton, keeping the framework ready for parallel execution.
- **Explicit waits only** – no `Thread.sleep` anywhere; every interaction waits on an `ExpectedCondition`, eliminating flaky timing issues. Implicit waits are intentionally not mixed in.
- **Separation of concerns** – page objects return state (booleans, lists, text); assertions live in the step definitions.
- **Data-driven testing** – `Scenario Outline` + `Examples` drive repeated scenarios from a single template.
- **Externalized configuration** – browser and base URL are read from `configuration.properties` on the classpath.
- **Headless toggle** – a single `-Dheadless=true` switch runs the suite invisibly (used by CI) without touching the code.
- **Failure screenshots** – an `@After` hook attaches a screenshot to the Allure report whenever a scenario fails.

---

## Project Structure

```
saucedemo-automation/
├── .github/workflows/ci.yml          # GitHub Actions pipeline
├── .mvn/wrapper/                      # Maven Wrapper (no Maven install required)
├── src/test/
│   ├── java/com/saucedemo/
│   │   ├── pages/                     # BasePage, LoginPage, InventoryPage, CartPage
│   │   ├── runners/                   # Cucumber + TestNG runner
│   │   ├── step_definitions/          # StepDefinitions, Hooks
│   │   └── utilities/                 # Driver, ConfigurationReader
│   └── resources/
│       ├── features/                  # Login.feature, Inventory.feature, Cart.feature
│       └── configuration.properties   # browser & url
├── mvnw / mvnw.cmd                    # Maven Wrapper scripts
├── pom.xml
└── README.md
```

---

## Prerequisites

- **JDK 21**
- **Google Chrome** installed (the default browser; Selenium Manager downloads the matching driver automatically)
- Maven is **not** required — the project ships with the Maven Wrapper

---

## Getting Started

Clone the repository:

```bash
git clone https://github.com/BoraAnbarcilar/saucedemo-automation.git
cd saucedemo-automation
```

### Run the tests

**Visible (headed) mode** – watch the browser as it runs:

```bash
# macOS / Linux
./mvnw clean test

# Windows (PowerShell)
.\mvnw.cmd clean test
```

**Headless mode** – faster, no browser window (the mode CI uses):

```bash
./mvnw clean test -Dheadless=true
```

> The first run downloads Maven (via the wrapper) and the matching ChromeDriver, so it takes a little longer. Subsequent runs are quick.

### Configuration

The base URL and browser are set in `src/test/resources/configuration.properties`:

```properties
url=https://www.saucedemo.com/
browser=chrome
```

**Chrome** is the fully supported, CI-validated browser, with dedicated options for headless execution and popup suppression. **Firefox and Edge** are included experimentally — the driver branches exist so the framework can grow, but they are not yet configured for headless mode and are not covered by CI. Chrome is recommended for reliable runs.

---

## Allure Report

After a test run, generate and open the report:

```bash
./mvnw allure:serve
```

This builds the report from `target/allure-results` and opens it in your browser. Failed scenarios include an attached screenshot.

---

## Continuous Integration

Every push and pull request to `main` triggers the GitHub Actions workflow (`.github/workflows/ci.yml`), which:

1. Checks out the code and sets up JDK 21
2. Runs the full suite headlessly (`mvn clean test -Dheadless=true`)
3. Uploads the Allure results as a downloadable build artifact

The CI status badge at the top of this README reflects the latest run.

---

## Author

**Bora Anbarcılar**

- GitHub: [@BoraAnbarcilar](https://github.com/BoraAnbarcilar)
- LinkedIn: [bora-anbarcilar](https://www.linkedin.com/in/bora-anbarcılar)
