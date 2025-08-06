package PageRepository;

import StepDefinition.ExtentReportListener;
import Utility.CommonPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class VoIPUserPage {
	WebDriver webDriver;
	CommonPage commonPage;
	AccountPage accountPage;
	WebDriverWait webDriverWait;
	private static Logger log = LogManager.getLogger(VoIPUserPage.class);

	public VoIPUserPage(WebDriver webDriver) {
		this.webDriver = webDriver;
		commonPage = new CommonPage(this.webDriver);
		accountPage=new AccountPage(webDriver);
		// new code
	}

	public By vOIPUserMenu = By.xpath("//div[text()='VoIP User']");
	public By VoipUserText= By.xpath("//h1[text()='VoIP User Portal']");
	public By CreateUserButton = By.xpath("//div[@class='header-text-container']//following::button[1]");
	public By VoipUserId = By.xpath("//input[@label='Voip User ID']");
	public By FirstName = By.xpath("//input[@name='first_name']");
	public By LastName = By.xpath("//input[@name='last_name']");
	public By Email = By.xpath("//input[@name='email']");
	public By Extension = By.xpath("//input[@name='presence_id']");
	public By ActiveToggle = By.xpath("//*[text()='Music on Hold']//following::div[@class='switch-handle'][1]");
	public By NotVerifiedToggle = By.xpath("//*[text()='Music on Hold']//following::div[@class='switch-handle'][2]");
	public By ActiveToggleText = By.xpath("//*[text()='Music on Hold']//following::div[@class='switch-handle'][1]//following::span[1]");
	public By NotVerifiedToggleText = By.xpath("//*[text()='Music on Hold']//following::div[@class='switch-handle'][2]//following::span[1]");
	public By DeleteUser = By.xpath("//span[text()='Delete User']");
	public By DeleteUserMessage = By.xpath("//button[@type='button'][text()='Delete']");
	public  By MusicOnHoldText=By.xpath("//label[text()='Music on Hold']");
	public By Account= By.xpath("//input[@label='Account']");
	public By MusicOnHold= By.xpath("//input[@name='music_on_hold']");
	public By MusicOnHoldDrop= By.xpath("//div[@class='music-on-hold-select']//div[@class='select__indicator select__dropdown-indicator css-1xc3v61-indicatorContainer']");
	public By MusicOnHoldDropdown=  By.xpath("//div[@class='select_menu css-1nmdiq5-menu']");

	public boolean checkIfVoipUserExistsInDynamicTable(String Record) {
		try {
			//Find all elements that match the XPath
			List<WebElement> webDriverElements = webDriver.findElements(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='3']//div"));
			//Iterate through the list and check if the account name exists
			for (WebElement element : webDriverElements) {
				log.info("Element:{}", element.getText());
				if (element.getText().trim().equals(Record)) {
					return true;  // Account name found
				}
			}
			return false;  // Account name not found
		} catch (Exception exception) {
			log.error("Exception occurred: ", exception.getMessage());
			return false;
		}
	}
	public void clickOnVoipUserCursorPoint(String Email) {
		try {
			Thread.sleep(2000);
			// Click on the account name in the table
			WebElement accounttabs = webDriver.findElement(
					By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='3']//div[text()='"+ Email + "']/following::td[@tabindex='6'][1]//div[1]//*[name()='svg']")
			);
			Thread.sleep(2000);
			accounttabs.click();
			Thread.sleep(2000);
			log.info("Clicked on Account Cursor Point {}", Email);
		}
		catch(Exception e)
		{
			log.error("Exception occurred while clicking on Account Cursor" + e.getMessage());
		}
	}

	public void UpdatevoipuserDetails(String account,String firstName, String lastName, String email, String extension, String timezone, String musicOnHold, String active, String notVerified){
		try{
			if (account != null && account.isEmpty()) {
				commonPage.selectDropdownValue("Account", account);
			}
			if (firstName != null && firstName.isEmpty()) {
				commonPage.clearText(FirstName);
				commonPage.sendKeysMethod(FirstName, firstName);
			}
			if (lastName != null && !lastName.isEmpty()) {
				commonPage.clearText(LastName);
				commonPage.sendKeysMethod(LastName, lastName);
			}
			if (email != null && !email.isEmpty()) {
				commonPage.clearText(Email);
				commonPage.sendKeysMethod(Email, email);
			}
			else{
				commonPage.sendKeysMethod(Email, CommonPage.generateRandomEmail());
			}
			commonPage.scrollIntoView(Extension);
			if (extension != null && !extension.isEmpty()) {
				commonPage.clearText(Extension);
				commonPage.sendKeysMethod(Extension,extension);
			}
			if (timezone != null && !timezone.isEmpty()) {
				accountPage.selectTimeZoneValue(timezone);
			}
			// commonPage.scrollIntoView(voIPUserPage.MusicOnHoldText);
			if (musicOnHold != null && !musicOnHold.isEmpty()) {
				Thread.sleep(1000);
				commonPage.selectDropdownValue("Music on Hold",musicOnHold);
			}
			Thread.sleep(1000);
			if (active != null && !active.isEmpty()) {
				String activeUIStatus = commonPage.getText(ActiveToggleText);
				// If active is "Active"
				if (active.equalsIgnoreCase("Active")) {
					if (activeUIStatus.equalsIgnoreCase("Active")) {
						log.info("Active status");
					} else {
						commonPage.clickMethod(ActiveToggle);
						log.info("User selects Inactive Status");
					}
				}
				// If active is "Inactive", uncheck the checkbox
				else if (active.equalsIgnoreCase("Inactive")) {
					if (activeUIStatus.equalsIgnoreCase("Inactive")) {
						log.info("Inactive status");

					} else {
						commonPage.clickMethod(ActiveToggle);
						log.info("User selects Active Status");
					}
				}
			}
			Thread.sleep(1000);
			if (notVerified != null && !notVerified.isEmpty()) {
				String notVerifiedUIStatus = commonPage.getText(NotVerifiedToggleText);
				// If active is "Active"
				if (notVerified.equalsIgnoreCase("Not verified")) {
					if (notVerifiedUIStatus.equalsIgnoreCase("Not verified")) {
						log.info("Not verified status");
					} else {
						commonPage.clickMethod(NotVerifiedToggle);
						log.info("User selects Not Verified Status");
					}
				}
				// If active is "Inactive", uncheck the checkbox
				else if (notVerified.equalsIgnoreCase("Verified")) {
					if (notVerifiedUIStatus.equalsIgnoreCase("Verified")) {
						log.info("Verified status is selected");

					} else {
						commonPage.clickMethod(NotVerifiedToggle);
						log.info("User selects Verified Status");
					}
				}
			}
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "user enter all details for " + Email);
		}
		catch (Exception e) {
			log.error("Exception occurred while Updating Account Details: {}", e.getMessage());
		}
	}



}
