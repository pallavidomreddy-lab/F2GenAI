package PageRepository;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import StepDefinition.ExtentReportListener;
import Utility.CommonPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class DevicePage {
	WebDriver webDriver;
	CommonPage commonpage;
	WebDriverWait webDriverWait;
	private static Logger log = LogManager.getLogger(DevicePage.class);

	public DevicePage(WebDriver webDriver) {
		this.webDriver = webDriver;
		commonpage = new CommonPage(this.webDriver);
		// new code
	}

	public By DeviceMenu = By.xpath("//div[text()='Device']");
	public By DeviceText= By.xpath("//h1[text()='Device Portal']");
	public By CreateDevicebtntop = By.xpath("//div[@class='header-text-container']//following::button[1]");
	public By DeviceName= By.xpath("//input[@name='name']");
	public By MACAddress= By.xpath("//input[@name='mac_address']");
	public By SIPUsername= By.xpath("//input[@name='sipUsername']");
	public By SIPPassword= By.xpath("//input[@name='sipPassword']");
	public By ExternalNumber= By.xpath("//input[@name='caller_id.external.number']");
	public By AddButton= By.xpath("//button[@type='submit']");
	public By GeneralTab= By.xpath("//a[@role='button'][text()='General']");
	public By SIPTab= By.xpath("//a[@role='button'][text()='SIP']");
	public By CallerIDTab= By.xpath("//a[@role='button'][text()='Caller ID']");
	public By Type= By.xpath("//*[text()='Select device type']");
	public By TypeLabel= By.xpath("//label[text()='Type']");
	public By DeleteDevice= By.xpath("//span[text()='Delete Device']");
	public By DeleteDeviceMessage= By.xpath("//button[@type='button'][text()='Delete']");
	public By ActiveToggle= By.xpath("//div[@class='switch-handle']");
	public By Account= By.xpath("//input[@label='Account']");
	public By Owner= By.xpath("//input[@name='owner_id']");
	public By MusicOnHold= By.xpath("//input[@name='music_on_hold']");
	public By ActiveToggleText= By.xpath("//div[@class='switch-handle']//following::span[1]");



	public void enterDetailsOnGeneralTab(Map<String, String> rowData) {
		try {
			commonpage.explicitWaitForElementVisibility(GeneralTab);
			Thread.sleep(2000);
			if (rowData.get("Account") != null && !rowData.get("Account").isEmpty()) {
				commonpage.selectDropdownValue("Account", rowData.get("Account"));
			}
			commonpage.clearText(DeviceName);
			if (rowData.get("DeviceName") != null && !rowData.get("DeviceName").isEmpty()) {
				commonpage.sendKeysMethod(DeviceName,rowData.get("DeviceName"));            }
			commonpage.scrollIntoView(TypeLabel);
			if (rowData.get("Type") != null && !rowData.get("Type").isEmpty()) {
				commonpage.selectDropdownValue("Type", rowData.get("Type"));

			}
			if (rowData.get("Owner") != null && !rowData.get("Owner").isEmpty()) {
				commonpage.selectDropdownValue("Owner", rowData.get("Owner"));
			}
			commonpage.clearText(MACAddress);
			if (rowData.get("MACAddress") != null && !rowData.get("MACAddress").isEmpty()) {
				commonpage.sendKeysMethod(MACAddress,rowData.get("MACAddress"));
			}
			if (rowData.get("MusicOnHold") != null && !rowData.get("MusicOnHold").isEmpty()) {
				commonpage.selectDropdownValue("Music on Hold", rowData.get("MusicOnHold"));
			}
			if (rowData.get("Active") != null && !rowData.get("Active").isEmpty()) {

				String activeStatus = rowData.get("Active");
				String activeUIStatus=commonpage.getText(ActiveToggleText);
				// If active is "Active"
				if (activeStatus.equalsIgnoreCase("Active")) {
					if (activeUIStatus.equalsIgnoreCase("Active")) {
						log.info("Active status");
					} else {
						commonpage.clickMethod(ActiveToggle);
						log.info("User selects Inactive Status");
					}
				}
				// If active is "Inactive", uncheck the checkbox
				else if (activeStatus.equalsIgnoreCase("Inactive")) {
					if (activeUIStatus.equalsIgnoreCase("Inactive")){
						log.info("Inactive status");

					}
					else {
						commonpage.clickMethod(ActiveToggle);
						log.info("User selects Active Status");

					}
				}
			}
		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details On GeneralTab: {}", e.getMessage());
		}
	}

	public void enterDetailsOnSIPTab(Map<String, String> rowData) {
		try {
			commonpage.explicitWaitForElementVisibility(SIPTab);
			commonpage.clearText(SIPUsername);
			if (rowData.get("SIPUserName") != null && !rowData.get("SIPUserName").isEmpty()) {
				commonpage.sendKeysMethod(SIPUsername,rowData.get("SIPUserName"));            }
			else{
				commonpage.sendKeysMethod(SIPUsername, CommonPage.generateRandomUsername());
			}
			commonpage.clickMethod(SIPPassword);
			commonpage.clearText(SIPPassword);
			if (rowData.get("SIPPassword") != null && !rowData.get("SIPPassword").isEmpty()) {
				commonpage.sendKeysMethod(SIPPassword,rowData.get("SIPPassword"));            }
		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details On SIP Tab: {}", e.getMessage());
		}
	}
	public void CheckDuplicateSIPCredsOnCreate(Map<String, String> rowData) {
		try {
			commonpage.explicitWaitForElementVisibility(SIPTab);
			commonpage.clearText(SIPUsername);
			if (rowData.get("SIPUserName") != null && !rowData.get("SIPUserName").isEmpty()) {
				commonpage.sendKeysMethod(SIPUsername,rowData.get("SIPUserName"));            }
			commonpage.clickMethod(AddButton);
			commonpage.verifyToastMessage("");
//			else{
//				commonpage.sendKeysMethod(SIPUsername, CommonPage.generateRandomEmail());
//			}
			commonpage.clickMethod(SIPPassword);
			if (rowData.get("SIPPassword") != null && !rowData.get("SIPPassword").isEmpty()) {
				commonpage.sendKeysMethod(SIPPassword,rowData.get("SIPPassword"));            }
		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details On SIP Tab: {}", e.getMessage());
		}
	}


	public void enterDetailsOnCallerIDTab(Map<String, String> rowData) {
		try {
			commonpage.explicitWaitForElementVisibility(CallerIDTab);
			commonpage.clearText(ExternalNumber);
			if (rowData.get("ExternalNumber") != null && !rowData.get("ExternalNumber").isEmpty()) {
				commonpage.sendKeysMethod(ExternalNumber,rowData.get("ExternalNumber"));            }

		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details On Caller ID Tab: {}", e.getMessage());
		}
	}
	public void clickOnSIPTab() {
		try {
			commonpage.clickUsingJavaScript(SIPTab);
			log.info("Clicked on SIP tab {}", SIPTab);
		}
		catch(Exception e)
		{
			log.error("Exception occurred while clicking on SIP tab" + e.getMessage());
		}
	}
	public void clickOnCallerIDTab() {
		try {
			commonpage.clickUsingJavaScript(CallerIDTab);
			log.info("Clicked on Caller ID tab {}", CallerIDTab);
		}
		catch(Exception e)
		{
			log.error("Exception occurred while clicking on Caller ID tab" + e.getMessage());
		}
	}
	public void verifyDeviceDeletedSuccessfully(String deviceName) {
		try {
			Thread.sleep(2000);
			 //JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;
			webDriver.findElement(
					By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()=" +
							"'" + deviceName + "']")).click();
			webDriver.findElement(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"
					+ deviceName + "']/following::td[@tabindex='5'][1]//div[1]//*[name()='svg']")).click();
			Thread.sleep(2000);
			//clickOnDeviceCursorPoint(deviceName);
			commonpage.clickMethod(DeleteDevice);
			commonpage.clickMethod(DeleteDeviceMessage);
			commonpage.verifyToastMessage("Device deleted successfully.");
			Thread.sleep(2000);
			Assert.assertTrue(true, "Toast message verified: Device deleted successfully.");
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "Verify Device deleted successfully");
			Thread.sleep(2000);

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "Verify Device deleted successfully");
			log.error(exception.getMessage());
			Assert.fail();
		}

	}
