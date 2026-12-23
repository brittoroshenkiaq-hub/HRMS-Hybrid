
package StepDefinition;

import org.testng.Assert;

import DriverFactory.DriverFactoryClass;
import Pages.TenantManagementPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TenantManagementSteps {

	TenantManagementPage page;

	@Given("Admin is on the Tenant Management page")
	public void admin_is_on_the_tenant_management_page() {

		page = new TenantManagementPage(DriverFactoryClass.getDriver());

		page.clickTenantManagement();
	}

	@Then("Tenant Management page heading should be displayed")
	public void tenant_management_page_heading_should_be_displayed() {

		Assert.assertTrue(page.isTenantManagementHeadingDisplayed(), "Tenant Management page heading is not displayed");
	}

	@When("Admin clicks Add New Tenant button")
	public void admin_clicks_add_new_tenant_button() {

		page.clickAddNewTenant();
	}

	@Then("Add New Tenant popup should be displayed")
	public void add_new_tenant_popup_should_be_displayed() {

		Assert.assertTrue(page.isAddNewTenantPopupDisplayed(), "Add New Tenant popup is not displayed");
	}

	@And("Add New Tenant popup title should be {string}")
	public void add_new_tenant_popup_title_should_be(String expectedTitle) {

		String actualTitle = page.getAddNewTenantPopupTitle();

		Assert.assertEquals(actualTitle, expectedTitle, "Add New Tenant popup title is not matching");
	}

	@And("Company Information heading should be {string}")
	public void company_information_heading_should_be(String expectedHeading) {

		String actualHeading = page.getCompanyInformationHeading();

		Assert.assertEquals(actualHeading, expectedHeading, "Company Information heading is not matching");
	}

	@Then("Company Legal Name field should be displayed")
	public void company_legal_name_field_should_be_displayed() {

		Assert.assertTrue(page.isCompanyLegalNameDisplayed(), "Company Legal Name field is not displayed");
	}

	@And("Company Legal Name field should be enabled")
	public void company_legal_name_field_should_be_enabled() {

		Assert.assertTrue(page.isCompanyLegalNameEnabled(), "Company Legal Name field is not enabled");
	}

	@When("Admin enters Company Legal Name as {string}")
	public void admin_enters_company_legal_name_as(String companyName) {

		page.enterCompanyLegalName(companyName);
	}

	@Then("Company Legal Name should be equal to {string}")
	public void company_legal_name_should_be_equal_to(String expectedName) {

		String actualName = page.getCompanyLegalName();

		Assert.assertEquals(actualName, expectedName, "Company Legal Name value is not matching");
	}

	@Then("Domain Subdomain field should be displayed")
	public void domain_subdomain_field_should_be_displayed() {

		Assert.assertTrue(page.isDomainSubdomainDisplayed(), "Domain Subdomain field is not displayed");
	}

	@And("Domain Subdomain field should be enabled")
	public void domain_subdomain_field_should_be_enabled() {

		Assert.assertTrue(page.isDomainSubdomainEnabled(), "Domain Subdomain field is not enabled");
	}

	@When("Admin enters Domain Subdomain as {string}")
	public void admin_enters_domain_subdomain_as(String domain) {

		page.enterDomainSubdomain(domain);
	}

	@Then("Domain Subdomain should be equal to {string}")
	public void domain_subdomain_should_be_equal_to(String expectedDomain) {

		String actualDomain = page.getDomainSubdomain();

		Assert.assertEquals(actualDomain, expectedDomain, "Domain Subdomain value is not matching");
	}

	@Then("Country dropdown should be displayed")
	public void country_dropdown_should_be_displayed() {

		Assert.assertTrue(page.isCountryDropdownDisplayed(), "Country dropdown is not displayed");
	}

	@And("Country dropdown should be enabled")
	public void country_dropdown_should_be_enabled() {

		Assert.assertTrue(page.isCountryDropdownEnabled(), "Country dropdown is not enabled");
	}

	@When("Admin selects Country as {string}")
	public void admin_selects_country_as(String country) {

		page.selectCountry(country);
	}

	@Then("Selected Country should be equal to {string}")
	public void selected_country_should_be_equal_to(String expectedCountry) {

		String actualCountry = page.getSelectedCountry();

		Assert.assertEquals(actualCountry, expectedCountry, "Selected Country is not matching");
	}

	@Then("Tenant Code field should be displayed")
	public void tenant_code_field_should_be_displayed() {

		Assert.assertTrue(page.isTenantCodeDisplayed(), "Tenant Code field is not displayed");
	}

	@And("Tenant Code field should be enabled")
	public void tenant_code_field_should_be_enabled() {

		Assert.assertTrue(page.isTenantCodeEnabled(), "Tenant Code field is not enabled");
	}

	@When("Admin enters Tenant Code as {string}")
	public void admin_enters_tenant_code_as(String code) {

		page.enterTenantCode(code);
	}

	@Then("Tenant Code should be equal to {string}")
	public void tenant_code_should_be_equal_to(String expectedCode) {

		String actualCode = page.getTenantCode();

		Assert.assertEquals(actualCode, expectedCode, "Tenant Code value is not matching");
	}

	@Then("Industry dropdown should be displayed")
	public void industry_dropdown_should_be_displayed() {

		Assert.assertTrue(page.isIndustryDropdownDisplayed(), "Industry dropdown is not displayed");
	}

	@And("Industry dropdown should be enabled")
	public void industry_dropdown_should_be_enabled() {

		Assert.assertTrue(page.isIndustryDropdownEnabled(), "Industry dropdown is not enabled");
	}

	@When("Admin selects Industry as {string}")
	public void admin_selects_industry_as(String industry) {

		page.selectIndustry(industry);
	}

	@Then("Selected Industry should be equal to {string}")
	public void selected_industry_should_be_equal_to(String expectedIndustry) {

		String actualIndustry = page.getSelectedIndustry();

		Assert.assertEquals(actualIndustry, expectedIndustry, "Selected Industry is not matching");
	}

	@Then("Next Step button should be displayed")
	public void next_step_button_should_be_displayed() {

		Assert.assertTrue(page.isNextStepButtonDisplayed(), "Next Step button is not displayed");
	}

	@And("Next Step button should be enabled")
	public void next_step_button_should_be_enabled() {

		Assert.assertTrue(page.isNextStepButtonEnabled(), "Next Step button is not enabled");
	}

	@When("Admin clicks Next Step button")
	public void admin_clicks_next_step_button() {

		page.clickNextStep();
	}

	@Then("Contact step should be displayed")
	public void contact_step_should_be_displayed() {

		Assert.assertTrue(page.isContactStepDisplayed(), "Contact step is not displayed");
	}
}
