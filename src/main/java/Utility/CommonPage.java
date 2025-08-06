package Utility;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;
import io.restassured.RestAssured;
import io.restassured.response.Response;


//import org.apache.commons.io.FileUtils;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.codehaus.plexus.util.FileUtils;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class CommonPage {
    private static Logger logger = getLogger(CommonPage.class);
    WebDriver driver;
    private WebDriverWait wait;

    public CommonPage(WebDriver d) {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Initialize WebDriverWait with a timeout
    }


    /**
     * Method to send POST request to an API endpoint and retrieve response as a string
     *
     * @param endpoint - API URL
     * @param payload - Payload to send in the request body
     * @return response body as String if status is 200, else null
     */
    public static String sendPostRequest(String endpoint, String payload) {
        try {
            // Perform POST request
            Response response = RestAssured.given()
                    .header("Content-Type", "application/json")
                    .body(payload)
                    .post(endpoint);

            // Validate status code
            if (response.getStatusCode() == 200) {
                return response.getBody().asString(); // Return response body as string
            } else {
                System.err.println("API Response Failed with Status: " + response.getStatusCode());
                return null;
            }
        } catch (Exception e) {
            // Handle exceptions (e.g., network issues)
            System.err.println("An error occurred while calling the API: " + e.getMessage());
            return null;
        }
    }


    /**
     * Reusable method to extract "dataObject" from the API response in the webpage.
     *
         * @param xpath The XPath to locate the API response element
     * @return JSONObject representing the "dataObject"
     * @throws Exception if any error occurs during extraction
     */
    public JSONObject getDataObject(String xpath) throws Exception {
        try {
            // Locate the response element using the provided XPath
            WebElement responseElement = driver.findElement(By.xpath(xpath));

            // Get the response body as text
            String responseBody = responseElement.getText();

            // Parse the response as a JSON object
            JSONObject jsonObject = new JSONObject(responseBody);
            System.out.println("data"+jsonObject);

            // Extract the "data" object and return it
            return jsonObject.getJSONObject("data");
        } catch (Exception e) {
            // Handle any exceptions (e.g., element not found, invalid JSON)
            throw new Exception("Error extracting data object: " + e.getMessage(), e);
        }
    }


    public JSONObject getDataObject1(String xpath) throws Exception {
        try {
            // Locate the response element using the provided XPath
            WebElement responseElement = driver.findElement(By.xpath(xpath));

            // Get the response body as text
            String responseBody = responseElement.getText();

            // Parse the response as a JSON object
            JSONObject jsonObject = new JSONObject(responseBody);
            System.out.println("data"+jsonObject);

            // Extract the "data" object and return it
            return jsonObject;
        } catch (Exception e) {
            // Handle any exceptions (e.g., element not found, invalid JSON)
            throw new Exception("Error extracting data object: " + e.getMessage(), e);
        }
    }

    /**
     * Method to extract all IDs from the dynamic table.
     *
     * @param xpath     XPath to locate the table records
     * @return List<String> containing all IDs from the table
     */
    public List<String> getValuesColFromDynamicTable(String xpath) {
        List<String> idList = new ArrayList<>(); // List to store IDs

        try {
            // Find all elements matching the XPath
            List<WebElement> webDriverElements = driver.findElements(By.xpath(xpath));

            // Iterate through the list and extract text for each element
            for (WebElement element : webDriverElements) {
                String elementText = element.getText().trim();
                idList.add(elementText); // Add the text (ID) to the list
                System.out.println("Element Found: " + elementText);
            }

        } catch (Exception exception) {
            System.err.println("Exception occurred: " + exception.getMessage());
            logger.error("Exception in extracting IDs from table: ", exception);
        }

        return idList; // Return the list of IDs
    }


    /**
     * Reusable method to get the status of elements and find the active element.
     *
     * @param xpath     XPath to locate the list of elements
     * @return String Text of the active element or the last non-active element
     */

    public  String getStatusCode(String xpath) {
        try {
            // Locate elements using the provided XPath
            List<WebElement> elementsList = driver.findElements(By.xpath(xpath));

            System.out.println("Total elements found: " + elementsList.size());

            String result = "No active element found"; // Default response

            for (WebElement element : elementsList) {
                // Get the class attribute and text of the current element
                String classAttribute = element.getAttribute("class");
                String elementText = element.getText();

                System.out.println("Element text: " + elementText);
                System.out.println("Element class attribute: " + classAttribute);

                // Check if the class attribute contains "active"
                if (classAttribute.contains("active")) {
                    System.out.println("Highlighted (Active) Element Found: " + elementText);
                    return elementText; // Return the text of the active element
                } else {
                    System.out.println("Non-active Element Found: " + elementText);
                    result = elementText; // Update result with the last non-active element
                }
            }

            return result; // Return the last non-active element's text if no active element found

        } catch (Exception e) {
            System.err.println("Exception occurred in getStatus method: " + e.getMessage());
            // Return error message in case of an exception
            return "Status Code: 500, Error: " + e.getMessage();
        }
    }






    /*
     * public static void setDriver(WebDriver driverInstance) { driver =
     * driverInstance; }
     */

    public String elementActivatedResult(WebElement loc) {
        try {
            WebElement element = driver.findElement((By) loc);
            // Check if the element is displayed and enabled
            if (element.isDisplayed() && element.isEnabled()) {
                return "true";
            } else {
                return "false";
            }
        } catch (Exception e) {
            logger.error("Element not activated {}: {}", loc, e.getMessage());
            return "error";  // Returning "error" instead of false for exceptions
        }
    }
    public boolean isElementActivated(By loc) {
        try {
            WebElement element = driver.findElement(loc);
            // Check if the element is displayed and enabled
            return element.isDisplayed() && element.isEnabled();
        } catch (Exception e) {
            logger.error("element not activated {}: {}", loc, e.getMessage());
            return false;
        }
    }
    public boolean isElementNotActivated(By loc) {
        try {
            WebElement element = driver.findElement(loc);
            // Check if the element is displayed and not enabled
            return element.isDisplayed() && !element.isEnabled();
        } catch (Exception e) {
            // If the element is not found or any exception occurs, assume it's not enabled
            return true;
        }
    }



    public String getText(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return element.getText();
        } catch (Exception e) {
            logger.error("Failed to get text from element with locator {}: {}", locator, e.getMessage());
            return "";
        }
    }

    public void waitForPageToLoad(WebDriver driver, Duration timeout) {
        // WebDriverWait wait = new WebDriverWait(driver, timeout);
        this.wait = new WebDriverWait(driver, timeout);
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete");
            }
        });
    }

    public void clickMethod(By locator) throws InterruptedException {
        Thread.sleep(1000);
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

            if (element.isDisplayed() && element.isEnabled()) {
                element.click();
                logger.info("User clicks the button");
            } else {
                logger.info("Element is either not displayed or not enabled");
            }
        } catch (NoSuchElementException e) {
            logger.error("Element not found: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
        }

    }
