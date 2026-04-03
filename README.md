# AAA Life — SDET Technical Assessment

This project contains a hybrid **API + UI automation framework** built using modern Java automation tools.

## Overview

The goal of this project is to demonstrate:

- API automation with validation and schema checks
- UI automation with a clear happy-path smoke test
- Clean, maintainable, and scalable structure
- Practical test coverage within limited time

## Tech Stack

- Java 21
- Maven
- TestNG
- Selenium WebDriver
- WebDriverManager
- Rest Assured
- JSON Schema Validator

## Key Features

### UI Automation
- SauceDemo login test
- Happy-path smoke test:
  - Login with valid user
  - Navigate to inventory page
  - Verify successful login

### API Automation
- Restful Booker API tests
- CRUD coverage:
  - Create booking
  - Get booking
  - Update booking
  - Negative scenarios
- JSON schema validation

### Utilities
- Driver management
- Config reader
- API utilities
- JSON parsing helpers

## Project Structure

```
AAALifeAssessment/
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── pages/
│       │   ├── tests/
│       │   └── utilities/
│       │
│       └── resources/
│           ├── apischemas/
│           ├── configurations/
│           └── testdata/
│
├── target/
│   ├── screenshots/
│   ├── surefire-reports/
│
├── pom.xml
├── testng.xml
├── README.md
├── DECISION_LOG.md
└── .gitignore
```

## Setup Instructions

### Prerequisites

- Java 21 installed
- Maven installed
- Chrome browser

### Install dependencies

```bash
mvn clean install
```

### Run tests

```bash
mvn test
```

Or run specific suite:

```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Local run output:

- Open target/surefire-reports/index.html file in browser to see latest run report
