import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import org.openqa.selenium.Keys as Keys


TestObject createTestObjectByXpath(String xpath) {
    TestObject to = new TestObject()
    to.addProperty("xpath", ConditionType.EQUALS, xpath)
    return to
}

// Membuat TestObject untuk button 
TestObject checkBox1 = createTestObjectByXpath("//input[@id='remember_me']")

WebUI.click(checkBox1)

//-------------------------------
//TestObject inpEmail = createTestObjectByXpath("inpEmail", "//input[@name='email']")
//TestObject inpPassword = createTestObjectByXpath("inpPassword", "//input[@name='password']")
//TestObject checkBox = createTestObjectByXpath("checkBox", "//input[@id='remember_me']")
//TestObject btnLogin = createTestObjectByXpath("btnLogin", "//button[normalize-space()='Masuk']")
//TestObject notifLoginError    = createTestObjectByXpath("notifLoginError", "//div[@class='mosha__toast__content__text']")
//
//
//
//
//TestObject iframeCaptcha = createTestObjectByXpath("iframeCaptcha", "//iframe[contains(@src,'recaptcha')]")
//
//def login(String Email, String Password) {
//
//	WebUI.click(inpEmail)
//	WebUI.setText(inpEmail, Email)
//
//	WebUI.click(inpPassword)
//	WebUI.setText(inpPassword, Password)
//
//	WebUI.click(checkBox)
//	if (WebUI.verifyElementPresent(iframeCaptcha, 3, FailureHandling.OPTIONAL)) {
//		WebUI.comment("CAPTCHA terdeteksi! Menunggu input manual...")
//		WebUI.executeJavaScript(
//				"alert('CAPTCHA terdeteksi! Silakan isi CAPTCHA lalu klik OK.');",
//				null
//				)
//		WebUI.waitForAlert(3)
//		WebUI.acceptAlert()
//		WebUI.delay(10)
//	}
//	WebUI.click(btnLogin)
//}
//}
