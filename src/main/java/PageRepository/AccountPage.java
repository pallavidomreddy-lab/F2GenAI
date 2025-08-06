package PageRepository;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Utility.*;
import org.testng.Assert;

public class AccountPage {
    WebDriver webDriver;
    CommonPage commonpage;
	WebDriverWait webDriverWait;
    private static Logger log = LogManager.getLogger(AccountPage.class);

    public AccountPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        commonpage = new CommonPage(this.webDriver);
        // new code
    }

    public By AccountMenu = By.xpath("//div[text()='Account']");
    public By Accountportel = By.xpath("//*[contains(text(),'Portal')]");
    public By CreateAccountbtn = By.xpath("//button[normalize-space()='Create Account']");
    public By LoadMorebutton = By.xpath("//button[text()='Load More']");
    public By AccountId = By.xpath("//input[@name='id']");
    public By AccountName = By.xpath("//input[@label='Account Name']");
    public By RealmIdentifier = By.xpath("//input[@label='Realm Identifier']");
    //public By RealmIdentifierview = By.xpath("//span[@class='realm-identifier-text ms-2 ms-md-3 ps-1 ps-md-3']");
    public By RealmIdentifierview = By.xpath("//input[@name='realm']");
   // public By Timezone = By.xpath("//input[@class='select__input'][@id='react-select-47-input']");
   // public By Timezone = By.xpath("//div[text()='Select Timezone']");
   public By Timezone = By.xpath("//label[contains(text(),'Timezone')]/following::div[contains(@class,'select__input-container css')]");
    public By Cancelbutton = By.xpath("//button[text()='Cancel");
    public By AddButton = By.xpath("//button[@type='submit'][text()='Add']");
//    public By menu = By.xpath("" +
//            "//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='KK']/following::td[@tabindex='3'][1]//div[1]//*[name()='svg']"
//    );
    public By DeleteAccount = By.xpath("//span[text()='Delete Account']");
    public By DeleteAccountMessage = By.xpath("//button[@type='button'][text()='Delete']");

    public By ErrAccountNameEmpty = By.xpath("//span[text()='Account name is required']");
    public By ErrRealmIdentifierEmpty = By.xpath("//span[text()='Realm identifier is required']");
    public By ErrTimezoneNotSelect = By.xpath("//span[text()='Timezone selection is required']");

    public By EditAccount = By.xpath("//span[text()='Edit Details']");
    public By UpdateButton = By.xpath("//button[@type='submit'][text()='Update']");
    public By ViewAccount = By.xpath("//span[text()='View Details']");
    public By accDuplicateOnCreate = By.xpath("//span[text()='Account name already in use']");
    public By realmDuplicateOnCreate = By.xpath("//span[text()='Account realm already in use']");
    public By realmErrCharExceedCreate = By.xpath("//span[text()='Realm identifier must be at most 10 characters']");

    public void clickLoadMoreUntilGone() {
        try {
            webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(10));

            while (true) {
                try {
                    //Attempt to find the 'Load More' button
                    WebElement loadMoreButton = webDriverWait.until(ExpectedConditions.presenceOfElementLocated(LoadMorebutton));

                    if (loadMoreButton != null && loadMoreButton.isDisplayed() && loadMoreButton.isEnabled()) {
                        log.info("Clicking 'Load More' button");
                        loadMoreButton.click();
						//Wait for a brief period to allow for the content to load
                        Thread.sleep(2000); // Adjust sleep time as needed

                    } else {
                        log.info("'Load More' button is no longer enabled or displayed");
						//Exit loop if the button is no longer enabled or displayed
                        break;
                    }

                } catch (TimeoutException timeoutException) {
                    log.info("'Load More' button not found within the timeout period: ", timeoutException.getMessage());
					//Exit loop if the button is not found within the timeout period.
					break;
                } catch (Exception exception) {
                    log.error("Exception occurred at 'Load More' button", exception.getMessage());
					//Exit loop on unexpected exceptions
					break;
                }
            }
        } catch (Exception e) {
            log.error("Exception occurred at clickLoadMoreUntilGone ", e.getMessage());
        }
    }

    public boolean CheckIfButtonDisplayed() {
        webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(5));
        try {
            WebElement loadMoreButtonElement = webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(LoadMorebutton));
            boolean isDisplayed = loadMoreButtonElement.isDisplayed();
            log.info("loadMoreButtonElement is displayed");
            return isDisplayed;
        } catch (NoSuchElementException noSuchElementException) {
            log.error("loadMoreButtonElement is not exists", noSuchElementException.getMessage());
            return false;
        } catch (Exception exception) {
            log.error("Exception occurred while validating loadMoreButtonElement", exception.getMessage());
            return false;
        }
    }

    public void selectTimeZoneValue(String timeZone) {
        try {
commonpage.selectDropdownValue("Timezone",timeZone);
}	catch (Exception e) {
            log.error("Exception occurred: " + e.getMessage());
        }
    }



