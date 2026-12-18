# Tricentis Demo Web Shop – Selenium Automation Testing

An automated functional testing project developed using **Java, Selenium WebDriver and TestNG** to validate the main features of the Tricentis Demo Web Shop application.

The project covers 33 test cases across 8 functional modules, including website navigation, product search, user registration, login and shopping cart operations.

## Project Overview

| Project Detail | Description |
|---|---|
| Project Name | Tricentis Demo Web Shop Automation |
| Application | Tricentis Demo Web Shop |
| Application URL | https://demowebshop.tricentis.com/ |
| Programming Language | Java |
| Automation Tool | Selenium WebDriver |
| Testing Framework | TestNG |
| Build Tool | Maven |
| Browser | Google Chrome |
| Total Test Cases | 33 |
| Modules Covered | 8 |

## Technologies Used

- **Java:** Used to develop automation test scripts.
- **Selenium WebDriver:** Used to automate browser interactions.
- **TestNG:** Used to organize, execute and manage test cases.
- **Maven:** Used for project and dependency management.
- **ChromeDriver:** Used to automate Google Chrome.

## Modules Covered

The project includes the following eight modules:

| Sr. No. | Module | Test Cases |
|---|---|---:|
| 1 | Home Page Testing | 5 |
| 2 | Search Testing | 3 |
| 3 | Product Testing | 4 |
| 4 | Registration Testing | 4 |
| 5 | Login Testing | 4 |
| 6 | Shopping Cart Testing | 5 |
| 7 | Navigation Testing | 4 |
| 8 | Contact Testing | 4 |
| | **Total** | **33** |

## Test Scenarios

The automation suite verifies:

- Website title, URL, logo and important links.
- Search functionality for existing and unavailable products.
- Product names, prices and images.
- User registration and registration confirmation.
- Login using valid and invalid credentials.
- Adding products to the cart.
- Updating product quantities.
- Removing products from the cart.
- Navigation across product categories.
- Contact form fields and button visibility.

## Project Structure

```text
Tricentis-Selenium-Automation/
│
├── src/
│   └── test/
│       └── java/
│           └── TricentisSelenium/
│               └── Tricentis/
│                   ├── ParentTest.java
│                   ├── HomePageTest.java
│                   ├── SearchTest.java
│                   ├── ProductTest.java
│                   ├── RegisterTest.java
│                   ├── LoginTest.java
│                   ├── CartTest.java
│                   ├── NavigationTest.java
│                   └── ContactTest.java
│
├── pom.xml
├── testng.xml
├── README.md
└── .gitignore
```

## Prerequisites

Before running the project, make sure you have:

1. Java Development Kit (JDK) installed.
2. Eclipse IDE or another Java IDE.
3. Google Chrome browser.
4. Maven installed or configured through Eclipse.
5. A compatible ChromeDriver setup.

## How to Run the Project

**Step 1: Clone the repository**

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

**Step 2: Open the project**

Import the downloaded project into Eclipse as an existing Maven project.

**Step 3: Configure ChromeDriver**

Make sure ChromeDriver is compatible with your installed Chrome browser.

Update the ChromeDriver path in `ParentTest.java` according to your system configuration, if using an explicit driver path.

**Step 4: Download Maven dependencies**

Right-click the project in Eclipse and select:

`Maven → Update Project`

**Step 5: Execute the test suite**

Open `testng.xml`, right-click and select:

`Run As → TestNG Suite`

The browser will launch and execute the configured test classes.

## Test Execution Results

The final combined TestNG execution produced the following results:

| Execution Status | Count |
|---|---:|
| Total Test Cases | 33 |
| Passed | 33 |
| Failed | 0 |
| Skipped | 0 |
| Pass Percentage | 100% |

**Final Result: All 33 test cases passed successfully.**

## Testing Approach

The project uses Selenium WebDriver methods such as:

- `get()` – Navigate to a webpage.
- `findElement()` – Locate web elements.
- `click()` – Perform click operations.
- `sendKeys()` – Enter data into input fields.
- `getText()` – Retrieve visible text.
- `getTitle()` – Retrieve the webpage title.
- `getCurrentUrl()` – Retrieve the current URL.
- `isDisplayed()` – Verify element visibility.
- `WebDriverWait` – Wait for specified element conditions.

TestNG annotations such as `@BeforeSuite`, `@Test` and `@AfterSuite` are used to manage browser setup, test execution and browser closure.

## Project Scope and Limitations

- Wishlist functionality is excluded from the final test suite.
- Contact form testing covers field entry and button visibility; actual enquiry submission is not included.
- Some test cases use data created by earlier test cases, such as registration and shopping cart operations.
- The test suite may require selector updates if the website interface changes.

## Conclusion

This project provided practical experience in web application automation testing using Java, Selenium WebDriver and TestNG.

It demonstrates the implementation of automated test cases, browser interaction, web element identification, explicit waits, assertions and test execution.

---

**Project:** Tricentis Demo Web Shop – Selenium Automation Testing  
**Developed using:** Java | Selenium WebDriver | TestNG | Maven
