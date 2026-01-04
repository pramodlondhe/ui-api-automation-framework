# UI & API Automation Framework

**Project:** `ui-api-automation-framework`  
**Purpose:** Multi-module test automation framework supporting UI and API testing with Cucumber, TestNG, Selenium, and RestAssured.  

---

## Overview

This framework is designed for enterprise-grade automation with a focus on:

- **Multi-module Maven project**: Separate domain modules (payments, forex, accounting, etc.) with shared core utilities.
- **UI + API testing**: Run end-to-end scenarios involving UI actions and API calls with shared scenario context.
- **Data-driven**: Flexible JSON/YAML-driven test data, dynamic builders, default & overridden fields.
- **Parallel execution**: Thread-safe scenario execution without static or ThreadLocal WebDriver.
- **Dependency Injection**: PicoContainer-managed scenario lifecycle, `TestContext` shared across steps, hooks, pages, and API clients.
- **Reporting**: Categorized and unified reports via Extent/Allure, including failure classification.

---

## Architecture

ui-api-automation-framework/
├── parent/ # Parent POM with versions & dependency management
├── core/ # Core framework engine
│ ├── base/ # Base classes for UI & API
│ ├── utils/ # Utilities (driver, request spec, data builders)
│ └── config/ # Configuration loader (env profiles, properties)
├── payments-tests/ # Domain module for Payments
│ ├── features/
│ ├── stepdefinitions/
│ └── runners/
├── forex-tests/ # Domain module for Forex
├── accounting-tests/ # Domain module for Accounting
└── README.md

---

## Key Features

### 1. **Multi-Module Execution**
- Each domain module contains its own:
  - Feature files
  - Step definitions
  - Runner classes
- Execute all modules with:

```bash
mvn clean test
```

Module-level execution is also supported.

### 2. UI Testing

- Selenium WebDriver with scenario-scoped context.
- Pages are injected with TestContext; no steps inherit pages.
- BaseUI manages driver creation, quitting, and default URLs for UI scenarios.

### 3. API Testing

- RestAssured-based API client with shared scenario context.
- BaseAPI manages request/response and scenario-scoped API tokens.
- Supports GET, POST, PUT, PATCH, DELETE requests.
- Dynamic query parameters and JSON payload handling.

### 4. Data-Driven Execution

- Load multiple JSON/YAML files per scenario.
- Dynamic data generation using builders.
- Scenario chooses files + identifiers.
- Functional testers can add/modify test data without touching Java code.

### 5. Thread-Safe & Parallel Execution

- Scenario-level TestContext avoids static WebDriver.
- Safe parallel execution of UI + API steps.
- Shared state is only per scenario.

### 6. Reporting & Failure Classification

- Integrated Extent/Allure reporting.
- Failures classified as:
   - Login/Auth error
   - Test data error
   - Connectivity/Environment issue
   - Assertion/Application failure
   - Reports reflect scenario context and failure category.

### 7. Dependency Injection

- PicoContainer manages scenario lifecycle.
- Scenario-scoped injection for:
- Pages
  - API clients
  - TestContext
  - Hooks
 
### Getting Started
## Prerequisites

- Java 17+
- Maven 3.8+
- Chrome/Firefox/Edge drivers (if UI testing)
- IDE: IntelliJ IDEA or Eclipse

### Configuration

- core/src/main/resources/ contains environment-specific property files:
- env-dev.properties
- env-sit.properties
```
Example env-dev.properties:
api.base.url=https://jsonplaceholder.typicode.com
ui.base.url=https://example.com
browser=chrome
```

### Running Tests

## Execute all modules:

``` mvn clean test ```

Execute a specific module:

``` mvn clean test -pl payments-tests ```

### Adding Test Data

- Place JSON/YAML files in domain-module/src/test/resources/data/.
- Use scenario data keys in feature files to load and override fields dynamically.

### Example of Feature File:

``` Feature: Posts API validation

  Scenario: Get post by ID
    Given I send a GET request to "/posts/1"
    Then the response should contain a post with ID 1
    And the response status code should be 200

  Scenario: Create a new post
    Given I have JSON payload
      """
      {
        "title": "Test Post",
        "body": "This is a sample post",
        "userId": 1
      }
      """
    When I send a POST request to "/posts"
    Then the response status code should be 201
    And the response should contain "title" equal to "Test Post"
```

### Best Practices

- Composition over inheritance: Steps do not extend pages.
- One TestContext per scenario: Avoid global state.
- Functional testers friendly: Modify data files only.
- Parallel execution ready: Avoid static fields.
- Dynamic data building: Only provide fields needed; auto-generate others.

### Dependencies

- Selenium 4.x
- RestAssured 5.x
- TestNG 7.x
- Cucumber 7.x
- Lombok
- PicoContainer 7.x
- Allure/Extent Reports
