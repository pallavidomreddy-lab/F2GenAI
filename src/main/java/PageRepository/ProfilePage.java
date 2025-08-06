package PageRepository;

import Utility.CommonPage;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage {

	WebDriver webDriver;
	private static Logger log = CommonPage.getLogger(ProfilePage.class);
	CommonPage commonpage;

	public ProfilePage(WebDriver webDriver) {
		this.webDriver = webDriver;
		commonpage = new CommonPage(this.webDriver);
	}

	public By imageProfileDrop = By.xpath("//*[@class='fallback-text']");
	public By profileSetting = By.xpath("//*[contains(text(),'Profile Setting')]");
	public By profilePageHeading = By.xpath("//h1[normalize-space()='Profile Settings']");
	public By informationHeading = By.xpath("//h1[normalize-space()='Information']");
	public By resetPasswordHeading = By.xpath("//h1[normalize-space()='Reset Password']");
	public By fName = By.xpath("//input[@name='first_name']");
	public By lName = By.xpath("//input[@name='last_name']");
	public By infoUpdateBtn = By.xpath("//div[@class='mx-0 px-0 mt-md-3 row']//button[@type='submit'][normalize-space()='Update']");
	public By oldPwd = By.xpath("//input[@name='oldPassword']");
	public By newPwd = By.xpath("//input[@name='newPassword']");
	public By confirmPwd = By.xpath("//input[@name='confirmPassword']");
	public By restPwdUpdateBtn = By.xpath("//div[@class='mx-0 px-0 mt-5 mb-md-5 mb-2 row']//button[@type='submit'][normalize-space()='Update']");
	public By errOnSameAsOldPwd = By.xpath("//span[text()='New password must be different from the current password']");
	public By errOnNewAndConfirmPwdAreDiff = By.xpath("//span[text()='Passwords must match']");
	public By errOnPwdLess12Char = By.xpath("//span[text()='Password must be at least 12 characters long']");
	public By errOnPwdStrong = By.xpath("//span[text()='Password must contain at least one number, one symbol, and one upper-case letter']");



	public void UpdateInformationDetails(String firstname, String lastname) {
		try {
			// Update Account Name if provided
			if (firstname != null && !firstname.isEmpty()) {
				commonpage.clearText(fName);
				boolean isClearedAccountName = commonpage.clearText(fName);
				if (isClearedAccountName) {
					commonpage.sendKeysMethod(fName, firstname);
				} else {
					throw new RuntimeException("Failed to clear the  Fname field.");
				}
			}
			Thread.sleep(2000);

			if (lastname != null && !lastname.isEmpty()) {

				commonpage.clearText(lName);
				boolean isClearedAccountName = commonpage.clearText(lName);
				if (isClearedAccountName) {

					commonpage.sendKeysMethod(lName, lastname);
				} else {
					throw new RuntimeException("Failed to clear the  Lname field.");
				}
			}
			Thread.sleep(2000);
			// Click Update button and verify success message
			commonpage.clickMethod(infoUpdateBtn);
			commonpage.verifyToastMessage("Profile Information Updated Successfully.");
			webDriver.navigate().refresh();
			log.info("Page refreshed");
			Thread.sleep(3000);
		} catch (Exception e) {
			log.error("Exception occurred while Updating Profile Details: {}", e.getMessage());
		}
	}

	public void UpdatePassword(String oldpassowrd, String newpassowrd, String confirmpassword) {
		try {
			// Update Account Name if provided
			if (oldpassowrd != null && !oldpassowrd.isEmpty()) {

				commonpage.clearText(oldPwd);
				boolean isClearedAccountName = commonpage.clearText(oldPwd);
				if (isClearedAccountName) {

					commonpage.sendKeysMethod(oldPwd, oldpassowrd);
				} else {
					throw new RuntimeException("Failed to clear the oldpassowrd field.");
				}
			}
			Thread.sleep(2000);

			if (newpassowrd != null && !newpassowrd.isEmpty()) {

				commonpage.clearText(newPwd);
				boolean isClearedAccountName = commonpage.clearText(newPwd);
				if (isClearedAccountName) {

					commonpage.sendKeysMethod(newPwd, newpassowrd);
				} else {
					throw new RuntimeException("Failed to clear the newpassowrd field.");
				}
			}
			if (confirmpassword != null && !confirmpassword.isEmpty()) {

				commonpage.clearText(confirmPwd);
				boolean isClearedAccountName = commonpage.clearText(confirmPwd);
				if (isClearedAccountName) {

					commonpage.sendKeysMethod(confirmPwd, confirmpassword);
				} else {
					throw new RuntimeException("Failed to clear the  confirmpassword field.");
				}
				//confirmPwd
			}
			Thread.sleep(2000);
			// Click Update button and verify success message
			commonpage.clickMethod(restPwdUpdateBtn);
			commonpage.verifyToastMessage("Password Updated Successfully.");
			webDriver.navigate().refresh();
			log.info("Page refreshed");
			Thread.sleep(2000);
		} catch (Exception e) {
			log.error("Exception occurred while Updating Password: {}", e.getMessage());
		}
	}

	public void UpdateWithSameOldPassword(String oldpassword, String newpassword, String confirmpassword) {
		try {
			// Update Account Name if provided
			if (oldpassword != null && !oldpassword.isEmpty()) {

				commonpage.clearText(oldPwd);
				boolean isClearedAccountName = commonpage.clearText(oldPwd);
				if (isClearedAccountName) {

					commonpage.sendKeysMethod(oldPwd, oldpassword);
				} else {
					throw new RuntimeException("Failed to clear the old password field.");
				}
			}
			Thread.sleep(2000);

			if (newpassword != null && !newpassword.isEmpty()) {

				commonpage.clearText(newPwd);
				boolean isClearedAccountName = commonpage.clearText(newPwd);
				if (isClearedAccountName) {

					commonpage.sendKeysMethod(newPwd, newpassword);
				} else {
					throw new RuntimeException("Failed to clear the new password field.");
				}
			}
			if (confirmpassword != null && !confirmpassword.isEmpty()) {

				commonpage.clearText(confirmPwd);
				boolean isClearedAccountName = commonpage.clearText(confirmPwd);
				if (isClearedAccountName) {

					commonpage.sendKeysMethod(confirmPwd, confirmpassword);
				} else {
					throw new RuntimeException("Failed to clear the  confirm password field.");
				}
				//confirmPwd
			}
			Thread.sleep(2000);
		} catch (Exception e) {
			log.error("Exception occurred while Updating With Same Old Password: {}", e.getMessage());
		}
	}

}