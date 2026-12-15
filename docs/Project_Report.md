# Project Report: CURA Healthcare Service Test Automation

**Intern Name:** Satyendra Vishwakarma (`SB20230570714`)  
**Virtual Internship:** Software Test Automation Virtual Internship Program (`SPS_APL_20230665571`)  
**Guided Project ID:** `706033`  
**Target Application:** [CURA Healthcare Service](https://katalon-demo-cura.herokuapp.com/)  
**Repository:** [SI-GuidedProject-706033-1704994713](https://github.com/smartinternz02/SI-GuidedProject-706033-1704994713)

---

## 1. Problem Understanding
Healthcare appointment portals require reliable, repeatable end-to-end validation so patients can log in, choose facilities, pick healthcare programs, book appointments, and review visit history without UI regressions across browsers. Manual regression testing across every release is slow and error-prone. This project automates the full CURA Healthcare Service workflow using **Katalon Studio**, **Git**, **Jenkins**, and **TestCloud** cross-browser execution.

## 2. Test Case Preparation
Ten structured test scenarios were designed in `docs/Test_Cases.csv` covering:
- Positive & negative authentication (`TC01_Login_Valid`, `TC02_Login_Invalid`)
- Interactive control & button validation (`TC03_Book_Appointment_Button_Validation`)
- End-to-end appointment booking & confirmation (`TC03_Book_Appointment_Button_Validation`)
- Sidebar menu navigation, appointment history check, and logout (`TC04_Verify_History_And_Logout`)
- Cross-browser verification (`TSC_CrossBrowser_TestCloud`)

## 3. Object Repository & Locator Verification
All selectors in `Object Repository/CURA/*.rs` were verified directly against the live CURA Healthcare DOM, including:
- `#btn-make-appointment`, `#txt-username`, `#txt-password`, `#btn-login`
- `#combo_facility`, `#chk_hospotal_readmission`, `#radio_program_medicare`, `#radio_program_medicaid`, `#radio_program_none`
- `#txt_visit_date`, `#txt_comment`, `#btn-book-appointment`
- `#summary`, `#menu-toggle`, `#history`

## 4. Handling & Validating Buttons
A reusable custom keyword class `Keywords/cura/ButtonValidator.groovy` enforces pre-click checks (`waitForElementVisible`, `verifyElementVisible`, `verifyElementClickable`) and post-selection verification (`verifyElementChecked`) for buttons, checkboxes, and radio controls.

## 5. Test Listeners
`Test Listeners/CURATestListener.groovy` hooks into `@BeforeTestSuite`, `@BeforeTestCase`, `@AfterTestCase`, and `@AfterTestSuite` to:
- Log suite and test case execution lifecycle events
- Tally passed and failed test cases with total execution duration
- Automatically capture failure screenshots (`Reports/failure_*.png`) on errors

## 6. Integration of Katalon + Git + Jenkins
The declarative `Jenkinsfile` automates CI execution:
1. Checks out the repository from Git (`checkout scm`)
2. Invokes Katalon Runtime Engine (`katalonc`) using the `KATALON_API_KEY` Jenkins credential against `Test Suites/TSC_CrossBrowser_TestCloud`
3. Publishes JUnit XML results and archives HTML/CSV reports under `Reports/`

## 7. Cross-Browser Testing Using TestCloud
`Test Suites/TSC_CrossBrowser_TestCloud.ts` executes `Test Suites/TS_CURA_Regression` in parallel across **Chrome**, **Firefox**, and **Edge Chromium** (`maxConcurrentInstances = 3`), ensuring consistent rendering and control behavior across browsers.

## 8. Report Generation & Developer Notification
- Katalon generates HTML, CSV, and JUnit XML reports in `Reports/`.
- The `post { always { emailext(...) } }` block in `Jenkinsfile` automatically emails build status, Jenkins build URL, and attached HTML/CSV reports to the development team (`${DEFAULT_RECIPIENTS}`).
