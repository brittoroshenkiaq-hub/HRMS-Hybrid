
package StepDefinition;

import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.UserDirectoryPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import utilities.ConfigReader;

public class UserDirectorySteps {

	private UserDirectoryPage page;
	private String expectedRole;

	@Given("the Super Admin is logged in to the HRMS Platform")
	public void the_super_admin_is_logged_in_to_the_hrms_platform() {

		page = new UserDirectoryPage(driverFactory.getDriver());

		Assert.assertTrue(page.isHrmsLogoDisplayed(), "HRMS logo is not displayed");
	}

	@When("the Users & Roles section is accessible")
	public void the_users_roles_section_is_accessible() {

		Assert.assertTrue(page.isUsersRolesDisplayed(), "Users & Roles section is not displayed");
	}

	@When("the Super Admin opens User Directory")
	public void the_super_admin_opens_user_directory() {

		page.clickUserDirectory();
	}

	@Then("the User Directory page heading should be displayed")
	public void the_user_directory_page_heading_should_be_displayed() {

		Assert.assertTrue(page.isUserDirectoryHeadingDisplayed(), "User Directory page heading is not displayed");
	}

	@Then("the search field should be displayed")
	public void the_search_field_should_be_displayed() {

		Assert.assertTrue(page.isSearchFieldDisplayed(), "Search field is not displayed");
	}

	@Then("the All status filter should display the default status")
	public void the_all_status_filter_should_display_the_default_status() {

		Assert.assertTrue(page.isStatusFilterDisplayed(), "Status filter is not displayed");

		String actualStatus = page.getDefaultStatus();

		String expectedStatus = ConfigReader.getValue("user.directory.default.status");

		Assert.assertEquals(actualStatus, expectedStatus, "Default status is not matching");
	}

	@Given("the Super Admin is on User Directory")
	public void the_super_admin_is_on_user_directory() {

		Assert.assertTrue(page.isUserDirectoryHeadingDisplayed(), "User Directory page is not displayed");
	}

	@When("the Super Admin clicks Add Platform User")
	public void the_super_admin_clicks_add_platform_user() {

		page.clickAddPlatformUser();
	}

	@Then("the Add Platform User popup should open")
	public void the_add_platform_user_popup_should_open() {

		Assert.assertTrue(page.isAddPlatformUserPopupDisplayed(), "Add Platform User popup is not displayed");
	}

	@When("the Super Admin enters the Email Address {string}")
	public void the_super_admin_enters_the_email_address(String email) {

		page.enterEmailAddress(email);
	}

	@When("the Super Admin enters the Initial Password {string}")
	public void the_super_admin_enters_the_initial_password(String password) {

		page.enterInitialPassword(password);
	}

	@When("the Super Admin enters the Phone Number {string}")
	public void the_super_admin_enters_the_phone_number(String phone) {

		page.enterPhoneNumber(phone);
	}

	@When("the Super Admin selects the Assigned Role {string}")
	public void the_super_admin_selects_the_assigned_role(String role) {

		expectedRole = role;

		page.selectAssignedRole(role);
	}

	@Then("the Assigned Role should be selected")
	public void the_assigned_role_should_be_selected() {

		String actualRole = page.getSelectedAssignedRole();

		Assert.assertEquals(actualRole, expectedRole, "Assigned Role selection is not matching");
	}

	@When("clicks Create User")
	public void clicks_create_user() {

		page.clickCreateUser();
	}

	@Then("the user creation result should be {string}")
	public void the_user_creation_result_should_be(String expected) {

		switch (expected) {

		case "InvalidEmail":

			String emailMessage = page.getEmailValidationMessage();

			Assert.assertTrue(emailMessage != null && emailMessage.contains("@"),
					"Invalid Email validation failed. Actual message: " + emailMessage);

			break;

		case "InvalidPassword":

			break;

		case "EmptyPassword":

			break;

		case "Valid":

			break;

		default:

			throw new IllegalArgumentException("Invalid Expected Result: " + expected);
		}
	}

	@Given("the Super Admin is on Role Management")
	public void the_super_admin_is_on_role_management() {

		page.clickRoleManagement();
	}

	@When("the Super Admin clicks Create Platform Role")
	public void the_super_admin_clicks_create_platform_role() {

		page.clickCreatePlatformRole();
	}

	@Then("the Create Platform Role popup should be displayed")
	public void the_create_platform_role_popup_should_be_displayed() {

		Assert.assertTrue(page.isCreatePlatformRolePopupDisplayed(), "Create Platform Role popup is not displayed");
	}

	@When("the Super Admin enters the Role Name {string}")
	public void the_super_admin_enters_the_role_name(String name) {

		page.enterRoleName(name);
	}

	@When("the Super Admin enters the Description {string}")
	public void the_super_admin_enters_the_description(String description) {

		page.enterDescription(description);
	}

	@When("the Super Admin selects the Permission {string}")
	public void the_super_admin_selects_the_permission(String permission) {

		page.selectPermission(permission);
	}

	@When("the Super Admin clicks Save Role")
	public void the_super_admin_clicks_save_role() {

		page.clickSaveRole();
	}

	@Then("the error notification should display {string}")
	public void the_error_notification_should_display(String expectedMessage) {

		Assert.assertTrue(page.isErrorNotificationDisplayed(), "Error notification is not displayed");

		String actualMessage = page.getErrorNotificationText();

		Assert.assertEquals(actualMessage, expectedMessage, "Error notification message is not matching");
	}

}