//		try
//		{
//
//			if(driver.findElement(locator).isDisplayed()) {
//
//				if(driver.findElement(locator).isEnabled())
//				{
//					driver.findElement(locator).click();
//					logger.info("User clicks the button");
//				}
//			}
//		}
//		catch(NoSuchElementException e) {
//			logger.info(e.getMessage());
//		}
//		catch(Exception e) {
//			logger.info(e.getMessage());
//		}



    public void verifyToastMessage(String expectedMessage) {
        try {
           // Thread.sleep(1000);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait for the toast notification to appear
            WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'Toastify__toast-body')][@role='alert']")));

            // Verify the toast message
            String toastMessage = toast.getText();
           // if (toastMessage.contains(expectedMessage)) {
            //     if (toastMessage.equals(expectedMessage)) {
            Thread.sleep(3000);
            Assert.assertEquals(toastMessage,expectedMessage);
            logger.info("Toast message is correct:{} " , toastMessage);
//            } else {
//                logger.info("Toast message is incorrect. Expected:{} but found:{} " ,expectedMessage,toastMessage);
//            }
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    public void clickUsingJavaScript(By loc) {
        try {
            JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver; // Use 'driver' instead of 'WebDriver'
            javascriptExecutor.executeScript("arguments[0].click();", driver.findElement(loc)); // Use 'driver' instead of 'WebDriver'
            logger.info("User clicks element using Javascript executor {}",loc);
        } catch (Exception e) {
            logger.error("Failed to click on element using Javascript executor {}: {}", loc, e.getMessage());
        }
    }

    /**
     *User select Checkboxes from avail list
     * @param  indexToSelect
     */

    public void userSelectCheckboxesFromAvailList(String indexToSelect) throws Exception {
        try {
            // Split the input string into an array of index strings
            String[] indexArray = indexToSelect.split(",");

            // Find all the checkboxes within the container
            JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;

            // Loop through the index array and select each checkbox
            for (String index : indexArray) {
                int idx = Integer.parseInt(index.trim()) ;
                WebElement checkbox = driver.findElement(By.xpath("//div[@class='draggable-table-header main-box']["+idx+"]//input"));
                javascriptExecutor.executeScript("arguments[0].click();", checkbox); // Use 'driver' instead of 'WebDriver'

            }

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            logger.error(e.getMessage());
            throw new Exception("unable to select check boxes from available list "+indexToSelect+"");
        }
    }

    /**
     * verification Of Vales Available In Both The TablesAfterSelectionOfCheckboxes
     */
    public void verificationOfValesAvailableInBothTheTablesAfterSelectionOfCheckboxes() {
        try {
                // Retrieve all phone numbers from the "Selected Numbers" section
                List<WebElement> availableRecords = driver.findElements(By.xpath("//div[@class='mx-2'][2]"));

                // Retrieve all phone numbers from the "Available Numbers" section
                List<WebElement> selectedRecords = driver.findElements(By.xpath("//div[@class='first-item']"));

                // Convert the Available numbers to a set of strings for easy lookup
                Set<String> availableRec = availableRecords.stream()
                        .map(WebElement::getText)
                        .collect(Collectors.toSet());

                // Iterate through each phone number in the "Selected Numbers" section
                for (WebElement selectedRec : selectedRecords) {
                    String selectedRecs = selectedRec.getText();

                    // Verify that the phone number is also present in the "Selected Numbers" section
                    assertTrue(availableRec.contains(selectedRecs),
                            "Phone number " + selectedRec + " is not present in the Selected Numbers section");
                }
                logger.info("Verified both the lists are same");

            } catch (Exception e) {
                // Replace false with actual failure check if necessary
                logger.error(e.getMessage());
                throw e;
            }
        }
    public void userDragAndDropRecordsToTheSelectedTable(String indexToSelect){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Adjust the timeout as needed
            String[] indexArray = indexToSelect.split(",");
            WebElement selectedTable = driver.findElement(By.xpath("//*[@id='page-content-wrapper']/div/form/div[2]/div[2]/div/div[3]"));
            Actions actions = new Actions(driver);
            JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver; // Use 'driver' instead of 'WebDriver'

            for (String index : indexArray) {
                int idx = Integer.parseInt(index.trim());
                // Locate the numberElement
                WebElement Element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='draggable-table-header main-box'][" + idx + "]//input")));

                // Ensure the element is in view
                javascriptExecutor.executeScript("arguments[0].scrollIntoView(true);", Element);

                // Locate the second element if needed
                WebElement numberEle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='draggable-table-header main-box'][" + (idx + 2) + "]")));

                // Perform drag and drop
                actions.moveToElement(Element)
                        .clickAndHold(Element)
                        .moveToElement(selectedTable)
                        .release(selectedTable)
                        .build()
                        .perform();
            }
            }
        catch (Exception e) {
            // Replace false with actual failure check if necessary
            logger.error(e.getMessage());
            throw e;
        }
    }

    //method for drag drop the elements of rule set create/edit
