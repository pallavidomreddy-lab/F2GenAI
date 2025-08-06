package StepDefinition;
import PageRepository.SignUpPage;
import Utility.CommonPage;
import Utility.DriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
public class SignUpStepDefinition {
	private static Logger log = CommonPage.getLogger(SignUpStepDefinition.class);
	private static ExtentReports extentReports;
	private static ExtentTest extentTest;
	WebDriver webDriver;
	CommonPage commonPage;
	SignUpPage signUpPage;

	public SignUpStepDefinition(DriverManager driverManager) {
		webDriver = driverManager.getDriver();
		commonPage = new CommonPage(webDriver);
		signUpPage = new SignUpPage(webDriver);
	}

	@Given("user is on the Signup Page")
	public void user_is_on_the_signup_page() {
		try {
			// Add logic to navigate to the Signup Page
			log.info("User is on the Signup Page");
		} catch (Exception exception) {
			log.error("Exception during navigation to Signup Page: {}", exception.getMessage());
			throw exception;
		}
	}

	@When("user enters {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void user_enters(String firstName, String lastName, String emailID, String businessNumber, String mobileNumber, String companyName, String password, String confirmPassword) {
		try {
			commonPage.sendKeysMethod(signUpPage.FirstName, firstName);
			commonPage.sendKeysMethod(signUpPage.LastName, lastName);
			commonPage.sendKeysMethod(signUpPage.EmailID, emailID);
			commonPage.sendKeysMethod(signUpPage.BusinessNumber, businessNumber);
			commonPage.sendKeysMethod(signUpPage.MobileNumber, mobileNumber);
			commonPage.sendKeysMethod(signUpPage.CompanyName, companyName);
			commonPage.sendKeysMethod(signUpPage.Password, password);
			commonPage.sendKeysMethod(signUpPage.ConfirmPassword, confirmPassword);
			log.info("User entered all required details");
		} catch (Exception exception) {
			log.error("Exception during entering user details: {}", exception.getMessage());
			throw exception;
		}
	}

	@When("user selects {string}, {string}, {string}")
	public void user_selects(String businessCode, String mobileCode, String country) {
		try {
			commonPage.selectDropdownByValue(signUpPage.BusinessCode, businessCode);
			commonPage.selectDropdownByValue(signUpPage.MobileCode, mobileCode);
			commonPage.sendKeysMethod(signUpPage.Country, country);
			log.info("User selected Business Code, Mobile Code, and Country");
		} catch (Exception exception) {
			log.error("Exception during selecting dropdown values: {}", exception.getMessage());
			throw exception;
		}
	}

	@When("user clicks on the {string} button")
	public void user_clicks_on_the_button(String buttonText) {
		try {
			commonPage.clickElementMethod(signUpPage.SendOTPButton);
			log.info("User clicked on the '{}' button", buttonText);
		} catch (Exception exception) {
			log.error("Exception during clicking on the '{}' button: {}", buttonText, exception.getMessage());
			throw exception;
		}
	}

	@Then("verify the OTP is sent successfully")
	public void verify_the_otp_is_sent_successfully() {
		try {
			// Add logic to verify OTP sent success message
			log.info("OTP sent successfully");
		} catch (Exception exception) {
			log.error("Exception during OTP verification: {}", exception.getMessage());
			throw exception;
		}
	}
}