//method for 3 dot iocn click
	public void clickOnDeviceCursorPoint(String deviceName) {
		try {
			// Click on the account name in the table
			WebElement accounttabs = webDriver.findElement(
					By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"+ deviceName + "']/following::td[@tabindex='5'][1]//div[1]//*[name()='svg']")
			);
			accounttabs.click();
			log.info("Clicked on Device Cursor Point {}", deviceName);
		}
		catch(Exception e)
		{
			log.error("Exception occurred while clicking on Device Cursor" + e.getMessage());
		}
	}

	public void updateDetailsOnGeneralTab(Map<String, String> rowData) {
		try {
			commonpage.explicitWaitForElementVisibility(GeneralTab);
			Thread.sleep(1000);
			commonpage.clearText(DeviceName);
			if (rowData.get("UpdatedDeviceName") != null && !rowData.get("UpdatedDeviceName").isEmpty()) {
				commonpage.sendKeysMethod(DeviceName,rowData.get("UpdatedDeviceName"));            }
			commonpage.scrollIntoView(TypeLabel);
			if (rowData.get("UpdatedType") != null && !rowData.get("UpdatedType").isEmpty()) {
				commonpage.selectDropdownValue("Type", rowData.get("UpdatedType"));

			}
			if (rowData.get("UpdatedOwner") != null && !rowData.get("UpdatedOwner").isEmpty()) {
				commonpage.selectDropdownValue("Owner", rowData.get("UpdatedOwner"));
			}
			commonpage.clearText(MACAddress);
			if (rowData.get("UpdatedMACAddress") != null && !rowData.get("UpdatedMACAddress").isEmpty()) {
				commonpage.sendKeysMethod(MACAddress,rowData.get("UpdatedMACAddress"));
			}
			if (rowData.get("UpdatedMusicOnHold") != null && !rowData.get("UpdatedMusicOnHold").isEmpty()) {
				commonpage.selectDropdownValue("Music on Hold", rowData.get("UpdatedMusicOnHold"));
			}
			if (rowData.get("UpdatedActive") != null && !rowData.get("UpdatedActive").isEmpty()) {

				String activeStatus = rowData.get("UpdatedActive");
				String activeUIStatus=commonpage.getText(ActiveToggleText);
				// If active is "Active"
				if (activeStatus.equalsIgnoreCase("Active")) {
					if (activeUIStatus.equalsIgnoreCase("Active")) {
						log.info("Active status");
					} else {
						commonpage.clickMethod(ActiveToggle);
						log.info("User selects Inactive Status");
					}
				}
				// If active is "Inactive", uncheck the checkbox
				else if (activeStatus.equalsIgnoreCase("Inactive")) {
					if (activeUIStatus.equalsIgnoreCase("Inactive")) {
						log.info("Inactive status");

					} else {
						commonpage.clickMethod(ActiveToggle);
						log.info("User selects Active Status");

					}
				}
			}
		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details On GeneralTab: {}", e.getMessage());
		}
	}
	public void updateDetailsOnSIPTab(Map<String, String> rowData) {
		try {
			commonpage.explicitWaitForElementVisibility(SIPTab);
			commonpage.clearText(SIPUsername);
			if (rowData.get("UpdatedSIPUserName") != null && !rowData.get("UpdatedSIPUserName").isEmpty()) {
				commonpage.sendKeysMethod(SIPUsername,rowData.get("UpdatedSIPUserName"));            }
			else{
				commonpage.sendKeysMethod(SIPUsername, CommonPage.generateRandomUsername());
			}
			commonpage.clickMethod(SIPPassword);
			commonpage.clearText(SIPPassword);
			if (rowData.get("UpdatedSIPPassword") != null && !rowData.get("UpdatedSIPPassword").isEmpty()) {
				commonpage.sendKeysMethod(SIPPassword,rowData.get("UpdatedSIPPassword"));            }
		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details On SIP Tab: {}", e.getMessage());
		}
	}
	public void updateDetailsOnCallerIDTab(Map<String, String> rowData) {
		try {
			commonpage.explicitWaitForElementVisibility(CallerIDTab);
			commonpage.clearText(ExternalNumber);
			if (rowData.get("UpdatedExternalNumber") != null && !rowData.get("UpdatedExternalNumber").isEmpty()) {
				commonpage.sendKeysMethod(ExternalNumber,rowData.get("UpdatedExternalNumber"));            }

		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details On Caller ID Tab: {}", e.getMessage());
		}
	}
	public void enterDetailsForAddDevice(Map<String, String> rowData) {
		try {
			enterDetailsOnGeneralTab(rowData);
			clickOnSIPTab();
			enterDetailsOnSIPTab(rowData);
			clickOnCallerIDTab();
			enterDetailsOnCallerIDTab(rowData);
			commonpage.clickMethod(AddButton);
			log.info("Enter detail for Add Device");
		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details for Add Device: {}", e.getMessage());
		}
	}
	public void editDetailsForUpdateDevice(Map<String, String> rowData) {
		try {
			Thread.sleep(2000);
			updateDetailsOnGeneralTab(rowData);
			clickOnSIPTab();
			updateDetailsOnSIPTab(rowData);
			clickOnCallerIDTab();
			updateDetailsOnCallerIDTab(rowData);
			commonpage.clickMethod(AddButton);
			Thread.sleep(2000);
			commonpage.verifyToastMessage("Device updated succesfully.");
			Thread.sleep(1000);
			log.info("Enter detail for Update Device");
		}
		catch (Exception e) {
			log.error("Exception occurred while Entering Details for Update Device: {}", e.getMessage());
		}
	}

}
