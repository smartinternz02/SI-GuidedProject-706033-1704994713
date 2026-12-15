import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

CustomKeywords.'cura.ButtonValidator.openCuraApp'(GlobalVariable.baseUrl)

CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_MakeAppointment'),
	'Make Appointment',
	GlobalVariable.timeout
)

WebUI.setText(findTestObject('Object Repository/CURA/txt_Username'), 'InvalidUser')
WebUI.setText(findTestObject('Object Repository/CURA/txt_Password'), 'WrongPassword123')

CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_Login'),
	'Login (Negative)',
	GlobalVariable.timeout
)

WebUI.waitForElementVisible(findTestObject('Object Repository/CURA/lbl_LoginFailed'), GlobalVariable.timeout)
WebUI.verifyElementText(
	findTestObject('Object Repository/CURA/lbl_LoginFailed'),
	'Login failed! Please ensure the username and password are valid.'
)
WebUI.closeBrowser()
