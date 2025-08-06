package StepDefinition;

import PageRepository.PhoneNumberPage;
import Utility.CommonPage;
import Utility.DriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.bytebuddy.implementation.bytecode.Throw;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.testng.Assert.assertTrue;

public class PhoneNumberStepDefinition {

    private static final Logger log = CommonPage.getLogger(AccountStepDefinition.class);
    private static ExtentReports extentReports;
    private static ExtentTest extentTest;
    WebDriver webDriver;
    CommonPage commonPage;
    PhoneNumberPage phoneNumberPage;
    AccountStepDefinition accountStepDefinition;

    public PhoneNumberStepDefinition(DriverManager drivermanager) {
        this.webDriver = drivermanager.getDriver();
        commonPage = new CommonPage(webDriver);
        phoneNumberPage = new PhoneNumberPage(webDriver);
        accountStepDefinition =new AccountStepDefinition(drivermanager);
    }

    /**
     * landing on listing
     */
    @Given("user clicks on PhoneNumber menu")
    public void user_clicks_on_phone_number_menu() throws InterruptedException {
        try {
            commonPage.clickMethod(phoneNumberPage.PhoneNumberMenu);
            log.info("Clicking on phone number menu");
            ExtentReportListener.logScenarioResult(false, "user clicks on PhoneNumber menu");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user clicks on PhoneNumber menu");
            log.error("Exception at user_clicks_on_PhoneNumber_menu {}", exception.getMessage());
            Hooks.setLastException(exception);
            throw exception;
        }

    }
    @Then("verify PhoneNumber listing page")
    public void verify_phone_number_listing_page() {
        try {
            assertTrue(webDriver.findElement(phoneNumberPage.PhoneNumberListHeading).isDisplayed());
            log.info("verifies phone number listing page landing");
            ExtentReportListener.logScenarioResult(false, "user clicks on PhoneNumber menu");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user clicks on PhoneNumber menu");
            log.error("Exception at landing page of phone number listing {}", exception.getMessage());
            Hooks.setLastException(exception);
            throw exception;
        }

    }

    /**
     * Selection of an_account_from_global_account_dropdown_list
     */
    @Then("User selects an account {string} from global Account dropdown list")
    public void user_selects_an_account_from_global_account_dropdown_list(String account) throws InterruptedException {
        try {
            Thread.sleep(2000);
            commonPage.selectGlobalAccountDropdownValue(account);
            Thread.sleep(3000);
            log.info("verifies User selects an account from global Account dropdown list");
            ExtentReportListener.logScenarioResult(false, "User select the Account globally " + account);
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User select the Account globally " + account);
            log.error(exception.getMessage());
            Hooks.setLastException(exception);
            throw exception;
        }

    }

    /**
     * User clicks on toggle button from Unassigned to Assigned on PhoneNumber listing page
     */
    @Then("User clicks on toggle button from Unassigned to Assigned")
    public void user_clicks_on_toggle_button_from_unassigned_to_assigned() throws InterruptedException {

        try {
            commonPage.clickMethod(phoneNumberPage.PhoneNumberToggleOnListing);
            log.info("Verify User clicks on toggle button from Unassigned to Assigned on PhoneNumber listing page");
            ExtentReportListener.logScenarioResult(false, "User clicks on toggle button from Unassigned to Assigned on PhoneNumber listing page");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User clicks on toggle button from Unassigned to Assigned on PhoneNumber listing page");
            log.error(exception.getMessage());
            Hooks.setLastException(exception);
            throw exception;
        }

    }

