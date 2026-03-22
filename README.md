# 🚀 Xsolla - Automation Framework

## 📌 Overview

This project is a **Selenium-based test automation framework** designed to validate the **Join Xsolla Community** workflow on the Xsolla platform.

## 🧰 Tech Stack

* Language: Java
* Automation Tool: Selenium WebDriver
* Test Framework: TestNG
* Build Tool: Maven
* Design Pattern: Page Object Model (POM)
* Config Management: Owner Library
* Browser Management: WebDriverManager

---

## 🏗️ Framework Architecture

```
src
├── main/java/com/qa/config
│   ├── Base.java
│   ├── EnvironmentConfig.java
│
├── main/java/com/qa/pages
│   ├── JoinXsollaCommunity.java
│
├── test/java/com/qa/tests
│   ├── JoinXsollaCommunityTest.java
│
├── test/resources
│   ├── EnvironmentConfig.properties
```

---

## ⚙️ Key Features

* ✅ Page Object Model (POM) design
* ✅ Environment-based configuration
* ✅ Cross-browser ready structure
* ✅ Headless execution support
* ✅ Explicit waits for stability
* ✅ Clean separation of test logic and UI elements

---

## 🧪 Test Scenarios Covered

* ✔️ Verify page loads successfully
* ✔️ Valid form submission
* ✔️ Invalid email validation
* ✔️ Empty form submission validation

---

## ▶️ How to Run Tests

### Prerequisites

* Java 11 or higher
* Maven installed
* Chrome browser installed

### Run via Terminal

```
mvn clean test
```

### Run via IntelliJ

Right-click on test class → **Run**

---

## 👨‍💻 Author

Senior QA Automation Engineer with 8+ years of experience in:

* UI & API Automation
* Healthcare Interoperability (HL7 FHIR)
* Accessibility (WCAG)
* Security Testing

---
