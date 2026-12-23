package DriverFactory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import Utilities.Constants;

public class DriverFactoryClass {
	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public static WebDriver initializeBrowser(String browserName) {
		WebDriver webDriver;
		switch(browserName.toLowerCase()) {
		
		case "chrome":
			webDriver = new ChromeDriver();
			break;
		case "firefox":
			webDriver = new FirefoxDriver();
			break;
		case "edge":
			webDriver = new EdgeDriver();
			break;
		default:
			throw new IllegalArgumentException("Unsupported browser: " + browserName);
	    }
		
		driver.set(webDriver);
		webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Constants.PAGE_LOAD_TIMEOUT));
		webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds( Constants.SCRIPT_TIMEOUT));
	    webDriver.manage().window().maximize();
	    return webDriver;
	}
	public static WebDriver getDriver() {
		WebDriver webDriver = driver.get();
		if(webDriver==null) {
			throw new IllegalStateException("WebDriver is not initialized for this thread");
		}
		return webDriver;
	}
	public static void quitDriver() {

		WebDriver webDriver = driver.get();

		try {
			if (webDriver != null) {
				webDriver.quit();
			}
		}
		finally {
			driver.remove();
		}
	}
}