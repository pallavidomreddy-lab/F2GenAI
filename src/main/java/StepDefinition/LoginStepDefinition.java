package StepDefinition;

import PageRepository.LoginPage;
import org.apache.logging.log4j.core.config.Configurator;
import org.openqa.selenium.*;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import Utility.CommonPage;
import Utility.DriverManager;
import Utility.EnvConfig;
import Utility.EnvironmentConfigurations;
import Utility.Proprtykeys;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition {
	private static Logger log = CommonPage.getLogger(LoginStepDefinition.class);
	private static ExtentReports extentReports;
	private static ExtentTest extentTest;
    WebDriver webDriver;
	CommonPage commonPage;
	LoginPage loginPage;

//    static {
//        Configurator.initialize(null, "src/main/resource/log4j2.xml");
//    }

    public LoginStepDefinition(DriverManager drivermanager) {
        webDriver = drivermanager.getDriver();
        commonPage = new CommonPage(webDriver);
        loginPage = new LoginPage(webDriver);
    }

    @Given("user is on Login Page")
    public void user_is_on_Login_Page() throws InterruptedException {
        log.info("Navigating to login page");
        try {
            String url = EnvConfig.geturl();
            log.info("URL fetched from EnvConfig: {}, {}", url, webDriver);
            webDriver.get(url);
            log.info("User is on Login Page");
            Thread.sleep(4000);
            if (commonPage.isDisplayedMethod(loginPage.loginPageText)) {
                log.info("Login page text is displayed");
                Assert.assertTrue(commonPage.isDisplayedMethod(loginPage.loginPageText));
				// Replace false with actual failure check if necessary
				ExtentReportListener.logScenarioResult(false, "user is on login page");
            } else {
				// Replace false with actual failure check if necessary
				ExtentReportListener.logScenarioResult(true, "user is not on login page");
                throw new AssertionError("Login page text is not displayed");
            }
        } catch (Exception exception) {
			// Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user is on login page");
            log.error("Failed to navigate to login page: ", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @When("enter username and pwd")
    public void enter_username_and_pwd() {
        //logger_ss = extent.createTest("enter username and pwd");
        try {
            String username = EnvConfig.getUsername("valid");
            String password = EnvConfig.getPassword("valid");
            // Input username and password into the login fields
            commonPage.sendKeysMethod1(loginPage.emailForLogin, username);
            commonPage.sendKeysMethod1(loginPage.passwordForLogin, password);
           // commonPage.sendKeysMethod1(loginPage.emailForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.USER_NAME));
            //commonPage.sendKeysMethod1(loginPage.passwordForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.PASSWORD));
            log.info("Entered user name and password successfully");
            Assert.assertTrue(commonPage.isElementActivated(loginPage.loginButton));
			// Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(false, "username and pwd entered");
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "username and pwd not entered");
            log.error("Exception at enter_username_and_pwd: ", exception.getMessage());
            //ExtentReportListener.logError("Error",exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @And("click on login")
    public void click_on_login() throws InterruptedException {
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.loginButton);
            commonPage.clickMethod(loginPage.loginButton);
            ExtentReportListener.logScenarioResult(false, "click on login");
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "exception at login click");
            log.error("Error clicking on login button: {}", exception.getMessage(), exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @Then("landing on homepage")
    public void landing_on_homepage() throws InterruptedException {
        //logger_ss = extent.createTest("landing on homepage and quit the browser");
        try {
            log.info("Verify Login page");
            Thread.sleep(4000);
            commonPage.explicitWaitForElementVisibility(loginPage.profileImage);
            if (commonPage.isDisplayedMethod(loginPage.homePageText)) {
                log.info("home page text is displayed");
                Assert.assertTrue(commonPage.isDisplayedMethod(loginPage.homePageText));
				// Replace false with actual failure check if necessary
				ExtentReportListener.logScenarioResult(false, "landed on home page");
            } else {
				// Replace false with actual failure check if necessary
				ExtentReportListener.logScenarioResult(true, "not at landed on home page");
                throw new AssertionError("Home page text is not displayed");
            }
        } catch (Exception exception) {
			// Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "exception while landing on home page");
            log.error("Error during landing to homepage: {}", exception.getMessage(), exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
             }
    }

    @Then("Logout from application")
    public void Logout_from_application() throws InterruptedException {
        try {
            commonPage.explicitWaitForClickableElement(webDriver,webDriver.findElement(loginPage.profileImage));
            commonPage.clickElementMethod(loginPage.profileImage);
            commonPage.explicitWaitForElementVisibility(loginPage.logout);
            commonPage.clickElementMethod(loginPage.logout);
            commonPage.explicitWaitForElementVisibility(loginPage.loginButton);
            log.info("User Landing into login Page");
            Assert.assertTrue(commonPage.isDisplayedMethod(loginPage.loginButton));
            ExtentReportListener.logScenarioResult(false, "Logout from application"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "exception while Logging out from application"); // Replace false with actual failure check if necessary
            log.error("Exception during Logout from application: {}", exception.getMessage(), exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
              }
    }

    //invalid Pwd
    @When("enter Valid username and invalid password")
    public void enter_valid_username_and_invalid_password() {
        try {
            String username = EnvConfig.getUsername("valid");
            String password = EnvConfig.getPassword("Invalid");
            // Input username and password into the login fields
            commonPage.sendKeysMethod1(loginPage.emailForLogin, username);
            commonPage.sendKeysMethod1(loginPage.passwordForLogin, password);
            //commonPage.sendKeysMethod1(loginPage.emailForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.USER_NAME));
            //commonPage.sendKeysMethod1(loginPage.passwordForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_PASSWORD));
            log.info("Entered valid user name and Invalid password successfully");
            ExtentReportListener.logScenarioResult(false, "enter Valid username and invalid password"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "enter Valid username and invalid password"); // Replace false with actual failure check if necessary
            log.error(exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }

    }

    @Then("user should get valid error message")
    public void user_should_get_valid_error_message() {
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.errForInvalidPassword);
            String errorMessage = commonPage.getText(loginPage.errForInvalidPassword);
            Assert.assertEquals(errorMessage, "Incorrect username or password.");
            log.info("got error message successfully");
            ExtentReportListener.logScenarioResult(false, "user should get valid error message"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user should get valid error message"); // Replace false with actual failure check if necessary
            log.error(exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }

    }

    //invalid user name
    @When("enter Valid password and invalid username")
    public void enter_valid_password_and_invalid_username() {
        try {
            String username = EnvConfig.getUsername("Invalid");
            String password = EnvConfig.getPassword("valid");
            // Input username and password into the login fields
            commonPage.sendKeysMethod1(loginPage.emailForLogin, username);
            commonPage.sendKeysMethod1(loginPage.passwordForLogin, password);
           // commonPage.sendKeysMethod1(loginPage.emailForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_USER_NAME));
            //commonPage.sendKeysMethod1(loginPage.passwordForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.PASSWORD));
            log.info("Entered Invalid user name and password successfully");
            ExtentReportListener.logScenarioResult(false, "enter_valid_password_and_invalid_username"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "enter_valid_password_and_invalid_username"); // Replace false with actual failure check if necessary
            log.error(exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @When("Leave Email empty and Enter Password")
    public void leave_email_empty_and_enter_password() throws InterruptedException {
        try {
            commonPage.clickMethod(loginPage.emailForLogin);
            String password = EnvConfig.getPassword("valid");
            // Input username and password into the login fields
            commonPage.sendKeysMethod1(loginPage.passwordForLogin, password);
          //  commonPage.sendKeysMethod1(loginPage.passwordForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.PASSWORD));
            log.info("leave_email_empty_and_enter_password");
            Assert.assertTrue(commonPage.isElementNotActivated(loginPage.loginButton));
            ExtentReportListener.logScenarioResult(false, "leave_email_empty_and_enter_password"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "leave_email_empty_and_enter_password"); // Replace false with actual failure check if necessary
            log.error(exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @Then("user should get  error message for Email Requirement")
    public void user_should_get_error_message_for_email_requirement() {
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.errorEmailEmpty);
            String errorMessage = commonPage.getText(loginPage.errorEmailEmpty);
            Assert.assertEquals(errorMessage, "Email is required");
            log.info("user_should_get_error_message_for_email_requirement");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_email_requirement"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_email_requirement"); // Replace false with actual failure check if necessary
            log.error(exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @When("Enter Email and Leave Password empty")
    public void enter_email_and_leave_password_empty() throws InterruptedException {
        try {
            String username = EnvConfig.getUsername("valid");
            // Input username and password into the login fields
            commonPage.sendKeysMethod1(loginPage.emailForLogin, username);
//            commonPage.sendKeysMethod1(loginPage.emailForLogin, EnvironmentConfigurations.getProperty(Proprtykeys.USER_NAME));
            commonPage.clickMethod(loginPage.passwordForLogin);
            commonPage.sendKeysMethod1(loginPage.emailForLogin, String.valueOf(Keys.TAB));
           // commonPage.clickMethod(loginPage.emailForLogin);
            log.info("enter_email_and_leave_password_empty");
            Assert.assertTrue(commonPage.isElementNotActivated(loginPage.loginButton));
            ExtentReportListener.logScenarioResult(false, "enter_email_and_leave_password_empty"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "enter_email_and_leave_password_empty"); // Replace false with actual failure check if necessary
            log.error(exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }

    }

    @Then("user should get  error message for Password Requirement")
    public void user_should_get_error_message_for_password_requirement() {
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.errorPasswordEmpty);
            String errorMessage = commonPage.getText(loginPage.errorPasswordEmpty);
            Assert.assertEquals(errorMessage, "Password is required");
            log.info("user_should_get_error_message_for_Password_requirement");
            ExtentReportListener.logScenarioResult(false, "user_should_get_error_message_for_password_requirement"); // Replace false with actual failure check if necessary
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "user_should_get_error_message_for_password_requirement"); // Replace false with actual failure check if necessary
            log.error(exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }

    }

    // check Register landing from login page
    @When("User click on Register link from login page")
    public void user_click_on_register_link_from_login_page() throws InterruptedException {
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.reglinkFromLogin);
            commonPage.clickMethod(loginPage.reglinkFromLogin);
            log.info("User clicks on Register link");
            ExtentReportListener.logScenarioResult(false, "click on Register");
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "exception at Register click");
            log.error("Error clicking on Register Link: {}", exception.getMessage(), exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }

    }

    @Then("user redirect to Register page")
    public void user_redirect_to_register_page() {
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.regTextOnRegPage);
            if (commonPage.isDisplayedMethod(loginPage.regTextOnRegPage)) {
                log.info("Register page text is displayed");
                Assert.assertTrue(commonPage.isDisplayedMethod(loginPage.regTextOnRegPage));
                // Replace false with actual failure check if necessary
                ExtentReportListener.logScenarioResult(false, "user is on Register page");
            } else {
                // Replace false with actual failure check if necessary
                ExtentReportListener.logScenarioResult(true, "user is not on Register page");
                throw new AssertionError("Login page text is not displayed");
            }
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user is on Register page");
            log.error("Failed to navigate to Register page: ", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @When("User click on SignIn link on Register page")
    public void user_click_on_sign_in_link_on_register_page() throws InterruptedException {
        try {
           commonPage.clickUsingJavaScript(loginPage.signinLinkOnRegPage);
           // commonPage.explicitWaitForClickableElement(webDriver, (WebElement) loginPage.signinLinkOnRegPage);
           // commonPage.explicitWaitForElementVisibility(loginPage.signinLinkOnRegPage);
            commonPage.clickMethod(loginPage.signinLinkOnRegPage);
            log.info("User clicks on Signin link");
            ExtentReportListener.logScenarioResult(false, "click on Signin");
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "exception at Signin click");
            log.error("Error clicking on Signin Link: {}", exception.getMessage(), exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    @Then("User redirects to login page")
    public void user_redirects_to_login_page() {
        log.info("Navigating to login page");
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.loginPageText);
            if (commonPage.isDisplayedMethod(loginPage.loginPageText)) {
                log.info("Login page text is displayed");
                Assert.assertTrue(commonPage.isDisplayedMethod(loginPage.loginPageText));
                // Replace false with actual failure check if necessary
                ExtentReportListener.logScenarioResult(false, "user is on login page");
            } else {
                // Replace false with actual failure check if necessary
                ExtentReportListener.logScenarioResult(true, "user is not on login page");
                throw new AssertionError("Login page text is not displayed");
            }
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user is on login page");
            log.error("Failed to navigate to login page: ", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }

    }
    // check ForgotPwd page landing from login page
    @When("User click on ForgotPwd link from login page")
    public void user_click_on_forgot_pwd_link_from_login_page() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.forgotPwdLinkFromLogin);
            commonPage.clickMethod(loginPage.forgotPwdLinkFromLogin);
            log.info("User clicks on ForgotPwd link");
            ExtentReportListener.logScenarioResult(false, "click on ForgotPwd link");
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "exception at ForgotPwd link click");
            log.error("Error clicking on ForgotPwd Link: {}", exception.getMessage(), exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }
    @Then("user redirect to ForgotPwd page")
    public void user_redirect_to_forgot_pwd_page() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        try {

            commonPage.explicitWaitForElementVisibility(loginPage.forgotTextOnForgotPwdPage);

            if (commonPage.isDisplayedMethod(loginPage.forgotTextOnForgotPwdPage)) {
                log.info("ForgotPwd page text is displayed");
                Assert.assertTrue(commonPage.isDisplayedMethod(loginPage.forgotTextOnForgotPwdPage));
                // Replace false with actual failure check if necessary
                ExtentReportListener.logScenarioResult(false, "user is on ForgotPwd page");
            } else {
                // Replace false with actual failure check if necessary
                ExtentReportListener.logScenarioResult(true, "user is not on ForgotPwd page");
                throw new AssertionError("ForgotPwd page text is not displayed");
            }
        } catch (Exception exception) {
            // Replace false with actual failure check if necessary
            ExtentReportListener.logScenarioResult(true, "user is on ForgotPwd page");
            log.error("Failed to navigate to ForgotPwd page: ", exception.getMessage());
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }
    }

    // check Pwd visibility with eye icon click on login page
    @Then("user clicks on eye icon for Pwd visibility")
    public void user_clicks_on_eye_icon_for_pwd_visibility() throws InterruptedException {
        try {
            commonPage.explicitWaitForElementVisibility(loginPage.eyeToggleOnLoginPageUnHide);
            commonPage.clickMethod(loginPage.eyeToggleOnLoginPageUnHide);
            log.info("User clicks on eye Toggle On LoginPage UnHide");
            String fieldType = webDriver.findElement(loginPage.passwordForLogin).getAttribute("type");
            log.info("attribute Value found: {}",fieldType);
            // Check if the password is visible (type="text")
            Assert.assertEquals("text", fieldType);
            ExtentReportListener.logScenarioResult(false, "click on eyeToggle");
        } catch (Exception exception) {
            ExtentReportListener.logScenarioResult(true, "exception at eyeToggle click");
            log.error("Error clicking on eyeToggle: {}", exception.getMessage(), exception);
            Hooks.setLastException(exception); // Store the exception
            throw exception; // Optional: re-throw to fail the scenario
        }

    }


}
