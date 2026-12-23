package Hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import DriverFactory.DriverFactoryClass;
import Utilities.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class HooksClass {
	@Before
	public void setUp() {
		String browser = ConfigReader.getValue("browser");
		String url = ConfigReader.getValue("url");
		DriverFactoryClass.initializeBrowser(browser);
		DriverFactoryClass.getDriver().get(url);
	}
	@After
	public void tearDown(Scenario scenario) {
		WebDriver driver = DriverFactoryClass.getDriver();

		try {
			if (scenario.isFailed() && driver != null) {
				byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
				scenario.attach(screenshot, "image/png", "Failure Screenshot");
			}

		}
		catch (Exception e) {
			System.err.println("Failed to capture or attach screenshot: " + e.getMessage());
		}
		finally {
			DriverFactoryClass.quitDriver();
		}
	}
}