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

'Definisikan Package Name aplikasi Eraspace'
String appPackageID = 'com.eraspace.app'

'Buka aplikasi Eraspace yang sudah terinstal di emulator/hp fisik'
Mobile.startExistingApplication(appPackageID)

'Menunggu button masuk tampil'
Mobile.waitForElementPresent(findTestObject("Object Repository/Page_home/button_Masuk"), 0)

'Melakukan tap pada button masuk'
Mobile.tap(findTestObject("Object Repository/Page_home/button_Masuk"), 0)

'Menunggu textbox no.hp dan email tampil'
Mobile.delay(5)

'Melakukan input pada textbox no.hp atau email'
Mobile.setText(Mobile.fromXpath("//*[@text='Masukkan no. handphone atau email' or @content-desc='input_email']"), 'test@gmail.com', 10)

'Melakukan input pada textbox no.hp atau email'
Mobile.setText(Mobile.fromXpath("//*[@text='Masukkan passwordmu' or @content-desc='input_email']"), 'test123', 10)

'Melakukan tap pada button masuk'
Mobile.tap(Mobile.fromXpath("//*[@text='MASUK' or @text='Login']"), 10)

'Memastikan terdapat error ketika login dengan akun invalid'
Mobile.verifyTextPresent('Email atau No Handphone belum terdaftar', 10, FailureHandling.STOP_ON_FAILURE)