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

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://www.telyucan.app/login')

WebUI.click(findTestObject('TC.riwayat.01.01/Page_Tenant Dashboard - TelyuCan/a_Riwayat Pesanan'))

WebUI.click(findTestObject('TC.riwayat.01.01/Page_Tenant Dashboard - TelyuCan/button_Tambah Manual'))

WebUI.click(findTestObject('TC.riwayat.01.01/Page_Tenant Dashboard - TelyuCan/button_Item Menu'))

WebUI.selectOptionByValue(findTestObject('TC.riwayat.01.01/Page_Tenant Dashboard - TelyuCan/select_items0id_menu'), '1', 
    false)

WebUI.selectOptionByValue(findTestObject('TC.riwayat.01.01/Page_Tenant Dashboard - TelyuCan/select_items1id_menu'), '1', 
    false)

WebUI.click(findTestObject('TC.riwayat.01.01/Page_Tenant Dashboard - TelyuCan/button_Simpan Pesanan'))

