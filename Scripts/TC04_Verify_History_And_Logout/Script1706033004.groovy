import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

CustomKeywords.'cura.ButtonValidator.openCuraApp'(GlobalVariable.baseUrl)

CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_MakeAppointment'),
	'Make Appointment',
	GlobalVariable.timeout
)

WebUI.setText(findTestObject('Object Repository/CURA/txt_Username'), GlobalVariable.username)
WebUI.setText(findTestObject('Object Repository/CURA/txt_Password'), GlobalVariable.password)
CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_Login'),
	'Login',
	GlobalVariable.timeout
)

// Open sidebar and inspect History
CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_MenuToggle'),
	'Sidebar Menu Toggle',
	GlobalVariable.timeout
)
WebUI.click(findTestObject('Object Repository/CURA/lnk_History'))
WebUI.waitForElementVisible(findTestObject('Object Repository/CURA/lbl_HistoryHeading'), GlobalVariable.timeout)
WebUI.verifyElementText(findTestObject('Object Repository/CURA/lbl_HistoryHeading'), 'History')

// Open sidebar again and Logout
CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_MenuToggle'),
	'Sidebar Menu Toggle',
	GlobalVariable.timeout
)
WebUI.click(findTestObject('Object Repository/CURA/lnk_Logout'))
WebUI.waitForElementVisible(findTestObject('Object Repository/CURA/btn_MakeAppointment'), GlobalVariable.timeout)
WebUI.closeBrowser()
