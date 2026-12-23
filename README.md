# SauceDemo – Functional Testing

## Project Overview

This project focuses on manual and automated functional testing of the [SauceDemo](https://www.saucedemo.com/) web application.

The purpose of the project is to verify the functionality of the application, identify defects, document test results, and automate selected test cases using Selenium WebDriver.

## Tools and Technologies

- Java
- Selenium WebDriver
- TestNG
- Maven
- IntelliJ IDEA
- Microsoft Excel
- Git and GitHub

## Testing Scope

### Manual Testing

- Test Scenarios
- Test Cases
- Test Runs
- Bug Reports

### Automation Testing

- User Login
- Product Inventory
- Product Sorting
- Shopping Cart
- Checkout Process

## Project Statistics

- 45 manual test cases
- 45 test runs
- 10 bug reports

## Bug Reporting

Identified defects are documented with descriptions, expected and actual results, severity, priority, repro rate and supporting screenshots.

## Project Structure

- `SauceDemo_Manual_Testing` – manual testing documentation and bug report screenshots
- `SauceDemo-FunctionalityTesting` – automated Selenium test scripts

## How to Run the Tests

Requirements: JDK 27, Maven and Firefox.

Open the `SauceDemo-FunctionalityTesting` folder and run:

```bash
mvn clean test
```

Some tests may fail because certain SauceDemo accounts contain intentional defects.
