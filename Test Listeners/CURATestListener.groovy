import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Global lifecycle listener for CURA Healthcare Service regression runs.
 * Logs start/end timestamps, tracks pass/fail counts, and captures failure screenshots.
 */
class CURATestListener {

	private static int passedCount = 0
	private static int failedCount = 0
	private static long suiteStartMillis = 0L

	@BeforeTestSuite
	def beforeTestSuite(TestSuiteContext testSuiteContext) {
		passedCount = 0
		failedCount = 0
		suiteStartMillis = System.currentTimeMillis()
		KeywordUtil.logInfo("=== Starting Test Suite: " + testSuiteContext.getTestSuiteId() + " ===")
	}

	@BeforeTestCase
	def beforeTestCase(TestCaseContext testCaseContext) {
		KeywordUtil.logInfo("--- Starting Test Case: " + testCaseContext.getTestCaseId() + " ---")
	}

	@AfterTestCase
	def afterTestCase(TestCaseContext testCaseContext) {
		String status = testCaseContext.getTestCaseStatus()
		String tcId = testCaseContext.getTestCaseId()

		if ('PASSED'.equalsIgnoreCase(status)) {
			passedCount++
		} else {
			failedCount++
			try {
				String safeName = tcId.replaceAll('[^a-zA-Z0-9_-]', '_')
				WebUI.takeScreenshot('Reports/failure_' + safeName + '.png')
			} catch (Exception ignored) {
				// Browser may already be closed when a failure occurs during teardown.
			}
		}

		KeywordUtil.logInfo("--- Finished Test Case: " + tcId + " | Status: " + status + " ---")
	}

	@AfterTestSuite
	def afterTestSuite(TestSuiteContext testSuiteContext) {
		long elapsedSec = Math.max(1L, (System.currentTimeMillis() - suiteStartMillis) / 1000L)
		KeywordUtil.logInfo(
			"=== Completed Test Suite: " + testSuiteContext.getTestSuiteId() +
			" | Passed: " + passedCount +
			" | Failed: " + failedCount +
			" | Duration: " + elapsedSec + "s ==="
		)
	}
}
