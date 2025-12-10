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
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import org.openqa.selenium.Keys as Keys

TestObject createTestObjectByXPath(String xpath) {
	TestObject to = new TestObject()

	to.addProperty('xpath', ConditionType.EQUALS, xpath)

	return to
}



// buat TestObject untuk field username (beri nama agar lebih jelas)
TestObject FieldNamaPerusahaan = createTestObjectByXPath("//input[@placeholder= 'Nama Perusahaan']")

// opsional: tunggu sampai elemen visible / clickable
WebUI.waitForElementVisible(FieldNamaPerusahaan, 3)
WebUI.waitForElementClickable(FieldNamaPerusahaan, 3)

// klik lalu isi text (perbaikan: setText menerima TestObject dan String)
WebUI.click(FieldNamaPerusahaan)
WebUI.setText(FieldNamaPerusahaan, "PT Rexus")