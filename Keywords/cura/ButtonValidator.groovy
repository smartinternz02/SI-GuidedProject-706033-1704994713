package cura

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Reusable helper keywords for clean browser startup and validating buttons,
 * checkboxes, and radio controls in the CURA Healthcare Service application.
 */
class ButtonValidator {

	/**
	 * Opens a clean browser session (disabling Chrome password-leak popups) and navigates to baseUrl.
	 */
	@Keyword
	def openCuraApp(String url) {
		try {
			String browserName = DriverFactory.getExecutedBrowser()?.getName()
			if (browserName != null && browserName.toUpperCase().contains('CHROME')) {
				RunConfiguration.setWebDriverPreferencesProperty('args', [
					'--incognito',
					'--disable-save-password-bubble',
					'--disable-features=PasswordLeakDetection'
				])
				RunConfiguration.setWebDriverPreferencesProperty('prefs', [
					'credentials_enable_service': false,
					'profile.password_manager_enabled': false,
					'profile.password_manager_leak_detection': false
				])
			}
		} catch (Exception ignored) {
			// Fallback to default driver preferences if browser metadata is unavailable.
		}
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl(url)
	}

	/**
	 * Verifies that a target button is visible, clickable, and enabled before clicking.
	 */
	@Keyword
	def verifyAndClickButton(TestObject buttonObj, String label, int timeoutSeconds = 10) {
		WebUI.waitForElementVisible(buttonObj, timeoutSeconds)
		WebUI.scrollToElement(buttonObj, timeoutSeconds)
		WebUI.verifyElementVisible(buttonObj)
		WebUI.verifyElementClickable(buttonObj)
		KeywordUtil.logInfo("Verified clickable button: " + label)
		WebUI.click(buttonObj)
	}

	/**
	 * Checks a checkbox only if it is not already checked, then verifies checked state.
	 */
	@Keyword
	def ensureCheckboxChecked(TestObject checkboxObj, int timeoutSeconds = 10) {
		WebUI.waitForElementVisible(checkboxObj, timeoutSeconds)
		WebUI.scrollToElement(checkboxObj, timeoutSeconds)
		WebUI.verifyElementClickable(checkboxObj)
		WebUI.check(checkboxObj)
		WebUI.verifyElementChecked(checkboxObj, timeoutSeconds)
	}

	/**
	 * Selects a radio button and confirms it becomes active/checked.
	 */
	@Keyword
	def selectAndVerifyRadio(TestObject radioObj, String programName, int timeoutSeconds = 10) {
		WebUI.waitForElementVisible(radioObj, timeoutSeconds)
		WebUI.scrollToElement(radioObj, timeoutSeconds)
		WebUI.verifyElementClickable(radioObj)
		WebUI.click(radioObj)
		WebUI.verifyElementChecked(radioObj, timeoutSeconds)
		KeywordUtil.logInfo("Selected healthcare program radio: " + programName)
	}
}