    @Then("Verify data in the table content or button {string}")
    public void verify_data_in_the_table_content_or_button(String button) throws InterruptedException {
        try {
            commonPage.verifyButtonOrTextInTable(button);
            log.info("Verified data in the table or button:" + button);

            ExtentReportListener.logScenarioResult(false, "Verified data in the table or button: "  + button);
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "Failed to verify data in the table or button: "+ button);
            log.error("Exception while verifying data in table or button: {}", exception.getMessage());
            Hooks.setLastException(exception);
            throw exception;
        }

    }

    @Then("Verify Phone number Assigned successfully {string}")
    public void verify_phone_number_assigned_successfully(String phoneNumber) throws InterruptedException {
        try {
            Thread.sleep(2000);
            // JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;
            webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()=" +
                            "'" + phoneNumber + "']")).click();
            webDriver.findElement(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"
                    + phoneNumber + "']/following::td[@tabindex='2'][1]//div[1]//*[name()='svg']")).click();
            Thread.sleep(2000);
            commonPage.clickMethod(phoneNumberPage.AssignNumber);
            Thread.sleep(2000);
            commonPage.clickMethod(phoneNumberPage.AssignPopup);
            commonPage.verifyToastMessage("Phone number "+phoneNumber+" is successfully assigned.");
            Thread.sleep(3000);
            assertTrue(true, "Phone number "+phoneNumber+" is successfully assigned.");
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify Phone number Assigned successfully");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify Phone number Assigned successfully");
            log.error(exception.getMessage());
            Hooks.setLastException(exception);
            throw exception;
        }
    }
    @Then("Verify Phone number Unassigned successfully {string}")
    public void verify_phone_number_Unassigned_successfully(String phoneNumber) throws InterruptedException {
        try {
            Thread.sleep(2000);
            // JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;
            webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"+ phoneNumber +"']")).click();
            webDriver.findElement(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + phoneNumber + "']/following::td[@tabindex='2'][1]//div[1]//*[name()='svg']")).click();
            Thread.sleep(2000);
            commonPage.clickMethod(phoneNumberPage.UnAssignNumber);
            commonPage.clickMethod(phoneNumberPage.DeletePopupUnAssign);
            commonPage.verifyToastMessage("Phone number "+phoneNumber+" is successfully unassigned.");
            Thread.sleep(3000);
            assertTrue(true, "Phone number "+phoneNumber+" is successfully unassigned.");
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify Phone number Unassigned successfully");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify Phone number Unassigned successfully");
            log.error(exception.getMessage());
            Hooks.setLastException(exception);
            throw exception;
        }
    }



    @And("User Clicks on Buy Numbers")
    public void User_Clicks_on_Buy_Numbers() throws InterruptedException {
        try {
            Thread.sleep(2000);
            commonPage.clickMethod(phoneNumberPage.BuyNumberButton);
            commonPage.explicitWaitForElementVisibility(phoneNumberPage.AreaCode);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "User Clicks on Buy Numbers");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Clicks on Buy Numbers");
            log.error(e.getMessage());
            Hooks.setLastException(e);
            throw e;
        }
    }
    @And("User enters Area Code and Clicks on Search button {string}")
    public void User_enters_Area_Code_and_Clicks_on_Search_button(String areaCode) throws InterruptedException {
        try {
            commonPage.sendKeysMethod(phoneNumberPage.AreaCode, areaCode);
            commonPage.clickMethod(phoneNumberPage.AreaCodeSearch);
            commonPage.explicitWaitForElementVisibility(phoneNumberPage.AvailableNumbersLabel);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "User enters Area Code and Clicks on Search button");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User enters Area Code and Clicks on Search button");
            log.error(e.getMessage());
            Hooks.setLastException(e);
            throw e;
        }
    }

    @When("User click on the phone numbers {string}")
    public void user_click_on_the_phone_numbers(String phoneNumbersIndex) throws Exception {
        try {
            commonPage.userSelectCheckboxesFromAvailList(phoneNumbersIndex);
            log.info("User selected the phone numbers from avail list ");
            ExtentReportListener.logScenarioResult(false, "User click on the phone numbers ");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User click on the phone numbers");
            log.error(e.getMessage());
            Hooks.setLastException(e);
            throw e;
		}
    }
    @Then("Phone numbers should be in both the Available and Selected Numbers tables")
    public void Phone_numbers_should_be_in_both_the_Available_and_Selected_Numbers_tables() {
        try {

           commonPage.verificationOfValesAvailableInBothTheTablesAfterSelectionOfCheckboxes();
           log.info("Verified Phone numbers should be in both the Available and Selected Numbers tables");
            ExtentReportListener.logScenarioResult(false, "Phone numbers should be in both the Available and Selected Numbers tables");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Phone numbers should be in both the Available and Selected Numbers tables");
            log.error(e.getMessage());
            Hooks.setLastException(e);
            throw e;
        }
    }
    @When("User drag and drop the phone numbers {string} to the Selected Numbers table")
    public void User_drag_and_drop_the_phone_numbers_to_the_Selected_Numbers_table(String phoneNumbersIndex){
        try {
            commonPage.userDragAndDropRecordsToTheSelectedTable(phoneNumbersIndex);
            log.info("User drag and drop the phone numbers to the Selected Numbers table");
            ExtentReportListener.logScenarioResult(false, "User drag and drop the phone numbers  to the Selected Numbers table");
        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User drag and drop the phone numbers  to the Selected Numbers table");
            log.error(e.getMessage());
            Hooks.setLastException(e);
            throw e;
        }
    }
    @Then("Phone numbers should be only in the Selected Numbers table")
    public void phone_numbers_should_be_only_in_the_selected_numbers_table (){
        try {
            commonPage.verificationOfValuesAvailableOnlyInSelectedSectionAfterRecordsDragAndDropDone();
            log.info("Verified records in Selected Numbers table but not in available table");
            ExtentReportListener.logScenarioResult(false, "Phone number is present in the Selected Numbers section, but should only be in the Available Numbers section");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Phone number is present in the Selected Numbers section, but should only be in the Available Numbers section");
            log.error(e.getMessage());
            Hooks.setLastException(e);
            throw e;
        }
    }

    @Then("verify Add and Delete Phone Number")
    public void verify_Add_and_Delete_Phone_Number() throws InterruptedException {
        try {
            // Fetch selected phone numbers
            Set<String> selectedPhoneNumbers = commonPage.fetchValuesFromSelectedList();

            log.info("Fetched selected phone numbers: {}", selectedPhoneNumbers);
            commonPage.clickMethod(phoneNumberPage.AddButton);
            log.info("User clicks on Add Button");
            //  commonPage.verifyToastMessage("phone number pending purchase");
            //  Assert.assertTrue(true, "Toast message verified: phone number pending purchase");
            log.info(selectedPhoneNumbers);
            for (String record : selectedPhoneNumbers) {
                accountStepDefinition.verify_Record_should_be_listed_in_the_dynamic_list("+1" + record);
            }
            Thread.sleep(3000);
            for (String recordfordelete : selectedPhoneNumbers) {
                recordfordelete = "+1" + recordfordelete;
                webDriver.findElement(
                        By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()=" +
                                "'" + recordfordelete + "']")).click();
                webDriver.findElement(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='"
                        + recordfordelete + "']/following::td[@tabindex='1'][1]//div[1]//*[name()='svg']")).click();
                Thread.sleep(2000);
                commonPage.clickMethod(phoneNumberPage.DeleteNumber);
                commonPage.clickMethod(phoneNumberPage.DeletePhoneNumberMessage);
                commonPage.verifyToastMessage("Phone number " + recordfordelete + " is successfully deleted.");
                Assert.assertTrue(true, "Toast message verified: Phone number " + recordfordelete + "+is successfully deleted.");
            }
            ExtentReportListener.logScenarioResult(false, "verify Add and Delete Phone Number");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "verify Add and Delete Phone Number");
            log.error(e.getMessage());
            Hooks.setLastException(e); // Store the exception
            throw e;
        }
    }

    @Then("user uncheck Phone Number in Available Numbers and verify Phone Number is removed from Selected Numbers")
    public void user_uncheck_Phone_Number_in_Available_Numbers_and_verify_Phone_Number_is_removed_from_Selected_Numbers() throws InterruptedException {
        try {
            // Fetch selected phone numbers
            Set<String> selectedPhoneNumbers = commonPage.fetchValuesFromSelectedList();
            log.info("Fetches Phone numbers from selected Numbers: {}", selectedPhoneNumbers);
            JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;
            for (String record : selectedPhoneNumbers) {
                WebElement checkbox = webDriver.findElement(By.xpath("//input[@type='checkbox'][@value="+record+"]"));
                javascriptExecutor.executeScript("arguments[0].click();", checkbox); // Use 'driver' instead of 'WebDriver'

                commonPage.verificationOfValuesAvailableOnlyInAvailableTablesAfterUncheckValuesInAvailableTable(record);
            }
            Thread.sleep(3000);
            ExtentReportListener.logScenarioResult(false, "user uncheck Phone Number in Available Numbers and verify Phone Number is removed from Selected Numbers");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user uncheck Phone Number in Available Numbers and verify Phone Number is removed from Selected Numbers");
            log.error(e.getMessage());
            Hooks.setLastException(e); // Store the exception
            throw e;
        }
    }

    @Then("user Erase Phone Number in selected Numbers and verify Phone Number is removed from Selected Numbers")
    public void user_Erase_Phone_Number_in_selected_Numbers_and_verify_Phone_Number_is_removed_from_Selected_Numbers() throws InterruptedException {
        try {
            // Fetch selected phone numbers
            Set<String> selectedPhoneNumbers = commonPage.fetchValuesFromSelectedList();
            log.info("Fetches Phone numbers from selected Numbers: {}", selectedPhoneNumbers);

            for (String record : selectedPhoneNumbers) {
                commonPage.clickMethod(By.xpath("//*[@class='first-item'][text()='"+record+"']//following::div[@class='cursor-pointer pe-1'][1]"));
                commonPage.verificationOfValuesAvailableOnlyInAvailableTablesAfterUncheckValuesInAvailableTable(record);
                WebElement checkbox = webDriver.findElement(By.xpath("//input[@type='checkbox'][@value="+record+"]"));
                Assert.assertFalse(checkbox.isSelected(), "Checkbox is checked!");
                log.info("verification of checkbox in avail section: {}",checkbox.isSelected());

            }
            Thread.sleep(3000);
            ExtentReportListener.logScenarioResult(false, "user Erase Phone Number in selected Numbers and verify Phone Number is removed from Selected Numbers");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user Erase Phone Number in selected Numbers and verify Phone Number is removed from Selected Numbers");
            log.error(e.getMessage());
            Hooks.setLastException(e); // Store the exception
            throw e;
        }
    }

    @Then("click on select all check box to select all the numbers")
    public void click_on_select_all_check_box_to_select_all_the_numbers() throws InterruptedException {
        try {
            // Fetch selected phone numbers
            commonPage.clickMethod(phoneNumberPage.CheckAllCheckbox);
            Set<String> selectedPhoneNumbers = commonPage.fetchValuesFromSelectedList();
            log.info("Fetches Phone numbers from selected Numbers: {}", selectedPhoneNumbers);

            Thread.sleep(3000);
            ExtentReportListener.logScenarioResult(false, "user clicks on select all check box to select all the numbers");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user not able to clicks on select all check box to select all the numbers");
            log.error(e.getMessage());
            Hooks.setLastException(e); // Store the exception
            throw e;
        }

    }
}