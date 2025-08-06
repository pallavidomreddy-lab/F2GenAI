package StepDefinition;

import Utility.CommonPage;
import Utility.DriverManager;
import Utility.EnvironmentConfigurations;
import Utility.Proprtykeys;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.net.SocketException;

public class Hooks {
    WebDriver webDriver;

    private static ExtentReports extent;
    private static ExtentSparkReporter sparkReporter;
    private static ThreadLocal<Throwable> lastException = new ThreadLocal<>();

    private static final Logger log = CommonPage.getLogger(Hooks.class);
    LoginStepDefinition loginStepDefinition;
    static {
        Configurator.initialize(null, "src/main/resource/log4j2.xml");
    }
    @BeforeClass(alwaysRun = true)
    public static void setupReport() {
        ExtentReportListener.setupReport();
    }

    @Before(order = 1)
    public void beforeScenario(Scenario scenario) {
        log.info("Starting scenario: {}",scenario.getName());
        String featureName = extractFeatureName(scenario);
        String scenarioName = scenario.getName();
        log.info("Feature Name:{}",featureName);
        log.info("Scenario Name:{}",scenarioName);
       // ExtentReportListener.createTest(scenario.getName());
        ExtentReportListener.createTest(featureName,scenarioName);
    }

    @Before(order = 2)
    public void setup() throws SocketException {
        try {
            if (this.webDriver == null) {
                String browser = EnvironmentConfigurations.getProperty(Proprtykeys.BROWSER);
                log.info("Setting up the browser: {}", browser);
                this.webDriver = DriverManager.SetDriver(browser);
                log.info("Webdriver created successfully: {}", webDriver.getTitle());
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            log.error("Error during setup: {} ", exception.getMessage());

        }
    }

    @After(order = 2)
    public void afterScenario(Scenario scenario) {
        try {
            String featureName = extractFeatureName(scenario);
            boolean isFailed = scenario.isFailed();
            log.info("Ending scenario: {}", scenario.getName());
            //ExtentReportListener.addFeatureNameToReport(featureName);
            //  ExtentReportListener.logScenarioResult(scenario.isFailed(), scenario.getName());

            ExtentReportListener.logScenarioResultforSummary(isFailed, featureName, scenario.getName());
            //Display Screenshot and exception if scenario is failed
            if (isFailed) {
                captureFailureDetails(scenario);
                log.error("Scenario failed: {}", scenario.getName());
            }
            if (scenario.getSourceTagNames().contains("@excludeFromAfterHook")) {
                log.info("Exclude Logout");
            }
            else{
                DriverManager.Logout();
                }
          //  DriverManager.driverQuit(webDriver);

        } catch (Exception exception) {
            log.error("Exception at afterScenario: {}", exception.getMessage());
        }
    }
    @After(order = 1)
    public void afterScenarioDriverQuit(Scenario scenario) {
        try {
          ExtentReportListener.flushReport();
           log.info("Extent Report Flush Successfully");
            DriverManager.driverQuit(webDriver);
            log.info("Driver Quit Successfully");

        } catch (Exception exception) {
            log.error("afterScenarioDriverQuit: {}", exception.getMessage());
        }
    }
    @AfterAll
    public static void afterAllTests() {
        try {
            ExtentReportListener.flushReportWithSummary();
            log.info("Extent Report Generated Successfully with table");
        } catch (Exception exception) {
            log.error("Exception at afterAll: {}", exception.getMessage());
        }
    }
    private String extractFeatureName(Scenario scenario) {
        // Logic to extract the feature name, for example from the URI or a tag
        String[] pathParts = scenario.getUri().toString().split("/");
        return pathParts[pathParts.length - 1]; // Assuming the feature name is the last part of the URI
    }
    private void captureScreenshot(Scenario scenario) {
        TakesScreenshot screenshotDriver = (TakesScreenshot) webDriver;
        File screenshot = screenshotDriver.getScreenshotAs(OutputType.FILE);
        String screenshotFileName = scenario.getName().replaceAll(" ", "_") + ".png";
        //File destinationFile = new File(System.getProperty("user.dir") + "/target/screenshots/" + screenshotFileName);
        File destinationFile = new File( "target/extent-reports/screenshots/" + screenshotFileName);

        try {
            FileUtils.copyFile(screenshot, destinationFile);
            log.info("Screenshot saved to file absolute : {}", destinationFile.getAbsolutePath());

            // Add screenshot to the Extent report
            if (ExtentReportListener.extentTest != null) {
                // Original --ExtentReportListener.extentTest.addScreenCaptureFromPath(destinationFile.getAbsolutePath(), "Screenshot for: " + scenario.getName());
                ExtentReportListener.extentTest.addScreenCaptureFromPath("screenshots/" + screenshotFileName, "Screenshot for: " + scenario.getName());
            } else {
                log.warn("ExtentTest is null. Unable to attach screenshot.");
            }
        } catch (IOException e) {
            log.error("Failed to capture screenshot: {}", e.getMessage());
        }
    }
    private void captureFailureDetails(Scenario scenario) {
        StringBuilder errorLogs = new StringBuilder();
        errorLogs.append("Error encountered in scenario: ").append(scenario.getName()).append("\n");

        // Retrieve the last exception if it exists
        Throwable throwable = lastException.get();
        if (throwable != null) {
            errorLogs.append("Exception: ").append(throwable.getMessage()).append("\n");
            log.error("Exception: {}", throwable.getMessage());
        }

        // Attach error logs to the report
        ExtentReportListener.attachScenarioLogsToReport(errorLogs.toString(), "Scenario failed: " + scenario.getName());
        captureScreenshot(scenario);
    }

    public static void setLastException(Throwable throwable) {
        lastException.set(throwable);
    }

}
