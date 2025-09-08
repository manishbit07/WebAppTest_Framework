# Web Application Test Automation Framework

## 📌 Overview
This repository contains a **UI automation framework** for web application testing.  
It is designed to support scalable and maintainable automated tests for web applications using **Selenium WebDriver**, **TestNG**, **Maven**, and **Extent Reports**.

The framework follows a modular design with clear separation of **tests, page objects, utilities, and configuration**.


## 📂 Project Structure
```
WebAppTest_Framework/
│── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.example.framework/     # Core framework classes
│   │   │       ├── base/                  # Base classes (WebDriver setup, hooks)
│   │   │       ├── pages/                 # Page Object Model (POM) classes
│   │   │       ├── utils/                 # Utilities (config reader, logger, waits)
│   │   └── resources/                     # Config files, locators, drivers
│   │
│   ├── test/
│   │   ├── java/
│   │   │   └── com.example.tests/         # Test classes using TestNG
│   │   └── resources/                     # Test data, TestNG XML suites
│
├── pom.xml                                # Maven dependencies & plugins
├── testng.xml                             # TestNG suite runner
├── README.md                              # Documentation (this file)
└── reports/                               # Generated Extent Reports & screenshots
```

---

## ⚙️ Features
- **Page Object Model (POM)** for maintainable test design.  
- **TestNG** for test execution and reporting.  
- **Extent Reports** for rich HTML reporting with screenshots on failures.  
- **Config-driven execution** (browser, environment, base URLs configurable).  
- **Reusable utilities** for waits, logging, and validations.  
- **Cross-browser support** (Chrome, Firefox, Edge).  

---

## ▶️ How to Run Tests
1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/WebAppTest_Framework.git
   cd WebAppTest_Framework
   ```
2. Install dependencies:
   ```bash
   mvn clean install
   ```
3. Run tests with TestNG:
   ```bash
   mvn test
   ```
4. View reports:
   - Navigate to `reports/` folder and open the generated **Extent Report** in your browser.

---

## 📈 Example Test Flow
1. Launch browser (configurable via `config.properties`).  
2. Navigate to the web application.  
3. Perform actions using Page Object classes.  
4. Validate UI elements and business rules.  
5. Generate detailed execution reports.  

---

## ✅ Next Steps
- Add CI/CD integration (Jenkins, GitHub Actions).  
- Extend test coverage with more scenarios.  
- Add parallel test execution for faster runs.  
