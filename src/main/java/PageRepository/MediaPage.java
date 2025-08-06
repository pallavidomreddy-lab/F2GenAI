package PageRepository;

import Utility.CommonPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MediaPage {
	WebDriver webDriver;
	CommonPage commonPage;
	WebDriverWait webDriverWait;
	private static Logger log = LogManager.getLogger(MediaPage.class);

	public MediaPage(WebDriver webDriver) {
		this.webDriver = webDriver;
		commonPage = new CommonPage(this.webDriver);
	}
	public By MediaMenu = By.xpath("//div[text()='Media']");
	public By MediaText= By.xpath("//h1[text()='Media Portal']");
	public By CreateMediaButton = By.xpath("//div[@class='header-text-container']//following::button[1]");
	public By MediaName = By.xpath("//input[@name='mediaName']");
	public By AddMediaButton = By.xpath("//button[@type='submit']");
	public By DeleteMedia = By.xpath("//span[text()='Delete Media']");
	public By DeleteMediaMessage = By.xpath("//button[@type='button'][text()='Delete']");
	public By FileName = By.xpath("//input[@name='file']");

}
