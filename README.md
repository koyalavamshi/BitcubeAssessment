# 🧪 Factorial App Testing – Automation Suite

## 📌 Project Overview
This project contains manual and automated testing for a factorial calculator web application.

🔗 Application URL: http://qainterview.pythonanywhere.com

The objective is to validate functionality, input handling, UI behavior, and API interactions using **Playwright (Java)** and **TestNG**.

---

## 🛠️ Tech Stack
- Java (JDK 11+)
- Playwright for Java
- TestNG
- Maven
- Extent Reports (optional)

---

## 📁 Project Structure

BitcubeAssessment/
│
├── src/test/java/Bitcube/Tests/
│   ├── FactorialTests.java
│   ├── AdditionalTests.java
│
├── testng.xml
├── pom.xml
└── README.md

---

## ▶️ How to Run Tests

### 1. Install dependencies
mvn clean install

### 2. Run tests using TestNG
mvn test

OR  
Run `testng.xml` directly from IntelliJ IDE

---

## 🧪 Test Coverage

### ✅ Functional Test Cases
- Page load verification
- Factorial calculation (valid inputs)
- Factorial of 0
- Input validation (negative, decimal, non-numeric, empty)
- Large input handling
- UI validation (alignment, labels)
- Navigation links (About, Terms, Privacy)

---

## 🔍 Additional Automated Tests

### 1. Form Validation Styling
- Verifies behavior when submitting empty input

### 2. Factorial of 12
- Expected result: **479001600**

### 3. API Call Verification
- Validates request is triggered with correct parameters

---

## 🐞 Defects Identified

### 1. Negative Input Validation
- Application accepts negative numbers without error

### 2. Large Input Performance Issue
- Application becomes unresponsive for large values (e.g., 1000)

### 3. Arrow Button Not Functional
- Clicking arrow icon does not trigger calculation

### 4. Copyright Formatting Issue
- Displays redundant year (e.g., 2026 - 2026)

---

## 📸 Screenshots
- Screenshots captured during execution (if implemented)
- Can be found in `/screenshots` folder

---

## 📊 Test Reporting
- TestNG execution results
- Console logs for validation
- Extent Reports integration (if enabled)

---

## 💡 Key Notes
- XPath locators used as per requirement
- Tests aligned with manual test cases
- Separate classes for main and additional tests
- Proper TestNG structure with setup and teardown

---

## 👨‍💻 Author
Vamshi
