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


// FUNGSI TESTOBJECT DINAMIS
TestObject createTestObjectByXPath(String xpath) {
    TestObject to = new TestObject()
    to.addProperty("xpath", ConditionType.EQUALS, xpath)
    return to
}
////


// ELEMENT UTAMA
TestObject fieldTanggal = new TestObject()
fieldTanggal.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//input[@placeholder='DD/MM/YYYY']"
)
WebUI.click(fieldTanggal)


// PILIH TANGGAL
TestObject pilihHari = new TestObject()
pilihHari.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'dp__cell_inner') and normalize-space()='10']"
)

WebUI.click(pilihHari)

// PILIH BULAN
TestObject pilihBulan = new TestObject()
pilihBulan.addProperty("xpath", ConditionType.EQUALS, "//div[normalize-space()='May']")

WebUI.click(pilihBulan)
// PILIH TAHUN

TestObject pilihTahun = new TestObject()
pilihTahun.addProperty("xpath", ConditionType.EQUALS, "//div[normalize-space()='1996']")

WebUI.click(pilihTahun)



TestObject buttonSelect = new TestObject()
buttonSelect.addProperty("xpath", ConditionType.EQUALS, "//span[normalize-space()='Select']")

WebUI.click(buttonSelect)





//
//// TOMBOL SELECT
//TestObject btnSelect = createTestObjectByXPath("//span[(text() = 'Select' or . = 'Select')]")
// Klik input tanggal lahir
//WebUI.click(findTestObject('null'))
//WebUI.delay(1)
//
//// Pilih bulan (Contoh: Dec)
//WebUI.click(findTestObject('null'))
//WebUI.delay(1)
//
//// Pilih tahun (Contoh: 1997)
//WebUI.click(findTestObject('null'))
//WebUI.delay(1)
//
//// Pilih hari (Contoh: 10)
//WebUI.click(findTestObject('null'))
//WebUI.delay(1)

// Klik tombol Select
//WebUI.click(findTestObject('null'))
WebUI.delay(1)
	
	
	
	