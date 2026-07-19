# Automation Anywhere Assignment

## Overview

This project automates two UI test scenarios for Automation Anywhere Community Edition using **Playwright with Java** following the **Page Object Model (POM)** design pattern.

The project is built using Maven and JUnit 5.

---

# Framework & Tools Used

- Java
- Playwright for Java
- JUnit 5
- Maven
- Eclipse IDE
- Page Object Model (POM)

---

# Project Structure

```
AutomationAnywhereAssignment
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── base
│   │   │   ├── pages
│   │   │   └── utils
│   │   └── resources
│   │
│   └── test
│       └── java
│           ├── base
│           └── tests
│
├── pom.xml
└── README.md
```

---

# Test Scenarios

## Use Case 1 – Message Box Task

This test automates the following flow:

- Log in to Automation Anywhere Community Edition
- Navigate to Automation
- Create a Task Bot
- Add a Message Box action
- Enter a message
- Save the Task Bot

### Assertions

- Login page loads successfully
- Automation page is accessible
- Task Bot creation page is displayed
- Message Box action is added successfully
- UI elements are visible before interaction
- Message text is entered successfully
- Task Bot is saved successfully

---

## Use Case 2 – User-Defined Learning Instance

This test automates the following flow:

- Log in to Automation Anywhere Community Edition
- Navigate to AI → Document Automation
- Create a Learning Instance
- Select User-Defined document type
- Add two Form Fields
- Add two Table Fields
- Configure one Field Rule
- Save the Learning Instance

### Assertions

- Learning Instance page loads successfully
- User-Defined document type is selected
- Form fields are added successfully
- Table fields are added successfully
- Field Rules section is accessible
- Rule configuration is completed
- Learning Instance is saved successfully
- Created Learning Instance is visible

---

# Prerequisites

- Java 17 or later
- Maven
- Playwright for Java
- Eclipse IDE (or any Java IDE)

---

# Installation

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project:

```bash
cd AutomationAnywhereAssignment
```

Install dependencies:

```bash
mvn clean install
```

---

# Running the Tests

Run all tests using Maven:

```bash
mvn test
```

Or run the following JUnit test classes directly from Eclipse:

- `TaskBotTest`
- `LearningInstanceTest`

---

# Notes

- This project follows the **Page Object Model (POM)** design pattern.
- Playwright assertions are used to validate UI elements and functional behavior.
- Tests are organized by use case.
- Maven is used for dependency management and test execution.
- The login URL and test credentials are currently provided directly in the test code.

---

# Author

**Sanjana K C**