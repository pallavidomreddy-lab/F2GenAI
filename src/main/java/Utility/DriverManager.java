package Utility;

import StepDefinition.LoginStepDefinition;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {

    private static Logger log = CommonPage.getLogger(DriverManager.class);
    private static String driverPath = EnvironmentConfigurations.getProperty(Proprtykeys.DRIVER_PATH_CHROME);
    static WebDriver webDriver;

    public static WebDriver SetDriver(String browser) {
        try {
            if (browser.equalsIgnoreCase("chrome")) {
                //String chromeDriverPath = System.getProperty("user.dir") + "\\Drivers\\chromedriver.exe";
                //System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + driverPath);
                String chromeDriverPath = System.getProperty("user.dir") + driverPath;
                log.info("ChromDrvier path:::::: {}" , chromeDriverPath);
                System.setProperty("webdriver.chrome.driver", chromeDriverPath);
               // ChromeOptions options = new ChromeOptions();
              //  options.addArguments("–-headless");
//                ChromeOptions options = new ChromeOptions();
//                options.addArguments("--no-sandbox");
//                options.addArguments("--disable-gpu");
//                options.addArguments("--disable-extensions");
//                // below line is to be avoided.
//                options.setBinary("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");
              //  webDriver = new ChromeDriver(options);
                ChromeDriverService service = new ChromeDriverService.Builder().withBuildCheckDisabled(true).build();
                webDriver = new ChromeDriver(service);

                log.info("Chrome Driver Initialized Successfully: {}", webDriver);
            } else if (browser.equalsIgnoreCase("edge")) {
                System.setProperty("webdriver.edge.driver", driverPath);
                webDriver = new EdgeDriver();
            }
            webDriver.manage().deleteAllCookies();
            webDriver.manage().window().maximize();
        } catch (Exception exception) {
            log.info("Exception occurred at SetDriver(){}", exception.getMessage());
        }
        return webDriver;
    }
public static void  Logout() throws InterruptedException {
    LoginStepDefinition loginStepDefinition = new LoginStepDefinition(new DriverManager());
    loginStepDefinition.Logout_from_application();

    }
    public static void driverQuit(WebDriver webDriver) {
        try {
            if (webDriver != null) {
               // webDriver.close();
                log.info("!!!!!! driver quit start {}",webDriver);
                webDriver.quit();
                log.info("!!!!!! driver quit {}",webDriver);
                log.info("Driver Closed Successfully");
            }
        } catch (Exception exception) {
            log.info("Exception occurred while closing the driver: ", exception.getMessage());
        }
    }

    public WebDriver getDriver() {
        return webDriver;
    }

}
