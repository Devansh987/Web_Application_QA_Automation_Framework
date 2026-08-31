# Swag Labs QA Automation Framework

Web UI test automation framework for [SauceDemo (Swag Labs)](https://www.saucedemo.com/) built with Java, Selenium WebDriver, TestNG, and the Page Object Model design pattern.

> This project was built as a portfolio piece for a QA Automation Intern application. It demonstrates practical test automation skills including framework design, test case development, and quality-focused thinking.

---

## 📋 Project Overview

This framework automates functional testing of the SauceDemo e-commerce web application — a purpose-built demo site by Sauce Labs that simulates an online store with login, product catalog, shopping cart, and checkout workflows.

### Why SauceDemo?
- **Purpose-built for testing** — stable, always available, no CAPTCHA/rate limits
- **Clean selectors** — provides `id` and `data-test` attributes on all elements
- **Complete workflow** — covers login → products → cart → checkout → confirmation
- **Multiple test personas** — standard, locked-out, error, and performance users

---

## 🛠 Tech Stack

| Technology | Purpose |
|---|---|
| **Java 17** | Programming language |
| **Selenium WebDriver 4.28.1** | Browser automation |
| **TestNG 7.10.2** | Test framework (annotations, assertions, grouping) |
| **Maven** | Build tool and dependency management |
| **Page Object Model** | Design pattern for maintainable test code |
| **ExtentReports 5.1.2** | HTML test reporting with screenshots |
| **Git/GitHub** | Version control |

---

## 🏗 Architecture

```
src/
├── main/java/com/swaglabs/automation/
│   ├── base/
│   │   └── BasePage.java              # Abstract parent for all page objects
│   ├── config/
│   │   └── ConfigReader.java          # Loads configuration from properties file
│   ├── pages/
│   │   ├── LoginPage.java             # Login page interactions
│   │   ├── InventoryPage.java         # Product catalog interactions
│   │   ├── CartPage.java              # Shopping cart interactions
│   │   ├── CheckoutStepOnePage.java   # Checkout information form
│   │   ├── CheckoutStepTwoPage.java   # Checkout overview/summary
│   │   ├── CheckoutCompletePage.java  # Order confirmation
│   │   └── components/
│   │       └── HeaderComponent.java   # Reusable header/sidebar menu
│   └── utils/
│       ├── DriverFactory.java         # WebDriver initialization (ThreadLocal)
│       ├── ScreenshotUtil.java        # Failure screenshot capture
│       └── WaitUtil.java              # Explicit wait helpers
│
└── test/java/com/swaglabs/automation/
    ├── base/
    │   └── BaseTest.java              # Test setup/teardown (@Before/@After)
    ├── listeners/
    │   └── TestListener.java          # ExtentReports integration + screenshots
    └── tests/
        ├── LoginTest.java             # 9 login scenarios
        ├── InventoryTest.java         # 10 product/sort/cart tests
        ├── CartTest.java              # 6 cart operation tests
        ├── CheckoutTest.java          # 8 checkout/validation tests
        └── EndToEndTest.java          # 2 full workflow tests
```

### Key Design Decisions

| Component | Responsibility |
|---|---|
| **BasePage** | Shared wait/click/type methods — eliminates duplication across pages |
| **DriverFactory** | ThreadLocal WebDriver — enables future parallel execution |
| **ConfigReader** | Externalized config — no hardcoded URLs, credentials, or timeouts |
| **TestListener** | Automated screenshots on failure + ExtentReports logging |
| **BaseTest** | Consistent browser setup/teardown for every test |

---

## 🧪 Test Scenarios

### Login Tests (LoginTest.java)

| Test ID | Scenario | Type | Expected Result |
|---|---|---|---|
| LT-01 | Valid login (standard_user) | Smoke, Positive | Redirects to inventory page |
| LT-02 | Locked out user | Negative | "locked out" error message |
| LT-03 | Invalid password | Negative | "do not match" error message |
| LT-04 | Invalid username | Negative | "do not match" error message |
| LT-05 | Empty username | Validation | "Username is required" error |
| LT-06 | Empty password | Validation | "Password is required" error |
| LT-07 | Both fields empty | Validation | "Username is required" error |
| LT-08 | Login redirects to inventory | Smoke, Positive | URL contains "inventory.html", title is "Products" |
| LT-09 | Error message is displayed | Regression | Error element is visible after invalid input |

### Inventory Tests (InventoryTest.java)

| Test ID | Scenario | Type | Expected Result |
|---|---|---|---|
| IT-01 | All 6 products displayed | Smoke, Positive | Product count equals 6 |
| IT-02 | Product names visible | Positive | All names are non-blank |
| IT-03 | Product prices visible | Positive | All prices start with "$" |
| IT-04 | Sort A-Z | Positive | Names in alphabetical order |
| IT-05 | Sort Z-A | Positive | Names in reverse alphabetical order |
| IT-06 | Sort Price Low→High | Positive | Prices in ascending order |
| IT-07 | Sort Price High→Low | Positive | Prices in descending order |
| IT-08 | Add single item to cart | Smoke, Positive | Cart badge shows "1" |
| IT-09 | Add multiple items to cart | Positive | Cart badge updates correctly |
| IT-10 | Remove item from inventory | Negative | Cart badge returns to 0 |

### Cart Tests (CartTest.java)

| Test ID | Scenario | Type | Expected Result |
|---|---|---|---|
| CT-01 | Item appears in cart | Smoke, Positive | Added item name is in cart |
| CT-02 | Multiple items in cart | Positive | Cart shows correct count |
| CT-03 | Remove item from cart | Positive | Cart becomes empty |
| CT-04 | Continue shopping button | Positive | Returns to inventory page |
| CT-05 | Cart persists across navigation | Regression | Item still in cart after navigation |
| CT-06 | Empty cart has no items | Boundary | Cart shows no items |

### Checkout Tests (CheckoutTest.java)

| Test ID | Scenario | Type | Expected Result |
|---|---|---|---|
| CO-01 | Complete checkout | Smoke, Positive | "Thank you for your order!" confirmation |
| CO-02 | Empty first name | Validation | "First Name is required" error |
| CO-03 | Empty last name | Validation | "Last Name is required" error |
| CO-04 | Empty postal code | Validation | "Postal Code is required" error |
| CO-05 | All fields empty | Validation | "First Name is required" error |
| CO-06 | Order total calculation | Positive | Subtotal + Tax = Total |
| CO-07 | Cancel checkout | Positive | Returns to cart |
| CO-08 | Cancel overview | Positive | Returns to inventory |

### End-to-End Tests (EndToEndTest.java)

| Test ID | Scenario | Type | Expected Result |
|---|---|---|---|
| E2E-01 | Complete purchase flow | Smoke, E2E | Login → Cart → Checkout → Confirmation → Home |
| E2E-02 | Add and remove from cart | Regression | Add → Remove → Empty → Back to inventory |

**Total: 35 test cases** across 5 test classes.

---

## ⚙️ Setup

### Prerequisites

1. **Java 17** — [Download JDK 17](https://adoptium.net/)
2. **Maven 3.8+** — [Download Maven](https://maven.apache.org/download.cgi)
3. **Google Chrome** — latest stable version
4. **Git** — [Download Git](https://git-scm.com/)

> **Note:** ChromeDriver is managed automatically by Selenium Manager (built into Selenium 4.x). No manual driver download is needed.

### Installation

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/swag-labs-automation.git
cd swag-labs-automation

# Verify Java and Maven
java -version    # Should show Java 17+
mvn -version     # Should show Maven 3.8+
```

### Configuration

Test configuration is in `src/test/resources/config.properties`:

```properties
browser=chrome
baseUrl=https://www.saucedemo.com/
timeout=10
screenshotPath=screenshots/
reportPath=reports/

# Demo credentials (publicly displayed on saucedemo.com login page)
standardUser=standard_user
lockedOutUser=locked_out_user
password=secret_sauce
```

---

## ▶️ Running Tests

### Run all tests (regression suite)
```bash
mvn clean test
```

### Run smoke tests only
```bash
mvn clean test "-DsuiteXmlFile=testng-smoke.xml"
```

### Run with a custom suite file
```bash
mvn clean test "-DsuiteXmlFile=testng.xml"
```

---

## 📊 Reports

### HTML Report
After test execution, an ExtentReports HTML report is generated at:
```
reports/TestReport.html
```

The report includes:
- Test name and status (Pass/Fail/Skip)
- Execution time
- Failure reason and stack trace
- Screenshots for failed tests
- Test grouping by category (smoke/regression)

### Screenshots
Failed test screenshots are saved to:
```
screenshots/
```
Filename format: `testMethodName_yyyy-MM-dd_HH-mm-ss.png`

---

## 🎓 QA Concepts Demonstrated

| Concept | How It's Demonstrated |
|---|---|
| **Functional Testing** | Tests verify login, product catalog, cart, and checkout work correctly |
| **Positive Testing** | Valid login, successful checkout, correct sorting, proper navigation |
| **Negative Testing** | Invalid credentials, locked-out user, wrong passwords |
| **Boundary Testing** | Empty cart, all products added, single vs. multiple items |
| **Validation Testing** | Empty form fields, required field errors, input validation messages |
| **Regression Testing** | Full test suite covers all critical paths — run after changes |
| **Smoke Testing** | Subset of critical tests verifying core functionality works |
| **Page Object Model** | Separate page classes encapsulate locators and actions |
| **Explicit Waits** | WebDriverWait used everywhere — no Thread.sleep |
| **Assertions** | TestNG Assert with descriptive failure messages |
| **Test Reporting** | ExtentReports HTML with screenshots on failure |
| **Defect-Oriented Thinking** | Tests verify error messages, edge cases, and validation behavior |

---

## 🔮 Future Improvements

- **CI/CD Integration** — GitHub Actions workflow for automated test execution on push/PR
- **Cross-Browser Testing** — Add Firefox and Edge support via DriverFactory configuration
- **Parallel Execution** — Leverage ThreadLocal design for concurrent test runs
- **Data-Driven Testing** — TestNG DataProviders with external CSV/JSON test data
- **API Testing** — REST Assured integration for backend validation
- **Dockerized Execution** — Selenium Grid with Docker for consistent environments
- **Visual Regression** — Screenshot comparison testing for UI consistency

> **Note:** These are planned improvements. Only features actually implemented in the codebase are listed in the Tech Stack section.

---

## 📁 Project Structure Files

| File | Purpose |
|---|---|
| `pom.xml` | Maven project configuration and dependencies |
| `testng.xml` | Full regression test suite definition |
| `testng-smoke.xml` | Smoke test suite (critical path only) |
| `.gitignore` | Excludes build artifacts, IDE files, reports |
| `config.properties` | Externalized test configuration |

---

## 📝 License

This project is for educational and portfolio purposes.
