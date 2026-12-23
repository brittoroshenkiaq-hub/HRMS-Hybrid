
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.ElementUtils;

public class TenantManagementPage {

	private ElementUtils utils;

	private By tenantManagement = By.xpath("//a[@title='Tenant Management']");

	private By tenantManagementHeading = By.xpath("//h1[normalize-space()='Tenant & Organization Management']");

	private By addNewTenantButton = By
			.xpath("(//div[.//h1[normalize-space()='Tenant & Organization Management']]//button)[5]");

	private By addNewTenantPopup = By.xpath("//*[normalize-space()='Add New Tenant']");

	private By companyInformationHeading = By.xpath("//*[normalize-space()='1. Company Information']");

	private By companyLegalName = By.xpath("//input[@placeholder='e.g. Acme Global Inc.']");

	private By domainSubdomain = By.xpath("//input[@placeholder='acme']");

	private By countryDropdown = By.xpath("//select[@name='country']");

	private By tenantCode = By.xpath("//input[@placeholder='e.g. ACME']");

	private By industryDropdown = By.xpath("//select[@name='industry']");

	private By nextStepButton = By.xpath("(//button[@type='button'])[11]");

	private By contactStep = By.xpath("//*[normalize-space()='Contact']");

	public TenantManagementPage(WebDriver driver) {
		this.utils = new ElementUtils(driver);
	}

	public void clickTenantManagement() {
		utils.click(tenantManagement);
	}

	public boolean isTenantManagementHeadingDisplayed() {
		return utils.isDisplayed(tenantManagementHeading);
	}

	public void clickAddNewTenant() {
		utils.click(addNewTenantButton);
	}

	public boolean isAddNewTenantPopupDisplayed() {
		return utils.isDisplayed(addNewTenantPopup);
	}

	public String getAddNewTenantPopupTitle() {
		return utils.getText(addNewTenantPopup);
	}

	public String getCompanyInformationHeading() {
		return utils.getText(companyInformationHeading);
	}

	public boolean isCompanyLegalNameDisplayed() {
		return utils.isDisplayed(companyLegalName);
	}

	public boolean isCompanyLegalNameEnabled() {
		return utils.isEnabled(companyLegalName);
	}

	public void enterCompanyLegalName(String name) {
		utils.sendKeys(companyLegalName, name);
	}

	public String getCompanyLegalName() {
		return utils.getAttribute(companyLegalName, "value");
	}

	public boolean isDomainSubdomainDisplayed() {
		return utils.isDisplayed(domainSubdomain);
	}

	public boolean isDomainSubdomainEnabled() {
		return utils.isEnabled(domainSubdomain);
	}

	public void enterDomainSubdomain(String domain) {
		utils.sendKeys(domainSubdomain, domain);
	}

	public String getDomainSubdomain() {
		return utils.getAttribute(domainSubdomain, "value");
	}

	public boolean isCountryDropdownDisplayed() {
		return utils.isDisplayed(countryDropdown);
	}

	public boolean isCountryDropdownEnabled() {
		return utils.isEnabled(countryDropdown);
	}

	public void selectCountry(String country) {
		utils.selectByVisibleText(countryDropdown, country);
	}

	public String getSelectedCountry() {
		return utils.getSelectedOptionText(countryDropdown);
	}

	public boolean isTenantCodeDisplayed() {
		return utils.isDisplayed(tenantCode);
	}

	public boolean isTenantCodeEnabled() {
		return utils.isEnabled(tenantCode);
	}

	public void enterTenantCode(String code) {
		utils.sendKeys(tenantCode, code);
	}

	public String getTenantCode() {
		return utils.getAttribute(tenantCode, "value");
	}

	public boolean isIndustryDropdownDisplayed() {
		return utils.isDisplayed(industryDropdown);
	}

	public boolean isIndustryDropdownEnabled() {
		return utils.isEnabled(industryDropdown);
	}

	public void selectIndustry(String industry) {
		utils.selectByVisibleText(industryDropdown, industry);
	}

	public String getSelectedIndustry() {
		return utils.getSelectedOptionText(industryDropdown);
	}

	public boolean isNextStepButtonDisplayed() {
		return utils.isDisplayed(nextStepButton);
	}

	public boolean isNextStepButtonEnabled() {
		return utils.isEnabled(nextStepButton);
	}

	public void clickNextStep() {
		utils.click(nextStepButton);
	}

	public boolean isContactStepDisplayed() {
		return utils.isDisplayed(contactStep);
	}
}
