package StepDefinition;

import PageRepository.AccountPage;
import PageRepository.MediaPage;
import Utility.CommonPage;
import Utility.DriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MediaStepDefinition {
	private static final Logger log = CommonPage.getLogger(DeviceStepDefinition.class);
	private static ExtentReports extentReports;
	private static ExtentTest extentTest;
	WebDriver webDriver;
	CommonPage commonPage;
	MediaPage mediaPage;
	AccountPage accountPage;
	AccountStepDefinition accountStepDefinition;

	public MediaStepDefinition(DriverManager drivermanager) {
		this.webDriver = drivermanager.getDriver();
		commonPage = new CommonPage(webDriver);
		mediaPage=new MediaPage(webDriver);
		accountPage=new AccountPage(webDriver);
		accountStepDefinition=new AccountStepDefinition(drivermanager);
	}

	@Given("user clicks on Media Portal menu")
	public void user_clicks_on_Media_Portal_menu() throws InterruptedException {
		try {
			commonPage.clickMethod(mediaPage.MediaMenu);
			ExtentReportListener.logScenarioResult(false, "user clicks on Media Portal menu");
		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "user clicks on Media Portal menu");
			log.error("Exception at user clicks on Media Portal menu {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception; // Optional: re-throw to fail the scenario
		}
	}

	@Then("verify Media Portal listing page")
	public void verify_Media_Portal_listing_page() throws InterruptedException {
		try {
			Assert.assertTrue(webDriver.findElement(mediaPage.MediaText).isDisplayed());
			log.info("User Landing into VoIP User Page");
			Thread.sleep(4000);
			accountPage.clickLoadMoreUntilGone();
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "verify Media Portal listing page");
		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "verify Media Portal listing page");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception; // Optional: re-throw to fail the scenario
		}
	}
	@When("User Clicks Create Media button")
	public void User_Clicks_Create_Media_button() throws InterruptedException {
		try {
			commonPage.clickMethod(mediaPage.CreateMediaButton);
			ExtentReportListener.logScenarioResult(false, "User clicks on create Media Button");
		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User clicks on create Media Button");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception; // Optional: re-throw to fail the scenario
		}
	}
	@When("user enter all the details for Media {string},{string},{string}")
	public void user_enter_all_the_details_for_Media(String accountName, String mediaName ,String fileName) throws AWTException, InterruptedException {
		Thread.sleep(2000);
		try {
			if (accountName != null && !accountName.isEmpty()) {
				commonPage.selectDropdownValue("Account", accountName);
			}
			if (mediaName != null && !mediaName.isEmpty()) {
				commonPage.clearText(mediaPage.MediaName);
				commonPage.sendKeysMethod(mediaPage.MediaName, mediaName);
			}

			// Use JavaScript to find the hidden input[type=file] (if it's present but hidden)
			JavascriptExecutor js = (JavascriptExecutor) webDriver;

			// Find and reveal the hidden input[type=file] element
			js.executeScript("document.querySelector('input[type=file]').style.display='block';");

			// Locate the now visible file input element and upload the file
			WebElement fileInput = webDriver.findElement(By.cssSelector("input[type=file]"));
			fileInput.sendKeys(System.getProperty("user.dir")+"\\src\\main\\resource\\FilesToUpload\\"+fileName);

			// Optionally hide the input back (if needed)
			js.executeScript("document.querySelector('input[type=file]').style.display='none';");
			Thread.sleep(1000);
			ExtentReportListener.logScenarioResult(false, "user enter all details " + mediaName);

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "user enter all details " + mediaName);
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception; // Optional: re-throw to fail the scenario
		}
	}
	@And("User click on the Add Media button")
	public void User_click_on_the_Add_Media_button() throws InterruptedException {
		try {
			commonPage.clickMethod(mediaPage.AddMediaButton);
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "User click on the Add Media button");

		} catch (Exception e) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User click on the Add Media button");
			log.error(e.getMessage());
			Hooks.setLastException(e); // Store the exception
			throw e; // Optional: re-throw to fail the scenario
		}
	}
	@Then("Verify Media saved successfully")
	public void Verify_Media_saved_successfully() {
		try {
			commonPage.verifyToastMessage("Created media successfully.");
			Assert.assertTrue(true, "Toast message verified: Created media successfully.");
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "Verify Media saved successfully");
		} catch (Exception e) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "Verify Media saved successfully");
			log.error(e.getMessage());
			Hooks.setLastException(e); // Store the exception
			throw e;
		}
	}
	@Then("Verify Media Deleted successfully {string}")
	public void Verify_Media_Deleted_successfully(String mediaName) throws InterruptedException {
		try {
			Thread.sleep(2000);
			// JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;
			webDriver.findElement(
					By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()=" +
							"'" + mediaName + "']")).click();
			webDriver.findElement(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"
					+ mediaName + "']/following::td[@tabindex='2'][1]//div[1]//*[name()='svg']")).click();
			Thread.sleep(2000);
			commonPage.clickMethod(mediaPage.DeleteMedia);
			commonPage.clickMethod(mediaPage.DeleteMediaMessage);
			commonPage.verifyToastMessage("Deleted Media successfully.");
			Assert.assertTrue(true, "Toast message verified: Deleted Media successfully.");
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(false, "Verify Media Deleted successfully");

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "Verify Media Deleted successfully");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}
	@When("User clicks on View Details {string},{string},{string}")
	public void user_click_on_view_details(String accountName,String mediaName, String fileName) throws InterruptedException, AWTException {
		try {
			accountPage.clickLoadMoreUntilGone();
			boolean mediaFound = accountPage.checkIfAccRecordExistsInDynamicTable(mediaName);
			Thread.sleep(2000);
			if (mediaFound) {
				Assert.assertTrue(true, "Media found: " + mediaName);
			} else {
				User_Clicks_Create_Media_button();
				user_enter_all_the_details_for_Media(accountName, mediaName,fileName);
				User_click_on_the_Add_Media_button();
				Verify_Media_saved_successfully();
				accountStepDefinition.verify_AccRecord_should_be_listed_in_the_dynamic_list(mediaName);

			}
			Thread.sleep(2000);
			// Click on the account name in the table
			WebElement mediaElement = webDriver.findElement(
					By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + mediaName + "']")
			);
			mediaElement.click();
			log.info("Clicked on Media {}", mediaName);
			WebElement MediaTabs = webDriver.findElement(
					By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"+ mediaName + "']/following::td[@tabindex='2'][1]//div[1]//*[name()='svg']")
			);
			MediaTabs.click();
			log.info("Clicked on Media Cursor Point {}", mediaName);
			Thread.sleep(2000);
			commonPage.clickMethod(accountPage.ViewAccount);
			// Replace false with actual failure check if necessary
			Thread.sleep(2000);
			ExtentReportListener.logScenarioResult(false, "User Click on View Details");

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User Click on View Details");
			log.error(exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}
	@Then("verify Media Details {string},{string},{string}")
	public void verify_Media_Details(String accountName, String mediaName, String fileName) throws Exception {
		try {
			Thread.sleep(5000);

			WebElement accountElement = webDriver.findElement(By.cssSelector("div.select__single-value.select__single-value--is-disabled.css-olqui2-singleValue"));
			String actualAccountName = accountElement.getText();
			String actualMediaName = commonPage.getValue(mediaPage.MediaName); // Replace with actual locator
			String actualFileName = commonPage.getValue(mediaPage.FileName);

			if (accountName != null && !accountName.isEmpty()) {
				if (accountName.equals(actualAccountName)) {
					log.info("verified Account Name");
				} else {
					throw new Exception("Account Name does not match. Expected: " + accountName + ", Actual: " + actualAccountName);
				}
			}

			if (mediaName != null && !mediaName.isEmpty()) {
				if (mediaName.equals(actualMediaName)) {
					log.info("verified Media Name");
				} else {
					throw new Exception("Media Name does not match. Expected: " + mediaName + ", Actual: " + actualMediaName);
				}
			}

			if (fileName != null && !fileName.isEmpty()) {
				if (fileName.equals(actualFileName)) {
					log.info("verified File Name");
				} else {
					throw new Exception("File does not match. Expected: " + fileName + ", Actual: " + actualFileName);
				}
			}
			ExtentReportListener.logScenarioResult(false, "verify Media Details");

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "verify Media Details");
			log.error(exception.getMessage());
			// Rethrow the exception to fail the test and stop execution
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}
}
