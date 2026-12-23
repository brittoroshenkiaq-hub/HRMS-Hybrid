package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.ElementUtils;

public class DashboardPage {
	private ElementUtils utils;
	
	private By search = By.xpath("//input[contains(@placeholder,'Search tenants')]");
	private By productDetailPageValidation = By.xpath("//section[@id='buy']/form/h1");
	
	public DashboardPage(WebDriver driver) {
		this.utils = new ElementUtils(driver);
	}
	public void searchEnter(String name) {
		utils.sendKeys(search,name);
	}
	public String getCurrentUrl() {
		return utils.getCurrentUrl();
	}
	public boolean isEnabledSearchField() {
		return utils.isEnabled(search);
	}
	public boolean productDetailPageValidation() {
		return utils.isDisplayed(productDetailPageValidation);
	}
}