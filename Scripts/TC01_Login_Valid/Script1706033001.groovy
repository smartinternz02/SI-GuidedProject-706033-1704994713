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

WebUI.waitForElementVisible(findTestObject('Object Repository/CURA/btn_BookAppointment'), GlobalVariable.timeout)
WebUI.verifyElementVisible(findTestObject('Object Repository/CURA/dd_Facility'))
WebUI.closeBrowser()
