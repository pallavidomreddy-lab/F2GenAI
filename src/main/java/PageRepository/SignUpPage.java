package PageRepository;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage {
    WebDriver webDriver;
    private static Logger log = LogManager.getLogger(SignUpPage.class);

    public SignUpPage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    // XPath locators for each field
    public By FirstName = By.xpath("//input[@id='first_name']");
    public By LastName = By.xpath("//input[@id='last_name']");
    public By EmailID = By.xpath("//input[@id='email_id']");
    public By BusinessCode = By.xpath("//div[@id='cus_business_code']");
    public By BusinessNumber = By.xpath("//input[@id='cus_business_number']");
    public By MobileCode = By.xpath("//div[@id='cus_phone_country_code']");
    public By MobileNumber = By.xpath("//input[@id='cus_phone_number']");
    public By CompanyName = By.xpath("//input[@id='cus_company_name']");
    public By Country = By.xpath("//input[@placeholder='Country']");
    // XPath locators for each field
    public By AddressLine1 = By.xpath("//input[@placeholder='Company Address Line 1']");
    public By AddressLine2 = By.xpath("//input[@name='cus_address_line_2']");
    public By AddressLine3 = By.xpath("//input[@name='cus_address_line_3']");
    public By AddressLine4 = By.xpath("//input[@name='cus_address_line_4']");
    public By PostalCode = By.xpath("//input[@id='postal_code']");
    public By Password = By.xpath("//input[@id='cus_password']");
    public By ConfirmPassword = By.xpath("//input[@id='cus_confirm_password']");
    public By SendOTPButton = By.xpath("//button[text()='Send OTP']");
    public By SignInLink = By.xpath("//a[text()='Sign in']");
}
