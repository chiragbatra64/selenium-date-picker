package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import Utils.WebDriverUtil;

public class BaseDriver {
	protected WebDriver driver;
	protected WebDriverWait wait;
    protected Actions action;
	
	@BeforeClass(alwaysRun = true)
	public void initDriver() {
		WebDriverUtil.initDriver();
		driver = WebDriverUtil.getDriver();
		action = new Actions(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}
	
//	@AfterClass(alwaysRun = true)
//	public void tearDown() {
//		if(driver != null) {
//			driver.quit();
//		}
//	}
}
