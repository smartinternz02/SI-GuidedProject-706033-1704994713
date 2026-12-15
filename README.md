# CURA Healthcare Service — Katalon Studio Test Automation

SmartInternz Guided Project (`706033`) for the **Software Test Automation Virtual Internship Program** (`SPS_APL_20230665571`).

## Project Structure
- `SI-GuidedProject-706033.prj` — Katalon Studio WebUI project descriptor
- `Profiles/default.glbl` — Global variables (`baseUrl`, `username`, `password`, `timeout`)
- `Object Repository/CURA/*.rs` — Verified XPath/CSS TestObjects for CURA Healthcare Service
- `Keywords/cura/ButtonValidator.groovy` — Reusable custom keywords for button, checkbox, and radio validation
- `Test Cases/` & `Scripts/` — Automated test cases (`TC01`–`TC04`)
- `Test Listeners/CURATestListener.groovy` — Suite/test lifecycle logging & automatic failure screenshots
- `Test Suites/TS_CURA_Regression.ts` — Regression suite bundling all test cases
- `Test Suites/TSC_CrossBrowser_TestCloud.ts` — Parallel cross-browser suite collection (Chrome, Firefox, Edge)
- `Jenkinsfile` — CI/CD pipeline for Git + Katalon Runtime Engine + Report Publishing + Email notification
- `docs/Test_Cases.csv` — Manual & automated test case matrix
- `docs/Project_Report.md` — Complete project report covering all 8 milestones

## Running Locally in Katalon Studio
1. Open `SI-GuidedProject-706033.prj` in **Katalon Studio**.
2. Select the `default` execution profile.
3. Run `Test Suites/TS_CURA_Regression` (single browser) or `Test Suites/TSC_CrossBrowser_TestCloud` (Chrome, Firefox, Edge).

## Running via Jenkins CI
1. Configure a `KATALON_API_KEY` secret text credential in Jenkins.
2. Create a Pipeline job pointing to this Git repository and `Jenkinsfile`.
3. Trigger the build to run the suite, archive reports, and email results to developers.