//    public void userDragAndDropRecordsToTheSelectedTableTimeRUleSet(String indexToSelect){
//        try {
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Adjust the timeout as needed
//            String[] indexArray = indexToSelect.split(",");
//            WebElement selectedTable = driver.findElement(By.xpath("//div[contains(@class,'row')]/div[2]/div[1]/div[3]"));
//            Actions actions = new Actions(driver);
//            JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver; // Use 'driver' instead of 'WebDriver'
//
//            for (String index : indexArray) {
//                int idx = Integer.parseInt(index.trim());
//                // Locate the numberElement
//                WebElement Element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='draggable-table-header main-box'][" + idx + "]//input")));
//
//                // Ensure the element is in view
//                javascriptExecutor.executeScript("arguments[0].scrollIntoView(true);", Element);
//
//                // Locate the second element if needed
//                WebElement numberEle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='draggable-table-header main-box'][" + (idx + 2) + "]")));
//
//                // Perform drag and drop
//                actions.moveToElement(Element)
//                        .clickAndHold(Element)
//                        .moveToElement(selectedTable)
//                        .release(selectedTable)
//                        .build()
//                        .perform();
//            }
//        }
//        catch (Exception e) {
//            // Replace false with actual failure check if necessary
//            logger.error(e.getMessage());
//            throw e;
//        }
//    }


    public void userDragAndDropRecordsToTheSelectedTableRuleSet(String indexToSelect){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Adjust the timeout as needed
            String[] indexArray = indexToSelect.split(",");
            WebElement selectedTable = driver.findElement(By.xpath("//*[@id='page-content-wrapper']/div/form/div[3]/div[2]/div/div[3]"));
            Actions actions = new Actions(driver);
            JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver; // Use 'driver' instead of 'WebDriver'

            for (String index : indexArray) {
                int idx = Integer.parseInt(index.trim());
                // Locate the numberElement
                WebElement Element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='draggable-table-header main-box'][" + idx + "]//input")));

                // Ensure the element is in view
                javascriptExecutor.executeScript("arguments[0].scrollIntoView(true);", Element);

                // Locate the second element if needed
                WebElement numberEle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='draggable-table-header main-box'][" + (idx + 2) + "]")));

                // Perform drag and drop
                actions.moveToElement(Element)
                        .clickAndHold(Element)
                        .moveToElement(selectedTable)
                        .release(selectedTable)
                        .build()
                        .perform();
            }
        }
        catch (Exception e) {
            // Replace false with actual failure check if necessary
            logger.error(e.getMessage());
            throw e;
        }
    }

    /**
     *
     */
    public void verificationOfValuesAvailableOnlyInSelectedSectionAfterRecordsDragAndDropDone () {
            try {
                List<WebElement> availableRecords = driver.findElements(By.xpath("//div[@class='mx-2'][2]"));

                // Retrieve all phone numbers from the "Available Numbers" section
                List<WebElement> selectedRecords = driver.findElements(By.xpath("//div[@class='first-item']"));

                // Retrieve all phone numbers from the "Available Numbers" section
                Set<String> availableRec = availableRecords.stream()
                        .map(WebElement::getText)
                        .collect(Collectors.toSet());
                // Check each number in the "Selected Numbers" section

                for (WebElement selected : selectedRecords) {
                    String selectedRec = selected.getText();


                    if (availableRec.contains(selectedRec)) {
                        // log.info("Verified numbers not available in Available Numbers table");
                        throw new AssertionError("Records " + availableRec + " is present in the Selected section, but should not be in the Available section");

                    }
                }
                //  logger.info("Verified records in Selected Numbers table{}", selectedRec.toString());

            } catch (Exception e) {
                // Replace false with actual failure check if necessary
                logger.error(e.getMessage());
                throw e;
            }
        }
    public Set<String>  fetchValuesFromSelectedList() {
        try {

            // Retrieve all phone numbers from the "Selected Numbers" section
            List<WebElement> selectedRecords = driver.findElements(By.xpath("//div[@class='first-item']"));


            // Convert the selected numbers to a set of strings for easy lookup
            Set<String> selectedRec = selectedRecords.stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toSet());
            logger.info("Fetch values from Selected List");

            return selectedRec; // Return the set of selected phone numbers

        } catch (Exception e) {
            logger.error(e.getMessage());
            return Set.of(); // Return an empty set in case of an error

        }
    }
    /**
     * verification Of Values Available only in Available after Uncheck values in Available table
     */
    public void verificationOfValuesAvailableOnlyInAvailableTablesAfterUncheckValuesInAvailableTable(String ValueToUncheck) {
        try {

            // Retrieve all phone numbers from the "Selected Numbers" section
            List<WebElement> selectedRecords = driver.findElements(By.xpath("//div[@class='first-item']"));

            // Retrieve all phone numbers from the "Available Numbers" section
            List<WebElement> availableRecords = driver.findElements(By.xpath("//div[@class='mx-2'][2]"));

            // Convert the Available numbers to a set of strings for easy lookup
            Set<String> availableRec = availableRecords.stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toSet());
            // Convert the selected numbers to a set of strings for easy lookup
            Set<String> selectedRec = selectedRecords.stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toSet());

            // Verify that the phone number is not present in the "Selected Numbers" section
            assertFalse(selectedRec.contains(ValueToUncheck),
                    "Phone number " + selectedRec + " is present in the Selected Numbers section");
            assertTrue(availableRec.contains(ValueToUncheck),
                    "Phone number " + availableRec + " is not present in the Available Numbers section");

            logger.info("verified Of Values Available only in Available after Uncheck values in Available table");

        } catch (Exception e) {
            // Replace false with actual failure check if necessary
            logger.error(e.getMessage());
            throw e;
        }
    }


    public void clickElementMethod(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            if (element != null) {
                element.click();
            }
            logger.info("Clicked on element with locator: {}", locator);
        } catch (Exception e) {
            logger.error("Failed to click on element with locator {}: {}", locator, e.getMessage());
            throw new RuntimeException("Failed to click element", e);
        }
    }

    public String getTextMethod(By locator) {
        String elementText= driver.findElement(locator).getText();
        return elementText;
    }
    public String getValue(By locator) {
        try {
            // WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            String elementText = (String) js.executeScript("return arguments[0].value;", element);
            logger.info("Text retrieved from the element using JavaScript: {}", elementText);
            return elementText;
            //logger.info("Get Text for text {}", element.getText());
            //return element.getText();
        } catch (Exception e) {
            logger.error("Failed to get text from element with locator {}: {}", locator, e.getMessage());
            return "";
        }
    }

    /**
     * Clear Text in Text Box
     * @param locator locator to fetch webelement
     * @return true is text is cleared else return false
     */
    public boolean clearText(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            // If the text is still present, use JavaScript to clear it
            if (!element.getAttribute("value").isEmpty()) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].value = '';", element);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void setClipboardContents(String text) {
        StringSelection stringSelection = new StringSelection(text);
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(stringSelection, null);
    }

    public static String getClipboardContents() {
        String result = "";
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            Transferable contents = clipboard.getContents(null);
            if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                result = (String) contents.getTransferData(DataFlavor.stringFlavor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }


    /**
     *
     */
//    public void verifyButtonOrTextInTable(String button) {
//        try {
//            WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));
//            // Locate the button based on the provided button name
//            WebElement activatedButton = driver.findElement(By.xpath(
//                    "//button[@class='w-11rem px-1 py-0 m-0 mb-3 h-48 fs-6 temporal-rule-set btn btn-primary'][text()='" + button + "']"));
//
//            // Check if the button is displayed
//            if (activatedButton.isDisplayed()) {
//                logger.info("Button '{}' is displayed in the table.", button);
//            } else {
//                logger.error("Button '{}' is not displayed in the table.", button);
//            }
//        } catch (NoSuchElementException e) {
//            logger.error("Button '{}' not found: {}", button, e.getMessage());
//        } catch (Exception e) {
//            logger.error("Exception occurred while verifying button or text: {}", e.getMessage());
//        }
//    }
//    public void verifyButtonOrTextInTable(String column, String button) {
//        if (!column.isEmpty()) {
//            WebElement tableElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
//                    "//th[normalize-space()='" + column + "']")));
//            if (tableElement.isDisplayed()) {
//                logger.info("Text " + column + " found in table");
//            }
//        } else if (!button.isEmpty()) {
//            WebElement buttonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
//                    "//button[@class='w-11rem px-1 py-0 m-0 mb-3 h-48 fs-6 temporal-rule-set btn btn-primary'][text()='" + button + "']")));
//            if (buttonElement.isDisplayed()) {
//                logger.info("Button " + button + " is visible");
//            }
//        }
//    }

    public void verifyButtonOrTextInTable(String button) throws InterruptedException {

    try {
        if (!button.isEmpty()) {
            WebElement buttonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                    "//td//button[@type='button'][text()='" + button + "']")));
            if (buttonElement.isDisplayed()) {
                logger.info("Button " + button + " is visible");
            }
        }
        else {
            Thread.sleep(4000);
            List<WebElement> webDriverElements = driver.findElements(By.xpath("//tbody[@class='table-body']//tr//td[@tabindex='0']//div"));
            //Iterate through the list and check if the account name exists //tbody[@class='table-body']//tr//td//div
            logger.info("table content displayed");
            int tableSize = webDriverElements.size();
            if (tableSize > 0) {
                logger.info("Table Exists");
            } else {
                logger.error("Table does not exists");
            }
            Thread.sleep(4000);
        }

        } catch (NoSuchElementException e) {
            logger.error("Dropdown option not displayed: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
        }
    }
    /**
     * Selects a value from a dropdown by typing and selecting the value.
     * @param field The label of the dropdown to identify it
     * @param valueToSelect The value to select from the dropdown
     */
    public void selectDropdownValue(String field, String valueToSelect) {
        try {
            Thread.sleep(2000);
            WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));

            Actions actions = new Actions(driver);

            // Locate the dropdown container based on the label
            WebElement dropdownContainer = driver.findElement(By.xpath("//label[contains(text(),'" + field + "')]/following::div[contains(@class,'select__input-container css')][1]"));
            dropdownContainer.click();

            // Wait until the dropdown options are visible
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'select__menu')]")));

            // Get the input field inside the dropdown
            WebElement inputField = dropdownContainer.findElement(By.xpath(".//input[@class='select__input']"));

            // Type the desired value
            inputField.sendKeys(valueToSelect);

            // Wait a bit for the options to filter
            Thread.sleep(2000);

            // Press Enter to select the filtered option
            inputField.sendKeys(Keys.ENTER);

            // Alternatively, manually locate and click the option
            List<WebElement> dropdownOptions = driver.findElements(By.xpath("//div[contains(@class,'select__option')]"));
            for (WebElement option : dropdownOptions) {
                if (option.getText().equals(valueToSelect)) {
                    actions.moveToElement(option).click().perform();
                    break;
                }
            }