//    public void selectMedia(String Media) {
//        try {
//            //Locate the dropdown container
//            webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(30));
//            Actions actions = new Actions(webDriver);
//
//            //Locate the dropdown container and click to reveal options
//            WebElement dropdownContainer = webDriver.findElement(By.xpath("//label[contains(text(),'Timezone')]/following::div[contains(@class,'select__input-container css')]"));
//            dropdownContainer.click();
//
//            //Wait until the dropdown options are visible
//            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'select__menu')]")));
//
//            //Get the input field inside the dropdown
//            WebElement inputField = dropdownContainer.findElement(By.xpath(".//input[@class='select__input']"));
//
//            // PD ::Type the desired timezone
//            inputField.sendKeys(Media);
//
//            //Wait a bit for the options to filter
//            Thread.sleep(2000);
//
//            //Press Enter to select the filtered option
//            inputField.sendKeys(Keys.ENTER);
//
//            //Alternatively, if the above does not work, manually locate and click the option
//            List<WebElement> dropdownOptions = webDriver.findElements(By.xpath("//div[contains(@class,'select__option')]"));
//            for (WebElement option : dropdownOptions) {
//                if (option.getText().equals(timeZone)) {
//                    actions.moveToElement(option).click().perform();
//                    break;
//                }
//            }
//            //Add a short wait to ensure the selection has been made
//            Thread.sleep(1000);
//        } catch (NoSuchElementException e) {
//            log.error("Dropdown option is not  displayed: " + e.getMessage());
//        } catch (Exception e) {
//            log.error("Exception occurred: " + e.getMessage());
//        }
//    }

    public boolean checkIfRecordExistsInDynamicTable(String Record) throws InterruptedException {
        Thread.sleep(3000);
        try {
			//Find all elements that match the XPath
            List<WebElement> webDriverElements = webDriver.findElements(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div"));
			//Iterate through the list and check if the account name exists
            for (WebElement element : webDriverElements) {
                log.info("Element:{}", element.getText());
                if (element.getText().trim().equals(Record)){
                   // if (element.getText().trim().equalsIgnoreCase(Record.trim())){
                    return true;  // Account name found
                }
            }
            return false;  // Account name not found
        } catch (Exception exception) {
            log.error("Exception occurred: ", exception.getMessage());
            return false;
        }
    }
    public boolean checkIfAccRecordExistsInDynamicTable(String Record) throws InterruptedException {
        Thread.sleep(3000);
        try {
            //Find all elements that match the XPath
            List<WebElement> webDriverElements = webDriver.findElements(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div"));
            //Iterate through the list and check if the account name exists
            for (WebElement element : webDriverElements) {
                log.info("Element:{}", element.getText());
                if (element.getText().trim().equals(Record)){
                    // if (element.getText().trim().equalsIgnoreCase(Record.trim())){
                    return true;  // Account name found
                }
            }
            return false;  // Account name not found
        } catch (Exception exception) {
            log.error("Exception occurred: ", exception.getMessage());
            return false;
        }
    }

    public boolean checkIfRecordExistsInDynamicTable1(String Record) throws InterruptedException {
        Thread.sleep(3000);
        try {
            //Find all elements that match the XPath
            List<WebElement> webDriverElements = webDriver.findElements(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div"));
            //Iterate through the list and check if the account name exists
            for (WebElement element : webDriverElements) {
                log.info("Element:{}", element.getText());
                if (element.getText().trim().equals(Record)){
                    // if (element.getText().trim().equalsIgnoreCase(Record.trim())){
                    return true;  // Account name found
                }
            }
            return false;  // Account name not found
        } catch (Exception exception) {
            log.error("Exception occurred: ", exception.getMessage());
            return false;
        }
    }



    public void clickOnAccount(String accountName) throws InterruptedException {
        try {
            boolean accountFound = checkIfRecordExistsInDynamicTable(accountName);
            Thread.sleep(2000);
            if (accountFound) {
                Assert.assertTrue(true, "Account name found: " + accountName);
            } else {
                Assert.assertFalse(false, "Account name not found: " + accountName);
            }
            Thread.sleep(2000);
            // Click on the account name in the table
            WebElement accountElement = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='" + accountName + "']")
            );
            accountElement.click();
            log.info("Clicked on Account {}", accountName);
        }
        catch(Exception e)
        {
            log.error("Exception occurred while clicking on Account " + e.getMessage());
            throw e;
        }
    }
    public void clickOnAccountCursorPoint(String accountName) {
        try {
            // Click on the account name in the table
            WebElement accounttabs = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div[text()='"+ accountName + "']/following::td[@tabindex='3'][1]//div[1]//*[name()='svg']")
            );
            accounttabs.click();
            log.info("Clicked on Account Cursor Point {}", accountName);
        }
        catch(Exception e)
        {
            log.error("Exception occurred while clicking on Account Cursor" + e.getMessage());
        }
    }

    public void clickOnAccCursorPoint(String accountName) {
        try {
            // Click on the account name in the table
            WebElement accounttabs = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"+ accountName + "']/following::td[@tabindex='4'][1]//div[1]//*[name()='svg']")
            );
            accounttabs.click();
            log.info("Clicked on Account Cursor Point {}", accountName);
        }
        catch(Exception e)
        {
            log.error("Exception occurred while clicking on Account Cursor" + e.getMessage());
        }
    }

    public void clickOnAccountCursorPointBasedOnId(String Id) {
        try {
            // Click on the account name in the table
            WebElement accounttabs = webDriver.findElement(
                    By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='1']//div[text()='"+ Id + "']/following::td[@tabindex='3'][1]//div[1]//*[name()='svg']")
            );
            accounttabs.click();
            log.info("Clicked on Account Cursor Point {}", Id);
        }
        catch(Exception e)
        {
            log.error("Exception occurred while clicking on Account Cursor" + e.getMessage());
        }
    }
    public void UpdateAccountDetails(String accountName,  String timeZone){
        try{
            Thread.sleep(5000);
            // Update Account Name if provided
            if (accountName != null && !accountName.isEmpty()) {

                commonpage.clearText(AccountName);
                boolean isClearedAccountName = commonpage.clearText(AccountName);
                if (isClearedAccountName) {

                    commonpage.sendKeysMethod(AccountName, accountName);
                } else {
                    throw new RuntimeException("Failed to clear the account name field.");
                }
            }
            Thread.sleep(2000);
            // Update Realm Identifier if provided
//            if (realmIdentifier != null && !realmIdentifier.isEmpty()) {
//
//                boolean isClearedRealmIdentifier = commonpage.clearText(RealmIdentifier);
//                if (isClearedRealmIdentifier) {
//
//                    commonpage.sendKeysMethod(RealmIdentifier, realmIdentifier);
//                } else {
//                    throw new RuntimeException("Failed to clear the account name field.");
//                }
//            }
//            Thread.sleep(2000);
            // Update Time Zone if provided
            if (timeZone != null && !timeZone.isEmpty()) {
                selectTimeZoneValue(timeZone);
                Thread.sleep(2000);

            }

            // Click Update button and verify success message
            commonpage.clickMethod(UpdateButton);
            commonpage.verifyToastMessage("Account updated successfully.");
            webDriver.navigate().refresh();
            log.info("Page refreshed");
            Thread.sleep(3000);
        }
        catch (Exception e) {
            log.error("Exception occurred while Updating Account Details: {}", e.getMessage());
        }
    }

   public void UpdateAccountRealm(String realmIdentifier){
        try{
            Thread.sleep(5000);

            // Update Realm Identifier if provided
            if (realmIdentifier != null && !realmIdentifier.isEmpty()) {

                boolean isClearedRealmIdentifier = commonpage.clearText(RealmIdentifier);
                if (isClearedRealmIdentifier) {

                    commonpage.sendKeysMethod(RealmIdentifier, realmIdentifier);
                } else {
                    throw new RuntimeException("Failed to clear the account name field.");
                }
            }
            Thread.sleep(3000);
        }
        catch (Exception e) {
            log.error("Exception occurred while Updating Account Realm: {}", e.getMessage());
        }
    }

    public void UpdateAccountDetailsDuplicate(String accountName,  String timeZone){
        try{
            Thread.sleep(5000);
            // Update Account Name if provided
            if (accountName != null && !accountName.isEmpty()) {

                commonpage.clearText(AccountName);
                boolean isClearedAccountName = commonpage.clearText(AccountName);
                if (isClearedAccountName) {

                    commonpage.sendKeysMethod(AccountName, accountName);
                } else {
                    throw new RuntimeException("Failed to clear the account name field.");
                }
            }
            Thread.sleep(2000);
            // Update Realm Identifier if provided
//            if (realmIdentifier != null && !realmIdentifier.isEmpty()) {
//
//                boolean isClearedRealmIdentifier = commonpage.clearText(RealmIdentifier);
//                if (isClearedRealmIdentifier) {
//
//                    commonpage.sendKeysMethod(RealmIdentifier, realmIdentifier);
//                } else {
//                    throw new RuntimeException("Failed to clear the account name field.");
//                }
//            }
//            Thread.sleep(2000);
            // Update Time Zone if provided
            if (timeZone != null && !timeZone.isEmpty()) {
                selectTimeZoneValue(timeZone);
                Thread.sleep(2000);

            }

            // Click Update button and verify success message
            commonpage.clickMethod(UpdateButton);
            log.info("duplicates inserted and update click done");
            Thread.sleep(3000);
        }
        catch (Exception e) {
            log.error("Exception occurred while Updating Account Details: {}", e.getMessage());
        }
    }
    // Example method to click on a column header
    public void clickColumnHeader(String columnName) {
        try {
            commonpage.clickMethod(By.xpath("//th[text()='"+ columnName +"']//following-sibling::span"));
            Thread.sleep(4000);
            log.info("User click '{}' order", columnName);
        }
        catch (Exception e) {
            log.error("Failed to click on column header '{}': {}", columnName, e.getMessage());
            throw new RuntimeException("Error clicking on column header: " + columnName, e);

        }
    }
    // Method to get the tabindex attribute of a column header
    public String getTabIndexByColumnName(String columnName) {
        try {
            WebElement columnHeader = webDriver.findElement(By.xpath("//th[text()='" + columnName + "']"));
            return columnHeader.getAttribute("tabindex");
        } catch (Exception e) {
            log.error("Failed to get tabindex for column '{}': {}", columnName, e.getMessage());
            throw new RuntimeException("Error getting tabindex for column: " + columnName, e);
        }
    }
}