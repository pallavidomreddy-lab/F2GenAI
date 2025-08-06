package StepDefinition;
import PageRepository.AccountPage;
import PageRepository.DevicePage;
import Utility.CommonPage;
import Utility.DriverManager;
import Utility.ExcelReader;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
public class DeviceStepDefinition {
	private static final Logger log = CommonPage.getLogger(DeviceStepDefinition.class);
	private static ExtentReports extentReports;
	private static ExtentTest extentTest;
	WebDriver webDriver;
	CommonPage commonPage;
	DevicePage devicePage;
	AccountPage accountPage;
	AccountStepDefinition accountStepDefinition;
	//String filePath = "src/main/resources/TestData.xlsx"; // Adjust path as needed
	String filePath= System.getProperty("user.dir")+"\\src\\main\\resource\\TestData.xlsx";

	private ExcelReader excelReader;
	private Map<String, String> currentRow;
	List<Map<String, String>> rowsData = null;

	public DeviceStepDefinition(DriverManager drivermanager) {
		this.webDriver = drivermanager.getDriver();
		commonPage = new CommonPage(webDriver);
		devicePage = new DevicePage(webDriver);
		accountPage=new AccountPage(webDriver);
		this.accountStepDefinition=new AccountStepDefinition(drivermanager);

	}
	@Given("user clicks on Device Portal menu")
	public void user_clicks_on_Device_Portal_menu() {
		try {
			commonPage.clickMethod(devicePage.DeviceMenu);
			ExtentReportListener.logScenarioResult(false, "user clicks on Device Portal menu");
		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "user clicks on Device Portal menu");
			log.error("Exception at user_clicks_on_account_menu {}", exception.getMessage());
			Assert.fail();
		}
	}

	@Then("verify Device Portal listing page")
	public void verify_Device_Portal_listing_page() throws InterruptedException {
		// Write code here that turns the phrase above into concrete actions
		try {
			Assert.assertTrue(webDriver.findElement(devicePage.DeviceText).isDisplayed());
			log.info("User Landing into Device Page");
			Thread.sleep(4000);
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "verify Device Portal listing page");
		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "verify Device Portal listing page");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}
	@When("User clicks on create Device Button")
	public void User_clicks_on_create_Device_Button() throws InterruptedException {
		try {
			commonPage.clickMethod(devicePage.CreateDevicebtntop);
			ExtentReportListener.logScenarioResult(false, "User clicks on create Device Button");
		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User clicks on create Device Button");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}
	@When("User enters all the details on General Tab and SIP Tab and Caller ID Tab then Add and Delete Device")
	public void  User_enters_all_the_details_on_General_Tab_and_SIP_Tab_and_Caller_ID_Tab_then_Add_and_Delete_Device() throws InterruptedException {
		try {
			excelReader = new ExcelReader(filePath);
			
			String url= webDriver.getCurrentUrl();
			if(url.contains("app.dev"))
			{
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Staging");
			}
			else if(url.contains("app.beta")){
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Beta");
			}
			else if(url.contains("app.stg3")){
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Stg3");
			}
				for (Map<String, String> rowData : rowsData) {
					currentRow = rowData;
					devicePage.enterDetailsForAddDevice(rowData);
					Thread.sleep(2000);
					commonPage.verifyToastMessage("Device created succesfully.");
					accountStepDefinition.verify_AccRecord_should_be_listed_in_the_dynamic_list(rowData.get("DeviceName"));
					log.info("Device record found");
					devicePage.verifyDeviceDeletedSuccessfully(rowData.get("DeviceName"));
					commonPage.clickMethod(devicePage.DeviceMenu);
					User_clicks_on_create_Device_Button();
				}
			ExtentReportListener.logScenarioResult(false, "User clicks on create Device Button");
		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User clicks on create Device Button");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
		finally {
			// Ensure ExcelReader is closed
			if (excelReader != null) {
				excelReader.close();
			}
		}
	}
	@When("User Click on Edit and update Details and replace with old inputs")
	public void user_click_on_Edit_and_update_Details_and_replace_with_old_inputs() throws InterruptedException {

		try {
			accountPage.clickLoadMoreUntilGone();
			//accountPage.clickOnAccount(accountName);
			excelReader = new ExcelReader(filePath);
			String url= webDriver.getCurrentUrl();
			if(url.contains("app.dev"))
			{
				//List<Map<String, String>> rowsData = excelReader.getRowsBasedOnHeaders("TemporalRule_Staging_View");
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Staging_Update");
			}
			else if(url.contains("app.beta")){
				//List<Map<String, String>> rowsData = excelReader.getRowsBasedOnHeaders("TemporalRule_Beta_View");
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Beta_Update");
			}
			else if(url.contains("app.stg3")){
				//List<Map<String, String>> rowsData = excelReader.getRowsBasedOnHeaders("TemporalRule_Beta_View");
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Stg3_Update");
			}

				//List<Map<String, String>> rowsData = excelReader.getRowsBasedOnHeaders("Device_Beta_Update");
				for (Map<String, String> rowData : rowsData) {
					currentRow = rowData;
					String deviceName = rowData.get("DeviceName");

					boolean deviceFoundForEdit = accountPage.checkIfAccRecordExistsInDynamicTable(deviceName);
					Thread.sleep(2000);
					if (deviceFoundForEdit) {
						Assert.assertTrue(true, "Device found: " + deviceName);
					} else {
						User_clicks_on_create_Device_Button();
						currentRow = rowData;
						devicePage.enterDetailsForAddDevice(rowData);
						commonPage.verifyToastMessage("Device created succesfully.");
						accountStepDefinition.verify_AccRecord_should_be_listed_in_the_dynamic_list(rowData.get("DeviceName"));
						log.info("device record found");
						//accountPage.clickLoadMoreUntilGone();
					}
					Thread.sleep(2000);
					// Click on the Device in the table
					WebElement deviceElement = webDriver.findElement(
							By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + deviceName + "']")
					);
					deviceElement.click();
					log.info("Clicked on Device {}", deviceName);
					devicePage.clickOnDeviceCursorPoint(deviceName);
					Thread.sleep(2000);
					commonPage.clickMethod(accountPage.EditAccount);
					devicePage.editDetailsForUpdateDevice(rowData);

					String UpdatedDeviceName = rowData.get("UpdatedDeviceName");

					accountStepDefinition.verify_AccRecord_should_be_listed_in_the_dynamic_list(rowData.get("UpdatedDeviceName"));

					Thread.sleep(2000);
					//String UpdatedDeviceName = rowData.get("UpdatedDeviceName");
					// Click on the Device in the table
					WebElement updatedDeviceElement = webDriver.findElement(
							By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + UpdatedDeviceName + "']")
					);
					updatedDeviceElement.click();
					log.info("Clicked on Device {}", UpdatedDeviceName);
					devicePage.clickOnDeviceCursorPoint(UpdatedDeviceName);
					Thread.sleep(2000);
					commonPage.clickMethod(accountPage.EditAccount);
					devicePage.enterDetailsForAddDevice(rowData);
					Thread.sleep(2000);
					commonPage.verifyToastMessage("Device updated succesfully.");
					Thread.sleep(1000);
					accountStepDefinition.verify_AccRecord_should_be_listed_in_the_dynamic_list(rowData.get("DeviceName"));

				}

			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "User Click on Edit and update Details and replace with old inputs");


		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User Click on Edit and update Details and replace with old inputs");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}
	@When("User Verify View Device")
	public void User_Verify_View_Device() throws Exception {
		accountPage.clickLoadMoreUntilGone();
		//accountPage.clickOnAccount(accountName); Device_Beta_View
		excelReader = new ExcelReader(filePath);
		String url= webDriver.getCurrentUrl();
		try {

			if(url.contains("app.dev"))
			{
				//List<Map<String, String>> rowsData = excelReader.getRowsBasedOnHeaders("TemporalRule_Staging_View");
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Staging_View");
			}
			else if(url.contains("app.beta")){
				//List<Map<String, String>> rowsData = excelReader.getRowsBasedOnHeaders("TemporalRule_Beta_View");
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Beta_View");
			}
			else if(url.contains("app.stg3")){
				//List<Map<String, String>> rowsData = excelReader.getRowsBasedOnHeaders("TemporalRule_Beta_View");
				rowsData = excelReader.getRowsBasedOnHeaders("Device_Stg3_View");
			}
				for (Map<String, String> rowData : rowsData) {
					currentRow = rowData;
					String deviceName = rowData.get("DeviceName");

					boolean deviceFoundForEdit = accountPage.checkIfAccRecordExistsInDynamicTable(deviceName);
					Thread.sleep(2000);
					if (deviceFoundForEdit) {
						Assert.assertTrue(true, "Device found: " + deviceName);
					} else {
						User_clicks_on_create_Device_Button();
						currentRow = rowData;
						devicePage.enterDetailsForAddDevice(rowData);
						commonPage.verifyToastMessage("Device created succesfully.");
						accountStepDefinition.verify_AccRecord_should_be_listed_in_the_dynamic_list(rowData.get("DeviceName"));
						log.info("device record found");
						//accountPage.clickLoadMoreUntilGone();
					}
					Thread.sleep(2000);
					// Click on the Device in the table
					WebElement deviceElement = webDriver.findElement(
							By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + deviceName + "']")
					);
					deviceElement.click();
					log.info("Clicked on Device {}", deviceName);
					devicePage.clickOnDeviceCursorPoint(deviceName);
					Thread.sleep(2000);
					commonPage.clickMethod(accountPage.ViewAccount);
					//  WebElement accountName = webDriver.findElement(By.cssSelector("div.select__single-value.select__single-value--is-disabled.css-olqui2-singleValue"));
					Thread.sleep(2000);
					String actualAccountName = commonPage.getValue(devicePage.Account);
					String actualDeviceName = commonPage.getValue(devicePage.DeviceName);// Replace with actual locator
					commonPage.scrollIntoView(devicePage.TypeLabel);
					WebElement type = webDriver.findElement(By.cssSelector("div.select__single-value.select__single-value--is-disabled.css-olqui2-singleValue"));
					String actualType = type.getText();
					Thread.sleep(1000);
					String actualOwner = commonPage.getValue(devicePage.Owner);
					String actualMACAddress = commonPage.getValue(devicePage.MACAddress);// Replace with actual locator
					String actualMusicOnHold = commonPage.getValue(devicePage.MusicOnHold);
					commonPage.scrollIntoView(devicePage.ActiveToggle);
					Thread.sleep(1000);
					String actualActiveOrInactive = commonPage.getText(devicePage.ActiveToggleText);// Replace with actual locator
					log.info("Active {}",actualActiveOrInactive);
					devicePage.clickOnSIPTab();
					Thread.sleep(1000);
					String actualSIPUserName = commonPage.getValue(devicePage.SIPUsername);// Replace with actual locator
					String actualSIPPassword = commonPage.getValue(devicePage.SIPPassword);// Replace with actual locator
					devicePage.clickOnCallerIDTab();
					Thread.sleep(1000);
					String actualExternalNumber = commonPage.getValue(devicePage.ExternalNumber);// Replace with actual locator

					// String expectedAccountName;
					String expectedDeviceName = null;
					String expectedType = null;
					String expectedOwner = null;
					String expectedMACAddress = null;
					String expectedMusicOnHold = null;
					String expectedActive = null;
					String expectedSIPUserName = null;
					String expectedSIPPassword = null;
					String expectedExternalNumber = null;
					String expectedAccountName = null;
					if (rowData.get("Account") != null && !rowData.get("Account").isEmpty()) {
						expectedAccountName = rowData.get("Account");
					}
					if (rowData.get("DeviceName") != null && !rowData.get("DeviceName").isEmpty()) {
						expectedDeviceName = rowData.get("DeviceName");
					}
					if (rowData.get("Type") != null && !rowData.get("Type").isEmpty()) {
						expectedType = rowData.get("Type");
					}
					if (rowData.get("Owner") != null && !rowData.get("Owner").isEmpty()) {
						expectedOwner = rowData.get("Owner");
					}
					if (rowData.get("MACAddress") != null && !rowData.get("MACAddress").isEmpty()) {
						expectedMACAddress = rowData.get("MACAddress");
					}
					if (rowData.get("MusicOnHold") != null && !rowData.get("MusicOnHold").isEmpty()) {
						expectedMusicOnHold = rowData.get("MusicOnHold");
					}
					if (rowData.get("Active") != null && !rowData.get("Active").isEmpty()) {
						expectedActive = rowData.get("Active");
					}
					if (rowData.get("SIPUserName") != null && !rowData.get("SIPUserName").isEmpty()) {
						expectedSIPUserName = rowData.get("SIPUserName");
					}
					if (rowData.get("SIPPassword") != null && !rowData.get("SIPPassword").isEmpty()) {
						expectedSIPPassword = rowData.get("SIPPassword");
					}
					if (rowData.get("ExternalNumber") != null && !rowData.get("ExternalNumber").isEmpty()) {
						//expectedExternalNumber ="+"+ rowData.get("ExternalNumber").replace("+", "");
						expectedExternalNumber = rowData.get("ExternalNumber");
					}
					if (expectedAccountName.equals(actualAccountName)) {
						log.info("verified Account Name");
					} else {
						throw new Exception("Account Name does not match. Expected: " + expectedAccountName + ", Actual: " + actualAccountName);
					}
					if (expectedDeviceName.equals(actualDeviceName)) {
						log.info("verified Device Name");
					} else {
						throw new Exception("Device Name does not match. Expected: " + expectedDeviceName + ", Actual: " + actualDeviceName);
					}

					if (expectedType.equals(actualType)) {
						log.info("verified Type");
					} else {
						throw new Exception("Type does not match. Expected: " + expectedType + ", Actual: " + actualType);
					}

					if (expectedOwner.equals(actualOwner)) {
						log.info("verified Owner");
					} else {
						throw new Exception("Owner does not match. Expected: " + expectedOwner + ", Actual: " + actualOwner);
					}

					if (expectedMACAddress.equals(actualMACAddress)) {
						log.info("verified MAC Address");
					} else {
						throw new Exception("MAC Address does not match. Expected: " + expectedMACAddress + ", Actual: " + actualMACAddress);
					}
					if (expectedMusicOnHold.equals(actualMusicOnHold)) {
						log.info("verified Music on Hold");
					} else {
						throw new Exception("Music on Hold does not match. Expected: " + expectedMusicOnHold + ", Actual: " + actualMusicOnHold);
					}

					if (expectedActive.equals(actualActiveOrInactive)) {
						log.info("verified Active or Inactive");
					} else {
						throw new Exception("Active or Inactive does not match. Expected: " + expectedActive + ", Actual: " + actualActiveOrInactive);
					}
					if (rowData.get("SIPUserName") != null && !rowData.get("SIPUserName").isEmpty()) {
						if (expectedSIPUserName.equals(actualSIPUserName)) {
							log.info("verified SIP Name");
						} else {
							throw new Exception("SIP UserName does not match. Expected: " + expectedSIPUserName + ", Actual: " + actualSIPUserName);
						}
					}
					if (expectedSIPPassword.equals(actualSIPPassword)) {
						log.info("verified SIP Password");
					} else {
						throw new Exception("SIP Password does not match. Expected: " + expectedSIPPassword + ", Actual: " + actualSIPPassword);
					}
					if (expectedExternalNumber.equals(actualExternalNumber)) {
						log.info("verified External Number");
					} else {
						throw new Exception("External does not match. Expected: " + expectedExternalNumber + ", Actual: " + actualExternalNumber);
					}


			}


			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "User Verify View Device");


		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User Verify View Device");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception; // Optional: re-throw to fail the scenario
		}
	}
}
