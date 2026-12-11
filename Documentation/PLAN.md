# Web Automation Graduation Project - Plan

**Website under test:** https://awesomeqa.com
**Tech stack:** Java 17, Selenium WebDriver, TestNG, Maven, Extent Reports, Page Object Model (POM)

---

## 1. Project Goals
1. Automate the 12 test cases listed in the requirements.
2. Design and automate 20 additional test cases.
3. Generate an Extent Report for the test execution.

---

## 2. Phases & Timeline

| Phase | Description | Duration |
|-------|-------------|----------|
| 1 | Environment setup | Day 1 |
| 2 | Framework building | Day 2 |
| 3 | Automate the 12 required test cases | Day 3 - 6 |
| 4 | Design and automate 20 additional test cases | Day 7 - 9 |
| 5 | Reporting, cleanup and delivery | Day 10 |

---

## 3. Phase 1 - Environment Setup
- [ ] Install JDK 17
- [ ] Install IntelliJ IDEA Community Edition
- [ ] Install Git and Google Chrome
- [ ] Clone the repository: `git clone https://github.com/sasawaheed5-dot/Giants.git`
- [ ] Create a Maven project inside the cloned folder
- [ ] Add dependencies to `pom.xml`: Selenium, TestNG, WebDriverManager, ExtentReports

---

## 4. Phase 2 - Framework Building
- [ ] `BaseTest` - opens the browser before each test and closes it after
- [ ] Page Object classes (one class per page: Home, Register, Login, Forgot Password, Search, Category, Wishlist, Compare, Cart, Checkout)
- [ ] Utilities: explicit waits, random data generator (emails), test data reader (Properties / JSON)
- [ ] Extent Report listener (HTML report + screenshot on failure)
- [ ] `testng.xml` to control which tests run

### Planned Structure
```
Giants/
├── pom.xml
├── README.md
├── PLAN.md
├── testng.xml
├── docs/
├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   └── utils/
│   └── test/java/tests/
└── reports/
```

---

## 5. Phase 3 - Required Test Cases (12)

| # | Test Case | Difficulty | Status |
|---|-----------|------------|--------|
| 1 | Registration (Positive & Negative) | Easy | ⬜ |
| 2 | Login (Positive & Negative) | Easy | ⬜ |
| 3 | Forgot Password | Easy | ⬜ |
| 4 | Logged users can search for any product | Easy | ⬜ |
| 5 | Logged users can switch between currencies (USD / Euro) | Easy | ⬜ |
| 6 | Select Main and Sub Categories randomly | Medium | ⬜ |
| 7 | Hover Main and Sub Categories randomly | Medium | ⬜ |
| 8 | Logged users can select different categories | Medium | ⬜ |
| 9 | Add items to Wishlist | Medium | ⬜ |
| 10 | Add items to Compare List | Medium | ⬜ |
| 11 | Add items to the Shopping Cart | Medium | ⬜ |
| 12 | Create an order with a successful payment | Hard | ⬜ |

---

## 6. Phase 4 - Additional Test Cases (20)

| # | Test Case | Status |
|---|-----------|--------|
| 13 | Register with an already existing email | ⬜ |
| 14 | Register with mismatched passwords | ⬜ |
| 15 | Register with empty required fields | ⬜ |
| 16 | Login with a wrong password | ⬜ |
| 17 | Login with an unregistered email | ⬜ |
| 18 | Logout | ⬜ |
| 19 | Change account password | ⬜ |
| 20 | Edit account information | ⬜ |
| 21 | Search with a non-existing keyword | ⬜ |
| 22 | Sort products by price | ⬜ |
| 23 | Sort products by name | ⬜ |
| 24 | Remove an item from the cart | ⬜ |
| 25 | Update item quantity in the cart | ⬜ |
| 26 | Remove an item from the wishlist | ⬜ |
| 27 | Compare two products | ⬜ |
| 28 | Apply a coupon code | ⬜ |
| 29 | Add a new address | ⬜ |
| 30 | Checkout without login | ⬜ |
| 31 | Verify order appears in order history | ⬜ |
| 32 | Contact Us form submission | ⬜ |

> Each additional test case will be documented with: **ID, Title, Preconditions, Steps, Expected Result**.

---

## 7. Phase 5 - Reporting & Delivery
- [ ] Run the full suite: `mvn test`
- [ ] Generate the Extent Report (`reports/ExtentReport.html`)
- [ ] Add report screenshots to the README
- [ ] Final cleanup of code and `.gitignore`
- [ ] Final push to GitHub

---

## 8. Git Workflow
```
write test → run → fix → commit → push
```
Example:
```bash
git add .
git commit -m "Add login tests"
git push
```

---

## 9. Best Practices
- Use Page Object Model: no locators inside test classes.
- Use explicit waits, avoid `Thread.sleep`.
- Generate unique test data for every registration.
- Keep each test independent of the others.
- Commit after every completed test case.
