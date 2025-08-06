package StepDefinition;

import PageRepository.AccountPage;
import PageRepository.DevicePage;
import PageRepository.ProfilePage;
import Utility.CommonPage;
import Utility.DriverManager;
import Utility.ExcelReader;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class ProfileStepDefinition {
	private static Logger log = CommonPage.getLogger(ProfileStepDefinition.class);
	private static ExtentReports extentReports;
	private static ExtentTest extentTest;
	WebDriver webDriver;
	CommonPage commonPage;
	ProfilePage profilePage;


	public ProfileStepDefinition(DriverManager drivermanager) {
		webDriver = drivermanager.getDriver();
		commonPage = new CommonPage(webDriver);
		profilePage = new ProfilePage(webDriver);
	}



	@Given("user clicks on Profile image and navigate to Profile screen")
	public void user_clicks_on_profile_image_and_navigate_to_profile_screen() throws InterruptedException {
		try {
			commonPage.explicitWaitForClickableElement(webDriver,webDriver.findElement(profilePage.imageProfileDrop));
			commonPage.clickElementMethod(profilePage.imageProfileDrop);
			commonPage.clickElementMethod(profilePage.profileSetting);
			commonPage.explicitWaitForElementVisibility(profilePage.profilePageHeading);
			Thread.sleep(1000);
			log.info("User Landing into Profile Setting Page");
			Assert.assertTrue(commonPage.isDisplayedMethod(profilePage.profilePageHeading));
			ExtentReportListener.logScenarioResult(false, "user clicks on Profile image and navigate to Profile screen"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "exception user clicks on Profile image and navigate to Profile screen"); // Replace false with actual failure check if necessary
			log.error("Exception during user clicks on Profile image and navigate to Profile screen: {}", exception.getMessage(), exception);
			Hooks.setLastException(exception); // Store the exception
			throw exception; // Optional: re-throw to fail the scenario
		}
	}
	@Then("Verify the Sections on Profile Settings page")
	public void verify_the_sections_on_profile_settings_page() throws InterruptedException {
		try {
			Thread.sleep(2000);
			commonPage.explicitWaitForElementVisibility(profilePage.informationHeading);
			Assert.assertTrue(commonPage.isDisplayedMethod(profilePage.informationHeading));
			log.info("User Verify the Section 'information' on Profile Settings page");
			commonPage.explicitWaitForElementVisibility(profilePage.resetPasswordHeading);
			Assert.assertTrue(commonPage.isDisplayedMethod(profilePage.resetPasswordHeading));
			log.info("User Verify the Section 'ResetPassword' on Profile Settings page");

			ExtentReportListener.logScenarioResult(false, "user Verify the Sections on Profile Settings page"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "exception user Verify the Sections on Profile Settings page"); // Replace false with actual failure check if necessary
			log.error("Exception during user Verify the Sections on Profile Settings page: {}", exception.getMessage(), exception);
			Hooks.setLastException(exception); // Store the exception
			throw exception; // Optional: re-throw to fail the scenario
		}
	}

	@When("User Updates {string} or {string}")
	public void user_updates_or(String FName, String LName) {
		try {
			profilePage.UpdateInformationDetails(FName,LName);
			ExtentReportListener.logScenarioResult(false, "User Update Firstname or Lastname");

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User Update Firstname or Lastname");
			log.error("Exception at User Update Information {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}

	@When("User Updates {string} or {string} or {string}")
	public void user_updates_or_or(String oldpwd, String newpwd, String confirmpwd) {
		try {
			profilePage.UpdatePassword(oldpwd,newpwd,confirmpwd);
			ExtentReportListener.logScenarioResult(false, "User Update password");

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User Update password");
			log.error("Exception at User Update password {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}

	@Then("Verify error message on new password is same as old password")
	public void verify_error_message_on_new_password_is_same_as_old_password()  {
		try {
			commonPage.explicitWaitForElementVisibility(profilePage.errOnSameAsOldPwd);
			String errorMessage = commonPage.getText(profilePage.errOnSameAsOldPwd);
			log.info("user got error message as:"+errorMessage);
			Assert.assertEquals(errorMessage, "New password must be different from the current password");
			ExtentReportListener.logScenarioResult(false, "Verify error message on new password is same as old password"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "Verify error message on new password is same as old password"); // Replace false with actual failure check if necessary
			log.error("Exception at Verify error message on updating the password is same as old password {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}

	}
	@When("User enters {string} or {string} or {string}")
	public void user_enters_or_or(String oldpwd, String newpwd, String confirmpwd) {
		try {
			profilePage.UpdateWithSameOldPassword(oldpwd,newpwd,confirmpwd);
			ExtentReportListener.logScenarioResult(false, "User Update With Same Old Password");

		} catch (Exception exception) {
			// Replace false with actual failure check if necessary
			ExtentReportListener.logScenarioResult(true, "User Update With Same Old Password");
			log.error("Exception at User Update With Same Old Password {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}

	}

	@Then("Verify error message on new password and confirm password are different")
	public void verify_error_message_on_new_password_and_confirm_password_are_different() throws InterruptedException {
		try {
			commonPage.clickMethod(profilePage.oldPwd);
			commonPage.explicitWaitForElementVisibility(profilePage.errOnNewAndConfirmPwdAreDiff);
			String errorMessage = commonPage.getText(profilePage.errOnNewAndConfirmPwdAreDiff);
			log.info("user got error message:"+errorMessage);
			Assert.assertEquals(errorMessage, "Passwords must match");
			ExtentReportListener.logScenarioResult(false, "Verify error message on new password and confirm password are different"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "Verify error message on new password and confirm password are different"); // Replace false with actual failure check if necessary
			log.error("Exception at Verify error message new password and confirm password are different {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}
	@Then("Verify error message on new password is not 12char long")
	public void verify_error_message_on_new_password_is_not_12char_long() throws InterruptedException {
		try {
			commonPage.explicitWaitForElementVisibility(profilePage.errOnPwdLess12Char);
			String errorMessage = commonPage.getText(profilePage.errOnPwdLess12Char);
			log.info("user got error message 12 char long:"+errorMessage);
			Assert.assertEquals(errorMessage, "Password must be at least 12 characters long");
			ExtentReportListener.logScenarioResult(false, "Verify error message on Password is less then 12 characters long"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "Verify error message on Password is less then 12 characters long"); // Replace false with actual failure check if necessary
			log.error("Exception at Verify error message on Password is less then 12 characters long {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}

	@Then("Verify error message on old password is incorrect on update")
	public void verify_error_message_on_old_password_is_incorrect_on_update() throws InterruptedException {
		try{
			Thread.sleep(2000);
			// Click Update button and verify success message
			commonPage.clickMethod(profilePage.restPwdUpdateBtn);
			commonPage.verifyToastMessage("Incorrect username or password.");
			ExtentReportListener.logScenarioResult(false, "Verify  error message on old password is incorrect on update"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "Verify error message on old password is incorrect on update"); // Replace false with actual failure check if necessary
			log.error("Exception occurred while Updating Password: {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
			}

	}
	@Then("Verify the text strike out after user enters strong password with specified combination")
	public void verify_the_text_strike_out_after_user_enters_strong_password_with_specified_combination() throws InterruptedException {
		try{

//			//For text 12 characters long
//			commonPage.sendKeysMethod1(profilePage.newPwd, "Testttt@123456");
//			By spanLocator1 = By.xpath("//span[contains(text(), '12 characters long')]");
//
//			// Wait for the span element to be visible
//			WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
//			WebElement spanElement = wait.until(ExpectedConditions.visibilityOfElementLocated(spanLocator1));
//
//			// Capture the 'class' attribute
//			String classAttribute1 = spanElement.getAttribute("class");
//
//			// Assertion to check if 'class' attribute contains "highlight-strikethrough"
//			if (classAttribute1.equals("highlight-strikethrough")) {
//				System.out.println("PASS: The 'class' attribute contains 'highlight-strikethrough'.");
//			} else {
//				System.out.println("FAIL: The 'class' attribute does not match 'highlight-strikethrough'.");
//			}
			commonPage.sendKeysMethod1(profilePage.newPwd, "Testttt@123456");
			Thread.sleep(2000);
			By spanLocator = By.xpath("//span");

			// Expected texts to verify in each iteration
			String[] expectedTexts = {
					"12 characters long",
					"one number",  // Replace with actual text that appears
					"one symbol",
					"one upper-case letter"
			};

			// Loop through each expected text
			for (String expectedText : expectedTexts) {
				// Wait for the element with the expected text to appear
				WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
				WebElement spanElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//span[contains(text(), '" + expectedText + "')]")));

				// Capture the 'class' attribute
				String attributeName = "class";
				String attributeValue = spanElement.getAttribute(attributeName);

				// Assert that the 'class' attribute is present (not null)
				Assert.assertNotNull(attributeValue, "FAIL: Attribute '" + attributeName + "' is missing from the element with text: '" + expectedText + "'.");

				// Assert that the 'class' attribute contains "highlight-strikethrough"
				String expectedClassValue = "highlight-strikethrough";
				Assert.assertTrue(attributeValue.contains(expectedClassValue),
						"FAIL: Expected '" + attributeName + "' attribute to contain '" + expectedClassValue + "' for text: '" + expectedText + "', but found: '" + attributeValue + "'");

				// Print confirmation for each pass
				System.out.println("PASS: Element with text '" + expectedText + "' has the class '" + expectedClassValue + "' as expected.");
			}
			ExtentReportListener.logScenarioResult(false, "Verify the text strike out after user enters strong password with specified combination"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "Verify the text strike out after user enters strong password with specified combination"); // Replace false with actual failure check if necessary
			log.error("Exception occurred while text strike out: {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}
	}

	@Then("Verify error message on new password is not Strong with Specified business rule")
	public void verify_error_message_on_new_password_is_not_strong_with_specified_business_rule() throws InterruptedException {

		try{
			Thread.sleep(2000);
			// Click Update button and verify success message
			commonPage.explicitWaitForElementVisibility(profilePage.errOnPwdStrong);
			String errorMessage = commonPage.getText(profilePage.errOnPwdStrong);
			log.info("error msg:"+errorMessage);
			Assert.assertEquals(errorMessage, "Password must contain at least one number, one symbol, and one upper-case letter");
			ExtentReportListener.logScenarioResult(false, "Verify error message on new password is not Strong with Specified business rule"); // Replace false with actual failure check if necessary
		} catch (Exception exception) {
			ExtentReportListener.logScenarioResult(true, "Verify error message on new password is not Strong with Specified business rule"); // Replace false with actual failure check if necessary
			log.error("Exception occurred while Updating is not Strong with Specified business rule : {}", exception.getMessage());
			Hooks.setLastException(exception); // Store the exception
			throw exception;
		}

	}
}