logger.info("Selected Fields{} and Dropdown{}",field,valueToSelect);
            // Add a short wait to ensure the selection has been made
            Thread.sleep(1000);
        } catch (NoSuchElementException e) {
            logger.error("Dropdown option not displayed: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
        }
    }


    /**
     * Selects a value from a dropdown by typing and selecting the value.
     *
     * @param valueToSelect The value to select from the dropdown
     */
    public void selectGlobalAccountDropdownValue(String valueToSelect) {
        try {
            Thread.sleep(3000);
            WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));

            Actions actions = new Actions(driver);

            // Locate the dropdown container based on the label
            WebElement dropdownContainer = driver.findElement(By.xpath("//*[@id='topnavmenu']//div[contains(@class,'select__input-container css')][1]"));
            dropdownContainer.click();

            // Wait until the dropdown options are visible
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'select__menu')]")));

            // Get the input field inside the dropdown
            WebElement inputField = dropdownContainer.findElement(By.xpath(".//input[@class='select__input']"));

            // Type the desired value
            inputField.sendKeys(valueToSelect);

            // Wait a bit for the options to filter
            Thread.sleep(2000);

            // Press Enter to select the filtered option
            inputField.sendKeys(Keys.ENTER);

            // Alternatively, manually locate and click the option
            List<WebElement> dropdownOptions = driver.findElements(By.xpath("//div[contains(@class,'select__option')]"));
            for (WebElement option : dropdownOptions) {
                if (option.getText().equals(valueToSelect)) {
                    actions.moveToElement(option).click().perform();
                    break;
                }
            }
            logger.info("Selected Dropdown Value{} for Global Account",valueToSelect);
            // Add a short wait to ensure the selection has been made
            Thread.sleep(1000);
        } catch (NoSuchElementException e) {
            logger.error("Dropdown option not displayed: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
        }
    }


    /**
     * Selects a value from a dropdown by typing and selecting the value.
     *
     * @param valueToSelect The value to select from the dropdown
     */
    public void selectAccountDropdownValueForTAF(String valueToSelect) {
        try {
            Thread.sleep(2000);
            WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));

            Actions actions = new Actions(driver);

            // Locate the dropdown container based on the label
            WebElement dropdownContainer = driver.findElement(By.xpath("//div[text()='Account Selection:']/following::div[@class='select__value-container css-hlgwow']//div[@class='select__input-container css-19bb58m'][1]"));
            dropdownContainer.click();

            // Wait until the dropdown options are visible
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'select__menu')]")));

            // Get the input field inside the dropdown
            WebElement inputField = dropdownContainer.findElement(By.xpath(".//input[@class='select__input']"));

            // Type the desired value
            inputField.sendKeys(valueToSelect);

            // Wait a bit for the options to filter
            Thread.sleep(2000);

            // Press Enter to select the filtered option
            inputField.sendKeys(Keys.ENTER);

            // Alternatively, manually locate and click the option
            List<WebElement> dropdownOptions = driver.findElements(By.xpath("//div[contains(@class,'select__option')]"));
            for (WebElement option : dropdownOptions) {
                if (option.getText().equals(valueToSelect)) {
                    actions.moveToElement(option).click().perform();
                    break;
                }
            }
            logger.info("Selected Dropdown Value{} for Global Account",valueToSelect);
            // Add a short wait to ensure the selection has been made
            Thread.sleep(1000);
        } catch (NoSuchElementException e) {
            logger.error("Dropdown option not displayed: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
        }
    }

    public void selectDropdownValueWithoutEnteringSearchValue(String field, String valueToSelect) {
        try {
            WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));

            Actions actions = new Actions(driver);

            // Locate the dropdown container based on the label
            WebElement dropdownContainer = driver.findElement(By.xpath("//label[contains(text(),'" + field + "')]/following::div[contains(@class,'select__value-container')][1]"));
            dropdownContainer.click();

            // Wait until the dropdown options are visible
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'select__menu')]")));

            Thread.sleep(2000);

            List<WebElement> dropdownOptions = driver.findElements(By.xpath("//div[contains(@class,'select__option')]"));
            for (WebElement option : dropdownOptions) {
                if (option.getText().equals(valueToSelect)) {
                    actions.moveToElement(option).click().perform();
                    break;
                }
            }
            logger.info("Selected Fields {} and Dropdown value {}",field,valueToSelect);
            // Add a short wait to ensure the selection has been made
            Thread.sleep(1000);
        } catch (NoSuchElementException e) {
            logger.error("Dropdown option not displayed for the field: {} " , e.getMessage());
        } catch (Exception e) {
            logger.error("Exception occurred while selecting value from Dropdown:{} " , e.getMessage());
        }
    }

    public void selectDropdownValueUsingAnotherField(String field,String index,String valueToSelect) {
        try {
            WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));

            Actions actions = new Actions(driver);

            // Locate the dropdown container based on the label
            WebElement dropdownContainer = driver.findElement(By.xpath("//*[contains(text(),'"+field+"')]/following::div[contains(@class,'select__value-container')]["+index+"]"));
            dropdownContainer.click();

            // Wait until the dropdown options are visible
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'select__menu')]")));

            Thread.sleep(2000);

            // Alternatively, manually locate and click the option
            List<WebElement> dropdownOptions = driver.findElements(By.xpath("//div[contains(@class,'select__option')]"));
            for (WebElement option : dropdownOptions) {
                if (option.getText().equals(valueToSelect)) {
                    actions.moveToElement(option).click().perform();
                    break;
                }
            }
            logger.info("Selected Fields {} and Dropdown{}",field,valueToSelect);
            // Add a short wait to ensure the selection has been made
            Thread.sleep(1000);
        } catch (NoSuchElementException e) {
            logger.error("Dropdown option not displayed: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
        }
    }

    public void scrollIntoView(By locator) {
        try {
            if (driver instanceof JavascriptExecutor) {
                JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
                jsExecutor.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(locator));
                logger.info("Scroll to View Element {}", locator);
            } else {
                throw new IllegalStateException("Driver does not support JavaScript.");
            }
        }
        catch (Exception e){
            logger.error("Exception occurred while Scroll to View Element {}", locator);

        }
    }


    public boolean isDisplayedMethod(By locator) {
        explicitWaitForElementVisibility(locator);
        return driver.findElement(locator).isDisplayed();
    }

    public void sendKeysMethod(By locator, String text) {
        try {
            // Wait for the element to be visible and enabled
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            // Send the text
            element.sendKeys(text);
            logger.info("Entered Text: {}", text);
        } catch (Exception e) {
            logger.error("An error occurred while sending keys to the element: {}", e.getMessage());
        }
    }

    public void sendKeysMethod1(By locator, String text) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.clear();  // Clear existing text
            element.sendKeys(text);
            logger.info("Entered text '{}' into element with locator: {}", text, locator);
        } catch (Exception e) {
            //logger.error("Failed to enter text '{}' into element with locator {}: {}", text, locator, e.getMessage());
            throw new RuntimeException("Failed to enter text", e);
        }
    }
