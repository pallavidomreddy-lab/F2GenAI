package PageRepository;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Utility.CommonPage;

public class LoginPage {
    WebDriver webDriver;
    private static Logger log = CommonPage.getLogger(LoginPage.class);
    CommonPage commonpage;

    public LoginPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        commonpage = new CommonPage(this.webDriver);
    }

    public By emailForLogin = By.xpath("*//input[@name='email']");
    public By passwordForLogin = By.xpath("//input[@placeholder='Enter Password']");
    public By loginButton = By.xpath("//button[normalize-space()='Log In']");
    public By homePageText = By.xpath("//*[@class='main-heading'][text()='CPaaS Dashboard']");
    public By profileImage = By.xpath("//*[@class='fallback-text']");
    public By logout = By.xpath("//*[contains(text(),'Sign Out')]");
    public By loginPageText = By.xpath("//*[contains(text(),'Log into your account')]");
    public By errForInvalidPassword = By.xpath("//*[contains(text(),'Incorrect username or password.')]");
    public By errorEmailEmpty = By.xpath("//*[contains(text(),'Email is required')]");
    public By errorPasswordEmpty = By.xpath("//*[contains(text(),'Password is required')]");
    public By reglinkFromLogin = By.xpath("//a[normalize-space()='Register']");
    public By regTextOnRegPage = By.xpath("//*[contains(text(),'Create Your Account.')]");
    public By signinLinkOnRegPage = By.xpath("//a[normalize-space()='Sign In']");
    public By forgotPwdLinkFromLogin = By.xpath("//a[normalize-space()='Forgot Password']");
    public By forgotTextOnForgotPwdPage = By.xpath("//*[contains(text(),'Enter the email address associated with your account and we’ll send you a link to reset your password.')]");
    public By eyeToggleOnLoginPageUnHide = By.xpath("//*[@class='toggle-eye']");

}
