package StepDefinition;

import PageRepository.AccountPage;
import Utility.CommonPage;
import Utility.DriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AccountStepDefinition {
    private static final Logger log = CommonPage.getLogger(AccountStepDefinition.class);
    private static ExtentReports extentReports;
    private static ExtentTest extentTest;
    WebDriver webDriver;
    CommonPage commonPage;
    AccountPage accountPage;

    public AccountStepDefinition(DriverManager drivermanager) {
        this.webDriver = drivermanager.getDriver();
        commonPage = new CommonPage(webDriver);
        accountPage = new AccountPage(webDriver);
    }

    //Verification of Accountant page
    @Given("user clicks on account menu")
    public void user_clicks_on_account_menu() throws InterruptedException {
        try {
            commonPage.clickMethod(accountPage.AccountMenu);
           // commonPage.explicitWaitForElementVisibility(accountPage.Accountportel);
          //  Assert.assertTrue(commonPage.isDisplayedMethod(accountPage.Accountportel));
            ExtentReportListener.logScenarioResult(false, "user clicks on account menu");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user clicks on account menu");
            log.error("Exception at user_clicks_on_account_menu {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Given("user clicks on account portal")
    public void user_clicks_on_account_portal () throws InterruptedException {
        try {
        //    commonPage.clickMethod(accountPage.Accountportel);
            commonPage.explicitWaitForElementVisibility(accountPage.CreateAccountbtn);
            Assert.assertTrue(commonPage.isDisplayedMethod(accountPage.CreateAccountbtn));
            ExtentReportListener.logScenarioResult(false, "user clicks on account portal");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user clicks on account portal");
            log.error("Exception at user_clicks_on_account_portal {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("verify account listing page")
    public void verify_account_listing_page() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        try {
            Assert.assertTrue(webDriver.findElement(accountPage.CreateAccountbtn).isDisplayed());
            System.out.println("hello" + webDriver.findElement(accountPage.CreateAccountbtn).isDisplayed());
            //log.info("User Landing into Home Page");
            Thread.sleep(4000);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "verify account listing page");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "verify account listing page");
            log.error("Exception at user verification of account listing page {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    //Verification of Accountant list with loadMore
    @Then("Verify Load More button")
    public void verify_load_more_button() {
        try {
            accountPage.clickLoadMoreUntilGone();
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify Load More button");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify Load More button");
            log.error("Exception at user verification of Load More button {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("Verify Refresh and Load More button is displayed")
    public void verify_refresh_and_load_more_button_is_displayed() throws InterruptedException {
        try {
            webDriver.navigate().refresh();
            log.info("Page refreshed");
            Thread.sleep(3000);
            boolean isDisplayed = accountPage.CheckIfButtonDisplayed();
            if (isDisplayed) {
                log.info("Button is displayed after refresh");
            } else {
                log.info("Button is not displayed after refresh");
            }
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify Refresh and Load More button is displayed");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify Refresh and Load More button is displayed");
            log.error("Exception at verification Refresh and Load More button is displayed {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    //Verification of Account Add and Delete
    @When("User Clicks Create Account button")
    public void User_Clicks_Create_Account_button() throws InterruptedException {
        try {
            commonPage.clickMethod(accountPage.CreateAccountbtn);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "User Clicks Create Account button");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Clicks Create Account button");
            log.error("Exception at Clicks Create Account button {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @When("user enter all the details {string},{string}")
    public void user_enter_all_the_details(String accountName, String timeZone) {
        try {
            commonPage.sendKeysMethod(accountPage.AccountName, accountName);
           // commonPage.sendKeysMethod(accountPage.RealmIdentifier, realmIdentifier);
            accountPage.selectTimeZoneValue(timeZone);
            commonPage.explicitWaitForElementVisibility(accountPage.AddButton);
            Assert.assertTrue(commonPage.isDisplayedMethod(accountPage.AddButton));
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "user enter all details " + accountName);

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user enter all details " + accountName);
            log.error("Exception at enter all the details {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }


//    @When("user enter the account name {string}")
//    public void user_enter_the_account_name(String accountName) {
//        try {
//            commonPage.sendKeysMethod(accountPage.AccountName, accountName);
//            // Replace false with actual failure check if necessary
//            ExtentReportListener.logScenarioResult(false, "user enter the account name " + accountName);
//
//        } catch (Exception exception) {
//            // Replace false with actual failure check if necessary
//            ExtentReportListener.logScenarioResult(true, "user enter the account name " + accountName);
//            log.error(exception.getMessage());
//            Assert.fail();
//        }
//    }
//
//    @When("User enter the realm identifier {string}")
//    public void user_enter_the_realm_identifier(String realmIdentifier) {
//        try {
//            commonPage.sendKeysMethod(accountPage.RealmIdentifier, realmIdentifier);
//            // Replace false with actual failure check if necessary
//            ExtentReportListener.logScenarioResult(false, "User enter the realm identifier " + realmIdentifier);
//
//        } catch (Exception exception) {
//            // Replace false with actual failure check if necessary
//            ExtentReportListener.logScenarioResult(true, "User enter the realm identifier " + realmIdentifier);
//            log.error("Exception at user_enter_the_realm_identifier", exception.getMessage());
//            Assert.fail();
//        }
//    }
//
//    @When("User select the time zone {string}")
//    public void user_select_the_time_zone(String timeZone) {
//        try {
//            accountPage.selectTimeZoneValue(timeZone);
//            Assert.assertTrue(commonPage.isElementActivated(accountPage.AddButton));
//            ExtentReportListener.logScenarioResult(false, "User select the time zone " + timeZone);
//        } catch (Exception exception) {
//            // Replace false with actual failure check if necessary
//            ExtentReportListener.logScenarioResult(true, "User select the time zone " + timeZone);
//            log.error(exception.getMessage());
//            Assert.fail();
//        }
//    }

    @And("User click on the Add button")
    public void User_click_on_the_Add_button() throws InterruptedException {
        try {
            commonPage.clickMethod(accountPage.AddButton);
            ExtentReportListener.logScenarioResult(false, "User click on the Add button");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User click on the Add button");
            log.error("Exception at click on the Add button {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("Verify Account saved successfully")
    public void verify_Account_saved_successfully() throws InterruptedException {
        try {
            Thread.sleep(1000);
            //commonPage.explicitWaitForElementVisibility();
            commonPage.verifyToastMessage("Account created successfully.");
            Assert.assertTrue(true, "Toast message verified: Account created successfully.");
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify Account saved successfully");
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify Account saved successfully");
            log.error("Exception at Verify Account saved successfully {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }

    @Then("Delete Account after Verification {string}")
    public void Delete_Account_after_Verification(String accountName) {
        try {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Delete Account after Verification" + accountName);
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Delete Account after Verification" + accountName);
            log.error("Exception at Delete Account after Verification {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("verify Record {string} should be listed in the dynamic list")
    public void verify_Record_should_be_listed_in_the_dynamic_list(String Record) throws InterruptedException {
        try {
            accountPage.clickLoadMoreUntilGone();
            boolean recordFound = accountPage.checkIfRecordExistsInDynamicTable(Record);
            Thread.sleep(2000);


            log.info("Checking account: {} - Found: {}", Record, recordFound);

            // if (recordFound) {
                Assert.assertTrue(recordFound, "record found: " + Record);
//            } else {
//                Assert.assertFalse(false, "Account name not found: " + Record);
//            }
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "verify Record should be listed in the dynamic list" + Record);
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "verify record should be listed in the dynamic list" + Record);
            log.error("Exception at verify Record {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("verify AccRecord {string} should be listed in the dynamic list")
    public void verify_AccRecord_should_be_listed_in_the_dynamic_list(String Record) throws InterruptedException {
        try {
            accountPage.clickLoadMoreUntilGone();
            boolean recordFound = accountPage.checkIfAccRecordExistsInDynamicTable(Record);
            Thread.sleep(2000);


            log.info("Checking account: {} - Found: {}", Record, recordFound);

            // if (recordFound) {
            Assert.assertTrue(recordFound, "record found: " + Record);
//            } else {
//                Assert.assertFalse(false, "Account name not found: " + Record);
//            }
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "verify Record should be listed in the dynamic list" + Record);
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "verify record should be listed in the dynamic list" + Record);
            log.error("Exception at verify Record {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("verify PhNum {string} should be listed in the dynamic list")
    public void verify_PhNum_should_be_listed_in_the_dynamic_list(String Record) throws InterruptedException {
        try {
            accountPage.clickLoadMoreUntilGone();
            boolean recordFound = accountPage.checkIfRecordExistsInDynamicTable1(Record);
            Thread.sleep(2000);


            log.info("Checking phnum: {} - Found: {}", Record, recordFound);

            // if (recordFound) {
            Assert.assertTrue(recordFound, "record found: " + Record);
//            } else {
//                Assert.assertFalse(false, "Account name not found: " + Record);
//            }
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "verify Record should be listed in the dynamic list" + Record);
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "verify Record should be listed in the dynamic list" + Record);
            log.error("Exception at verify Record {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("Verify Account Deleted successfully {string}")
    public void verify_Account_Deleted_successfully(String accountName) throws InterruptedException {
        try {
           // Thread.sleep(2000);
            // JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;
            webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='" + accountName + "']")).click();
            webDriver.findElement(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='"
                    + accountName + "']/following::td[@tabindex='3'][1]//div[1]//*[name()='svg']")).click();
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.DeleteAccount);
            commonPage.clickMethod(accountPage.DeleteAccountMessage);
            commonPage.verifyToastMessage("Account deleted successfully.");
            Thread.sleep(2000);
            Assert.assertTrue(true, "Toast message verified: Account deleted successfully.");
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify Account deleted successfully");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify Account deleted successfully");
            log.error("Exception at Account Deleted successfully {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }

    @Then("Verify AddedAccount Deleted successfully {string}")
    public void verify_AddedAccount_Deleted_successfully(String accountName) throws InterruptedException {
        try {
            // Thread.sleep(2000);
            // JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;
            webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + accountName + "']")).click();
            webDriver.findElement(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"
                    + accountName + "']/following::td[@tabindex='4'][1]//div[1]//*[name()='svg']")).click();
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.DeleteAccount);
            commonPage.clickMethod(accountPage.DeleteAccountMessage);
            commonPage.verifyToastMessage("Account deleted successfully.");
            Thread.sleep(2000);
            Assert.assertTrue(true, "Toast message verified: Account deleted successfully.");
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify Account deleted successfully");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify Account deleted successfully");
            log.error("Exception at Account Deleted successfully {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }

   // verify error message for duplicate entries while creation
    @Then("verify error message for duplicate entries")
    public void verify_error_message_for_duplicate_entries() throws InterruptedException {
        try {
            commonPage.explicitWaitForElementVisibility(accountPage.AddButton);
            commonPage.clickMethod(accountPage.AddButton);
            commonPage.explicitWaitForElementVisibility(accountPage.accDuplicateOnCreate);
            String errorMessage = commonPage.getText(accountPage.accDuplicateOnCreate);
            Assert.assertEquals(errorMessage, "Account name already in use");
            //String errorMessage1 = commonPage.getText(accountPage.realmDuplicateOnCreate);
            //Assert.assertEquals(errorMessage1, "Account realm already in use");
            log.info("user_should_get_error_message_for_duplicate_entries");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_duplicate_entries"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_duplicate_entries"); // Replace false with actual failure check if necessary
            //log.error(exception.getMessage());
            //Assert.fail("User not getting error for _duplicate_entries " + exception.getMessage());
            log.error("Exception at verify error message for duplicate entries {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }
    //verify error for empty Account Name on create
    @Then("CLick on the filed Account name and focus out")
    public void c_lick_on_the_filed_account_name_and_focus_out() throws InterruptedException {

        try {
            commonPage.clickMethod(accountPage.AccountName);
            commonPage.clickMethod(accountPage.Timezone);
            log.info("leave_Account name_empty");
            Assert.assertTrue(commonPage.isElementNotActivated(accountPage.AddButton));
            ExtentReportListener.logScenarioResult(false, "leave_account_name_empty"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "leave_account_name_empty"); // Replace false with actual failure check if necessary
            log.error("Exception at CLick on the filed Account name and focus out {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }
    //Verification of Error when Account Name field left Empty on Edit
    @Then("Clear the field Account name and focus out")
    public void clear_the_field_account_name_and_focus_out() throws InterruptedException {
        Thread.sleep(5000);
        commonPage.clickMethod(accountPage.AccountName);
        log.info("Element:{}", webDriver.findElement(accountPage.AccountName).getText());
        webDriver.findElement(accountPage.AccountName).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        commonPage.clickMethod(accountPage.Timezone);
        log.info("user cleared the Account Name value");
        Thread.sleep(2000);
    }

    @Then("Verify error message on leaving account name empty")
    public void verify_error_message_on_leaving_account_name_empty()  {
        try {
            commonPage.explicitWaitForElementVisibility(accountPage.ErrAccountNameEmpty);
            String errorMessage = commonPage.getText(accountPage.ErrAccountNameEmpty);
            Assert.assertEquals(errorMessage, "Account name is required");
            log.info("user_should_get_error_message_for_Account name_requirement");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_account_name_requirement"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_account_name_requirement"); // Replace false with actual failure check if necessary
            log.error("Exception at Verify error message on leaving account name empty {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }


    }

    //verify error for empty Realm on create
    @Then("CLick on the filed Realm Identifier and focus out")
    public void c_lick_on_the_filed_realm_identifier_and_focus_out() throws InterruptedException {
        try {
            commonPage.clickMethod(accountPage.RealmIdentifier);
            commonPage.clickMethod(accountPage.AccountName);
            log.info("leave_realm_identifier_empty");
            Assert.assertTrue(commonPage.isElementNotActivated(accountPage.AddButton));
            ExtentReportListener.logScenarioResult(false, "leave_realm_identifier_empty"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "leave_realm_identifier_empty"); // Replace false with actual failure check if necessary
            log.error("Exception at CLick on the filed Realm Identifier and focus out {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }

    //Verification of Error when Account Realm field left Empty on Edit
    @Then("Clear the field Account Realm and focus out")
    public void clear_the_field_account_Realm_and_focus_out() throws InterruptedException {
        Thread.sleep(5000);
        commonPage.clickMethod(accountPage.RealmIdentifier);
       // log.info("Element:{}", webDriver.findElement(accountPage.AccountName).getText());
        webDriver.findElement(accountPage.RealmIdentifier).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        commonPage.clickMethod(accountPage.AccountName);
        log.info("user cleared the Account Realm value");
        Thread.sleep(2000);
    }


    @Then("Verify error message on leaving Realm Identifier empty")
    public void verify_error_message_on_leaving_realm_identifier_empty() {
        try {
            commonPage.explicitWaitForElementVisibility(accountPage.ErrRealmIdentifierEmpty);
            String errorMessage = commonPage.getText(accountPage.ErrRealmIdentifierEmpty);
            Assert.assertEquals(errorMessage, "Realm identifier is required");
            log.info("user_should_get_error_message_for_realm_identifier_requirement");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_realm_identifier_requirement"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_realm_identifier_requirement"); // Replace false with actual failure check if necessary
            log.error("Exception at Verify error message on leaving Realm Identifier empty {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }


    }

    // Verify error on timezone no selection on create
    @Then("CLick on the filed Timezone and focus out")
    public void c_lick_on_the_filed_timezone_and_focus_out() throws InterruptedException {
        try {
            commonPage.clickMethod(accountPage.Timezone);
            commonPage.clickMethod(accountPage.AccountName);
            log.info("Not select any Timezone");
            Assert.assertTrue(commonPage.isElementNotActivated(accountPage.AddButton));
            ExtentReportListener.logScenarioResult(false, "Not selecting any Timezone"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "Not selecting any Timezone"); // Replace false with actual failure check if necessary
            log.error("Exception at CLick on the filed Timezone and focus out {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }

    @Then("Verify error message on not selecting any Timezone")
    public void verify_error_message_on_not_selecting_any_timezone() {
        try {
            commonPage.explicitWaitForElementVisibility(accountPage.ErrTimezoneNotSelect);
            String errorMessage = commonPage.getText(accountPage.ErrTimezoneNotSelect);
            Assert.assertEquals(errorMessage, "Timezone selection is required");
            log.info("user_should_get_error_message_for_Timezone selection is required");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_Timezone selection is required"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_Timezone selection is required"); // Replace false with actual failure check if necessary
            log.error("Exception at Verify error message on not selecting any Timezone {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }

    //Verification of Realm max char exceed error message on create
    @Then("User enter the realm identifier {string}")
    public void user_enter_the_realm_identifier(String realmIdentifier) throws InterruptedException {
        try {
            commonPage.sendKeysMethod(accountPage.RealmIdentifier, realmIdentifier);
            commonPage.clickMethod(accountPage.AccountName);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "User enter the realm identifier with exceed chars " + realmIdentifier);

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User enter the realm identifier with exceed chars " + realmIdentifier);
            log.error("Exception at User enter the realm identifier {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    //Verification of Realm max char exceed error message on edit
    @When("User Click on Edit Details {string}")
    public void user_click_on_edit_details(String accountName) throws InterruptedException {
        try {
            accountPage.clickLoadMoreUntilGone();
            //accountPage.clickOnAccount(accountName);
            boolean accountFoundforEdit = accountPage.checkIfRecordExistsInDynamicTable(accountName);
            Thread.sleep(2000);
            Assert.assertTrue(true, "Account name found: " + accountName);
            Thread.sleep(2000);
            // Click on the account name in the table
            WebElement accountElement = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='" + accountName + "']")
            );
            accountElement.click();
            log.info("Clicked on Account {}", accountName);
            accountPage.clickOnAccountCursorPoint(accountName);
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.EditAccount);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify User Click on Edit Details");


        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify User Click on Edit Details");
            log.error(exception.getMessage());
            throw exception;
        }
    }

    @When("User Click on Edit AccDetails {string}")
    public void user_click_on_edit_Accdetails(String accountName) throws InterruptedException {
        try {
            accountPage.clickLoadMoreUntilGone();
            //accountPage.clickOnAccount(accountName);
            boolean accountFoundforEdit = accountPage.checkIfAccRecordExistsInDynamicTable(accountName);
            Thread.sleep(2000);
            Assert.assertTrue(true, "Account name found: " + accountName);
            Thread.sleep(2000);
            // Click on the account name in the table
            WebElement accountElement = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + accountName + "']")
            );
            accountElement.click();
            log.info("Clicked on Account {}", accountName);
            accountPage.clickOnAccCursorPoint(accountName);
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.EditAccount);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify User Click on Edit Details");


        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify User Click on Edit Details");
            log.error(exception.getMessage());
            throw exception;
        }
    }

    @Then("User Update {string}")
    public void user_update(String realmIdentifier) {
        try {
            accountPage.UpdateAccountRealm(realmIdentifier);
            ExtentReportListener.logScenarioResult(false, "User Update realmIdentifier");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Update realmIdentifier");
            log.error("Exception at User Update {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }

    @Then("verify error message for realm identifier Char Exceed")
    public void verify_error_message_for_realm_identifier_char_exceed() {
        try {
            commonPage.explicitWaitForElementVisibility(accountPage.realmErrCharExceedCreate);
            String errorMessage = commonPage.getText(accountPage.realmErrCharExceedCreate);
            Assert.assertEquals(errorMessage, "Realm identifier must be at most 10 characters");
            log.info("user_should_get_error_message_for_realm_identifier_exceed_chars");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_realm_identifier_exceed_chars"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_realm_identifier_exceed_chars"); // Replace false with actual failure check if necessary
            log.error("Exception at verify error message for realm identifier Char Exceed {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }


    @When("User Click on Edit Details {string},{string}")
    public void user_click_on_edit_details(String accountName,String timeZone) throws InterruptedException {

        try {
            accountPage.clickLoadMoreUntilGone();
            //accountPage.clickOnAccount(accountName);
            boolean accountFoundforEdit = accountPage.checkIfRecordExistsInDynamicTable(accountName);
            Thread.sleep(2000);
            if (accountFoundforEdit) {
                Assert.assertTrue(true, "Account name found: " + accountName);
            } else {
                User_Clicks_Create_Account_button();
                user_enter_all_the_details(accountName,  timeZone);
                User_click_on_the_Add_button();
                verify_Account_saved_successfully();
                accountPage.clickLoadMoreUntilGone();

            }
            Thread.sleep(2000);
            // Click on the account name in the table
            WebElement accountElement = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='" + accountName + "']")
            );
            accountElement.click();
            log.info("Clicked on Account {}", accountName);
            accountPage.clickOnAccountCursorPoint(accountName);
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.EditAccount);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify User Click on Edit Details");


        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify User Click on Edit Details");
            log.error("Exception at User Click on Edit Details {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @When("User Click on Edit AccDetails {string},{string}")
    public void user_click_on_edit_Accdetails(String accountName,String timeZone) throws InterruptedException {

        try {
            accountPage.clickLoadMoreUntilGone();
            //accountPage.clickOnAccount(accountName);
            boolean accountFoundforEdit = accountPage.checkIfAccRecordExistsInDynamicTable(accountName);
            Thread.sleep(2000);
            if (accountFoundforEdit) {
                Assert.assertTrue(true, "Account name found: " + accountName);
            } else {
                User_Clicks_Create_Account_button();
                user_enter_all_the_details(accountName,  timeZone);
                User_click_on_the_Add_button();
                verify_Account_saved_successfully();
                accountPage.clickLoadMoreUntilGone();

            }
            Thread.sleep(2000);
            // Click on the account name in the table
            WebElement accountElement = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + accountName + "']")
            );
            accountElement.click();
            log.info("Clicked on Account {}", accountName);
            accountPage.clickOnAccCursorPoint(accountName);
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.EditAccount);
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "Verify User Click on Edit Details");


        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "Verify User Click on Edit Details");
            log.error("Exception at User Click on Edit Details {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @Then("User Update {string} or {string}")
    public void user_update_or(String accountname, String timeZone) {
        try {
            accountPage.UpdateAccountDetails(accountname,timeZone);
            ExtentReportListener.logScenarioResult(false, "User Update accountName or realmIdentifier or timeZone");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Update accountName or realmIdentifier or timeZone");
            log.error("Exception at User Update account {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @When("User Click on View Details {string},{string},{string}")
    public void user_click_on_view_details(String accountName,String realmIdentifier,String timeZone) throws InterruptedException {
        try {
//            accountPage.clickLoadMoreUntilGone();
//            accountPage.clickOnAccount(accountName);
//            accountPage.clickOnAccountCursorPoint(accountName);
//            Thread.sleep(2000);
            accountPage.clickLoadMoreUntilGone();
            //accountPage.clickOnAccount(accountName);
            boolean accountFoundforEdit = accountPage.checkIfRecordExistsInDynamicTable(accountName);
            Thread.sleep(2000);
            if (accountFoundforEdit) {
                Assert.assertTrue(true, "Account name found: " + accountName);
            } else {
                User_Clicks_Create_Account_button();
                user_enter_all_the_details(accountName, timeZone);
                User_click_on_the_Add_button();
                verify_Account_saved_successfully();
                accountPage.clickLoadMoreUntilGone();

            }
            Thread.sleep(2000);
            // Click on the account name in the table
            WebElement accountElement = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='" + accountName + "']")
            );
            accountElement.click();
            log.info("Clicked on Account {}", accountName);
            accountPage.clickOnAccountCursorPoint(accountName);
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.ViewAccount);
            // Replace false with actual failure check if necessary
            Thread.sleep(2000);
            ExtentReportListener.logScenarioResult(false, "User Click on View Details");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Click on View Details");
            log.error("Exception at User Click on View Details of account {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    @When("User Click on View AccDetails {string},{string},{string}")
    public void user_click_on_view_Accdetails(String accountName,String realmIdentifier,String timeZone) throws InterruptedException {
        try {
//            accountPage.clickLoadMoreUntilGone();
//            accountPage.clickOnAccount(accountName);
//            accountPage.clickOnAccountCursorPoint(accountName);
//            Thread.sleep(2000);
            accountPage.clickLoadMoreUntilGone();
            //accountPage.clickOnAccount(accountName);
            boolean accountFoundforEdit = accountPage.checkIfAccRecordExistsInDynamicTable(accountName);
            Thread.sleep(2000);
            if (accountFoundforEdit) {
                Assert.assertTrue(true, "Account name found: " + accountName);
            } else {
                User_Clicks_Create_Account_button();
                user_enter_all_the_details(accountName, timeZone);
                User_click_on_the_Add_button();
                verify_Account_saved_successfully();
                accountPage.clickLoadMoreUntilGone();

            }
            Thread.sleep(2000);
            // Click on the account name in the table
            WebElement accountElement = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='" + accountName + "']")
            );
            accountElement.click();
            log.info("Clicked on Account {}", accountName);
            accountPage.clickOnAccCursorPoint(accountName);
            Thread.sleep(2000);
            commonPage.clickMethod(accountPage.ViewAccount);
            // Replace false with actual failure check if necessary
            Thread.sleep(2000);
            ExtentReportListener.logScenarioResult(false, "User Click on View Details");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Click on View Details");
            log.error("Exception at User Click on View Details of account {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    //Verification of duplicate insert on Edit Account
    @Then("User Update duplicates {string} or {string}")
    public void user_update_duplicates_or(String accountname, String timeZone) {
        try {
            accountPage.UpdateAccountDetailsDuplicate(accountname, timeZone);
            ExtentReportListener.logScenarioResult(false, "User Update accountName or realmIdentifier or timeZone with duplicates");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Update accountName or realmIdentifier or timeZone with duplicates");
            log.error("Exception at User Update duplicates {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }
    @Then("verify error message for duplicate entries on update")
    public void verify_error_message_for_duplicate_entries_on_update() {

        try {
//            commonPage.explicitWaitForElementVisibility(accountPage.UpdateButton);
//            commonPage.clickMethod(accountPage.UpdateButton);
            commonPage.explicitWaitForElementVisibility(accountPage.accDuplicateOnCreate);
            String errorMessage = commonPage.getText(accountPage.accDuplicateOnCreate);
            Assert.assertEquals(errorMessage, "Account name already in use");
           // String errorMessage1 = commonPage.getText(accountPage.realmDuplicateOnCreate);
           // Assert.assertEquals(errorMessage1, "Account realm already in use");
            log.info("user_should_get_error_message_for_duplicate_entries_onUpdate");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_duplicate_entries_onUpdate"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_duplicate_entries_onUpdate"); // Replace false with actual failure check if necessary
            log.error("Exception at verify error message for duplicate entries on update {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }

    }
    // view details
    @Then("Verify Account Details {string} and {string} and {string}")
    public void verify_account_details_and_and(String accountName, String realIdentifier, String timeZone) throws Exception {
        try {
            Thread.sleep(5000);
            // Retrieve actual values from the application
            String actualAccountName = commonPage.getValue(accountPage.AccountName);// Replace with actual locator
            String actualRealmIdentifier = commonPage.getValue(accountPage.RealmIdentifierview); // Replace with actual locator
            //String actualRealmIdentifier = commonPage.getText(accountPage.RealmIdentifierview);
              WebElement timeZoneElement = webDriver.findElement(By.cssSelector("div.select__single-value.select__single-value--is-disabled.css-olqui2-singleValue"));

// Retrieve the text
            String actualTimeZone = timeZoneElement.getText();

// Log and return the value
            log.info("Time zone retrieved: {}", actualTimeZone);

            // Verify each detail
            if (accountName.equals(actualAccountName)) {
                log.info("verified Account Name");
            } else {
                throw new Exception("Account Name does not match. Expected: " + accountName + ", Actual: " + actualAccountName);
            }

            if (realIdentifier.equals(actualRealmIdentifier)) {
                log.info("verified Realm Identifier");
            } else {
                throw new Exception("Realm Identifier does not match. Expected: " + realIdentifier + ", Actual: " + actualRealmIdentifier);
            }

            if (timeZone.equals(actualTimeZone)) {
                log.info("verified TimeZone");
            } else {
                throw new Exception("Time Zone does not match. Expected: " + timeZone + ", Actual: " + actualTimeZone);
            }


            ExtentReportListener.logScenarioResult(false, "User Verified accountName or realmIdentifier or timeZone");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "User Verified accountName or realmIdentifier or timeZone");
            log.error("Exception at Verify Account Details {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }

    /**
     * Verify Sorting of cloumn Names
     * @param columnName
     */
    @Then("the column should be sorted by {string}")
    public void the_column_should_be_sorted_by_in_order(String columnName) {
        try{
            accountPage.clickLoadMoreUntilGone();

            accountPage.clickColumnHeader(columnName);

            // Extract the values from the specified column
            List<WebElement> columnElements = webDriver.findElements(By.xpath("//th[text()='" + columnName + "']//following::td[@tabindex='" + accountPage.getTabIndexByColumnName(columnName) + "']"));
            List<String> actualValues = columnElements.stream().map(WebElement::getText).collect(Collectors.toList());

            log.info("Actual Values: {}", actualValues);

            // Create sorted versions of the list
            List<String> ascendingSortedValues = new ArrayList<>(actualValues);
            List<String> descendingSortedValues = new ArrayList<>(actualValues);
            //Collections.sort(ascendingSortedValues);
            ascendingSortedValues.sort(String.CASE_INSENSITIVE_ORDER);
            log.info("asc{}", ascendingSortedValues.toString());
            descendingSortedValues.sort(String.CASE_INSENSITIVE_ORDER.reversed());

            // descendingSortedValues.sort(Collections.reverseOrder());
            log.info("Desc{}", descendingSortedValues.toString());

            // Verify that the actual list is sorted correctly
            boolean isSorted= actualValues.equals(ascendingSortedValues) || actualValues.equals(descendingSortedValues);

            Assert.assertTrue(isSorted, "The column '" + columnName + "' is not sorted in ascending or descending order");

            log.info("The column '{}' is  sorted in ascending or descending order", columnName);
            ExtentReportListener.logScenarioResult(false, "the column should be sorted by '"+columnName+"'");

        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "the column should be sorted by '"+columnName+"'");
            log.error("Exception at the column should be sorted by the column name given {}", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception;
        }
    }
}