package PageRepository;

import Utility.CommonPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PhoneNumberPage {
    WebDriver webDriver;
    CommonPage commonpage;
    WebDriverWait webDriverWait;
    private static Logger log = LogManager.getLogger(AccountPage.class);

    public PhoneNumberPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        commonpage = new CommonPage(this.webDriver);
        // new code
    }

    public By PhoneNumberMenu = By.xpath("//div[text()='Phone Number']");
    public By PhoneNumberListHeading = By.xpath("//div[text()='Phone Number']");
    public By PhoneNumberToggleOnListing = By.xpath("//div[@id='toggle-switch']//span");
    public By PhoneNumberColumn = By.xpath("//th[normalize-space()='Number']");
    public By AssignNumber= By.xpath("//span[text()='Assign Number']");
    public By AssignPopup= By.xpath("//button[@type='submit'][text()='Assign']");
    public By UnAssignNumber= By.xpath("//span[text()='Unassign Number']");
    public By DeletePopupUnAssign= By.xpath("//button[@type='button'][text()='Delete']");
    public By DeleteNumber= By.xpath("//span[text()='Delete Number']");

    //public By DeleteNumber= By.xpath("//span[text()='Delete Number']");
    public By BuyNumberButton= By.xpath("//button[@type='button'][text()='Buy Numbers']");
    public By AreaCode= By.xpath("//input[@name='areaCode']");
    public By AreaCodeSearch= By.xpath("//button[@type='submit'][text()='Search']");
    public By AvailableNumbersLabel= By.xpath("//button[@type='submit'][text()='Search']");
    public By AddButton= By.xpath("//button[@type='submit'][text()='Add']");
    public By DeletePhoneNumberMessage = By.xpath("//button[@type='button'][text()='Delete']");
    public By CheckAllCheckbox= By.xpath("//input[@id='idddd']");

}
