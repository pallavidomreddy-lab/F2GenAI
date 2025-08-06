package StepDefinition;

import Utility.CommonPage;
import Utility.EnvConfig;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;


public class ExtentReportListener {
    private static ExtentReports extentReports;
    static ExtentTest extentTest;
    private static ExtentSparkReporter sparkReporter;
    private static Logger log = CommonPage.getLogger(ExtentReportListener.class);
    private static Map<String, FeatureData> featureDataMap = new HashMap<>();
    private static class FeatureData {
        int scenarioCount = 0;
        //  int stepCount = 0;
        int passCount = 0;
        int failCount = 0;

        void incrementScenarioCount() {
            scenarioCount++;
        }

//        void incrementStepCount() {
//            stepCount++;
//        }

        void incrementPassCount() {
            passCount++;
        }

        void incrementFailCount() {
            failCount++;
        }
    }

    public static void setupReport() {
        sparkReporter = new ExtentSparkReporter("target/extent-reports/extent-report.html");
        sparkReporter.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.STANDARD);
        sparkReporter.config().setDocumentTitle("CPaaS Report");
        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
    }

    public static void createTest(String featureName, String testName) {
        if (extentReports == null) {
            setupReport();
        }
        extentTest = extentReports.createTest(testName);
        FeatureData featureData = featureDataMap.computeIfAbsent(featureName, k -> new FeatureData());
        featureData.incrementScenarioCount();
    }

