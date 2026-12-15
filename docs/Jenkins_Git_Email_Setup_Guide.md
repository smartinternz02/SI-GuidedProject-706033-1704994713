# Jenkins, Git/GitHub & Email Report Integration Guide

This guide documents the CI/CD and developer email notification configuration implemented in `Jenkinsfile` and `Test Suites/TS_CURA_Regression.ts` for **CURA Healthcare Service (`706033`)**.

## 1. Git & GitHub Integration
- Repository: `https://github.com/Satya522/SI-GuidedProject-706033-1704994713`
- Jenkins `Checkout Source` stage uses `checkout scm` to pull the `main` branch on push or manual trigger.

## 2. Jenkins Pipeline (`Jenkinsfile`)
1. Install Jenkins (or run via Docker: `docker run -p 8080:8080 jenkins/jenkins:lts`) with **Git**, **Katalon**, **JUnit**, and **Email Extension (`emailext`)** plugins.
2. Add a Jenkins Secret Text credential with ID `KATALON_API_KEY` (Katalon Runtime Engine license/API key).
3. Create a Pipeline job pointing to `Jenkinsfile` at the repository root.
4. On build, Jenkins runs:
   - `katalonc -noSplash -runMode=console -projectPath="SI-GuidedProject-706033.prj" -testSuiteCollectionPath="Test Suites/TSC_CrossBrowser_TestCloud" -executionProfile="default"`
   - `junit` & `archiveArtifacts` for `Reports/**/*`.

## 3. Automated Email Notification to Developers
- **Katalon Suite Level (`Test Suites/TS_CURA_Regression.ts`):** `<mailRecipient>18112017satyendra@gmail.com</mailRecipient>` configures native suite report emails when SMTP is configured in Katalon Project Settings → Email.
- **Jenkins Post-Build (`Jenkinsfile`):** The `post { always { emailext(...) } }` block sends an HTML summary with build status, build URL, and attached `.html` / `.csv` execution reports (e.g., `docs/reports/20261215_210550.html`) to `${DEFAULT_RECIPIENTS}`.
