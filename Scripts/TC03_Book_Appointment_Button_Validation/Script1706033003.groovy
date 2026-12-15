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

// Select facility
WebUI.selectOptionByLabel(findTestObject('Object Repository/CURA/dd_Facility'), 'Hongkong CURA Healthcare Center', false)

// Validate and toggle hospital readmission checkbox
CustomKeywords.'cura.ButtonValidator.ensureCheckboxChecked'(
	findTestObject('Object Repository/CURA/chk_HospitalReadmission'),
	GlobalVariable.timeout
)

// Validate all three Healthcare Program radio buttons before finalizing Medicare
CustomKeywords.'cura.ButtonValidator.selectAndVerifyRadio'(findTestObject('Object Repository/CURA/radio_Medicaid'), 'Medicaid', GlobalVariable.timeout)
CustomKeywords.'cura.ButtonValidator.selectAndVerifyRadio'(findTestObject('Object Repository/CURA/radio_None'), 'None', GlobalVariable.timeout)
CustomKeywords.'cura.ButtonValidator.selectAndVerifyRadio'(findTestObject('Object Repository/CURA/radio_Medicare'), 'Medicare', GlobalVariable.timeout)

WebUI.setText(findTestObject('Object Repository/CURA/txt_VisitDate'), '20/12/2026')
WebUI.setText(findTestObject('Object Repository/CURA/txt_Comment'), 'Automated regression booking with button validation')

CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_BookAppointment'),
	'Book Appointment',
	GlobalVariable.timeout
)

WebUI.waitForElementVisible(findTestObject('Object Repository/CURA/lbl_AppointmentConfirmation'), GlobalVariable.timeout)
WebUI.verifyElementText(findTestObject('Object Repository/CURA/lbl_AppointmentConfirmation'), 'Appointment Confirmation')

CustomKeywords.'cura.ButtonValidator.verifyAndClickButton'(
	findTestObject('Object Repository/CURA/btn_GoToHomepage'),
	'Go to Homepage',
	GlobalVariable.timeout
)

WebUI.closeBrowser()