//    public static void addFeatureNameToReport(String featureName) {
//        // Logic to add the feature name to the report
//        // For example, you might want to create a new test or log the feature name
//        if (extentTest != null) { // Assuming extentTest is your current test instance
//            extentTest.assignCategory(featureName); // Example method to assign category
//            log.info("Feature name added to report: {}", featureName);
//        }
//    }
    public static void logScenarioResult(boolean isFailed, String scenarioName) {
        try {
            if (extentTest == null) {
                throw new IllegalStateException("ExtentTest is not initialized. Call createTest() before logging results.");
            }
            if (isFailed) {
                extentTest.log(Status.FAIL, "Failed: " + scenarioName);
                log.info("execute fail method");
            } else {
                extentTest.log(Status.PASS, "Passed: " + scenarioName);
                log.info("execute Pass method");

            }
        } catch (Exception exception) {
            log.error("Exception at logScenarioResult:", exception.getMessage());
        }
    }
    public static void logScenarioResultforSummary(boolean isFailed, String featureName, String scenarioName) {
        try {
            if (extentTest == null) {
                throw new IllegalStateException("ExtentTest is not initialized. Call createTest() before logging results.");
            }
            if (isFailed) {
                extentTest.log(Status.FAIL, "Failed: " + scenarioName);
                log.info("Scenario failed: " + scenarioName);
                featureDataMap.computeIfPresent(featureName, (k, v) -> { v.incrementFailCount(); return v; });
                //  featureDataMap.computeIfPresent(featureName, (k, v) -> { v.incrementStepCount(); return v; });

            } else {
                extentTest.log(Status.PASS, "Passed: " + scenarioName);
                log.info("Scenario passed: " + scenarioName);
                featureDataMap.computeIfPresent(featureName, (k, v) -> { v.incrementPassCount(); return v; });
                //    featureDataMap.computeIfPresent(featureName, (k, v) -> { v.incrementStepCount(); return v; });

            }
            // featureDataMap.computeIfPresent(featureName, (k, v) -> { v.incrementStepCount(); return v; });
        } catch (Exception exception) {
            log.error("Exception at logScenarioResultforSummary:", exception.getMessage());
        }
    }

    public static void flushReport() {
        log.info("flushReport");
       // addCustomTableToDashboard();
        extentReports.flush();
        log.info("Extent Report flushed.");
    }
    public static void flushReportWithSummary() {
        log.info("flush Report with table");
        addCustomTableToDashboard();
        extentReports.flush();
        log.info("Extent Report flushed with table");
    }
    private static void addCustomTableToDashboard() {
        StringBuilder tableHtml = new StringBuilder();
        String testSuiteEnvironment = EnvConfig.getEnvironment();
        String reportName = "CPaas Suite Report [" + testSuiteEnvironment + "]";
        sparkReporter.config().setReportName(reportName);
        tableHtml.append("<h3>Cpaas Summary Report for Environment: <i>" + testSuiteEnvironment + "</i></h2>")
                .append("<table border='1' style='width:100%;border-collapse:collapse;text-align:center;'>")
                .append("<tr>")
                .append("<th>Feature File Name</th>")
                .append("<th>Scenario Count</th>")
                //  .append("<th>Step Count</th>")
                .append("<th>Pass Count</th>")
                .append("<th>Fail Count</th>")
                .append("<th>Pass %</th>")
                .append("<th>Fail %</th>")
                .append("</tr>");

        int totalScenarioCount = 0;
        //  int totalStepCount = 0;
        int totalPassCount = 0;
        int totalFailCount = 0;

        for (Map.Entry<String, FeatureData> entry : featureDataMap.entrySet()) {
            String featureName = entry.getKey();
            FeatureData data = entry.getValue();

            int scenarioCount = data.scenarioCount;
            //  int stepCount = data.stepCount;
            int passCount = data.passCount;
            int failCount = data.failCount;

            int totalSteps = passCount + failCount;
            double passPercentage = (totalSteps > 0) ? ((double) passCount / totalSteps) * 100 : 0;
            double failPercentage = (totalSteps > 0) ? ((double) failCount / totalSteps) * 100 : 0;

            tableHtml.append("<tr>")
                    .append("<td>").append(featureName).append("</td>")
                    .append("<td>").append(scenarioCount).append("</td>")
                    //   .append("<td>").append(stepCount).append("</td>")
                    .append("<td>").append(passCount).append("</td>")
                    .append("<td>").append(failCount).append("</td>")
                    .append("<td>").append(String.format("%.2f", passPercentage)).append("%</td>")
                    .append("<td>").append(String.format("%.2f", failPercentage)).append("%</td>")
                    .append("</tr>");

            // Update totals
            totalScenarioCount += scenarioCount;
            //  totalStepCount += stepCount;
            totalPassCount += passCount;
            totalFailCount += failCount;
        }

        int totalSteps = totalPassCount + totalFailCount;
        double totalPassPercentage = (totalSteps > 0) ? ((double) totalPassCount / totalSteps) * 100 : 0;
        double totalFailPercentage = (totalSteps > 0) ? ((double) totalFailCount / totalSteps) * 100 : 0;

        tableHtml.append("<tr>")
                .append("<td><b>Total</b></td>")
                .append("<td><b>").append(totalScenarioCount).append("</b></td>")
                //  .append("<td><b>").append(totalStepCount).append("</b></td>")
                .append("<td><b>").append(totalPassCount).append("</b></td>")
                .append("<td><b>").append(totalFailCount).append("</b></td>")
                .append("<td><b>").append(String.format("%.2f", totalPassPercentage)).append("%</b></td>")
                .append("<td><b>").append(String.format("%.2f", totalFailPercentage)).append("%</b></td>")
                .append("</tr>");

        tableHtml.append("</table>");

        // extentTest.info("<br>" +tableHtml.toString());
        if (extentReports != null && extentTest != null) {
            //extentTest.info("<br>" + tableHtml.toString());
            //extentReports.setSystemInfo("Cpass", tableHtml.toString());

            extentReports.addTestRunnerOutput(tableHtml.toString());
        }
    }
    // add exception log to report
    public static void attachScenarioLogsToReport(String logs, String exceptionMessage) {
        if (extentTest != null) {
            extentTest.fail("Logs for failed scenario steps:\n" + logs);
        } else {
            log.warn("ExtentTest is null. Unable to attach logs.");
        }
    }
    // Add log in more detailed as we get ex as in console
    public static void logError(String message, Exception exception) {
        extentTest.fail(message + "\nException: " + exception.getMessage() + "\nCause: " + exception.getCause());
        for (StackTraceElement element : exception.getStackTrace()) {
            extentTest.fail(element.toString());
        }
    }
}