//	public static void sendKeysMethod(By loactor,String text)
//	{
//		driver.findElement(loactor).sendKeys(getproperties().getProperty(text));
//	}

    public void handleAlert() throws InterruptedException {
        if (isAlertPresent()) {
            Alert alert = driver.switchTo().alert();
            Thread.sleep(1000);
            alert.accept();
            Thread.sleep(2000);
            // System.out.println("successfully closed the alert");
            //driver.navigate().to(Url);
        }
    }

    public boolean isAlertPresent() throws InterruptedException {
        boolean foundAlert = false;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            foundAlert = true;
        } catch (TimeoutException eTO) {
            foundAlert = false;
            // System.out.println("Alert is not present");
        }
        return foundAlert;
    }

    public void explicitWaitForElementVisibility(By locator) {
        By element = locator;
        //WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(15));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }

    public void explicitWaitForClickableElement(WebDriver driver, WebElement ele) {
        WebElement element = ele;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void explicitWaitForAlert(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
    }


    // added new static method to read the property file , can be called in launch for reuse.
    public static Properties getproperties() {
        ///wlctestclass/src/main/java/Utility/config.properties
        //System.getProperty("user.dir") + "System.getProperty("user.dir") + "
        //
        Properties properties = new Properties();

        //try (FileInputStream fileInputStream = new FileInputStream(System.getProperty("user.dir") + "\\wlctestclass\\src\\main\\java\\Utility\\config.properties"))
        try (FileInputStream fileInputStream = new FileInputStream("D:\\selenium\\autowlc\\src\\main\\java\\Utility\\config.properties")) {
            properties.load(fileInputStream);
        } catch (FileNotFoundException fnfe) {
            System.out.println("The properties file is not found please validate the config." + fnfe.getMessage());

            logger.info("file not found", fnfe.getMessage());
            System.exit(1);

        } catch (IOException e) {
            e.printStackTrace();
        }
        // s= properties.getProperty(key);
        return properties;
    }


    //	private static final ExpectedCondition<Alert> TRUE = null;
//	
    public String getScreenshot(String testName) {
        // Date format for unique screenshot names
        DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss");
        Date date = new Date();
        String timestamp = dateFormat.format(date);

        // Take screenshot and save it to a file
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        // Define the path where the screenshot will be saved
        String screenshotPath = System.getProperty("user.dir") + "/Screenshot/" + testName + "_" + timestamp + ".png";
        File destinationFile = new File(screenshotPath);

        try {
            FileUtils.copyFile(sourceFile, destinationFile);
        } catch (IOException e) {
            logger.error("Screenshot capture failed: {}", e.getMessage());
        }

        return screenshotPath;
    }


    public static void getUploadFile(String filepath) throws InterruptedException, AWTException {
        String s = filepath;
        Thread.sleep(2000);
        setClipboardData(s);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(2000);
    }

    public static void setClipboardData(String string) throws InterruptedException {
        StringSelection stringSelection = new StringSelection(string);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
        Thread.sleep(2000);
    }


    public String getSaltString1() {
        String SALTCHARS = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 10) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;
    }

    public String getSaltString() {
        String SALTCHARS = "0123456789";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 6) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;
    }

    //random email generate method

    public static String generateRandomEmail() {
//        // Generate a random UUID (Universally Unique Identifier)
//        UUID uuid = UUID.randomUUID();
//
//        // Convert the UUID to a string and format it as an email address
//        String email = uuid.toString() + "@mailinator.com";
//        // String randomEmail = generateRandomEmail();
//
//        // return randomEmail;
//        return email;
        // Generate a random string of 10 alphabets
        String SALTCHARS = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 10) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String randomString = salt.toString();

        // Format it as an email address
        String email = randomString + "@mailinator.com";
        return email;
    }
    public static String generateRandomUsername() {
        // Generate a random string of 10 alphabets
        String SALTCHARS = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 10) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String randomString = salt.toString();

        // Format it as an email address
        String email = randomString + "-UserName";
        return email;
    }

    public static boolean isUrlReachable(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("HEAD");
            int responseCode = connection.getResponseCode();
            //200-299: Successful responses & 300-399: Redirection messages : These are not errors.
            return (200 == responseCode);
        } catch (IOException e) {
            System.out.println("Error checking URL: " + e.getMessage());
            return false;
        }
    }



    public static boolean isStringNullOrEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

}
