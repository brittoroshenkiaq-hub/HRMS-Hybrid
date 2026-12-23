
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilities.Elementutils;

public class UserDirectoryPage {

	private WebDriver driver;
	private Elementutils utils;

	private By hrmsLogo = By.xpath("//span[text()='HRMS']");

	private By usersRoles = By.xpath("//span[text()='Users & Roles']");

	private By userDirectory = By.xpath("//a[contains(normalize-space(.),'User Directory')]");

	private By userDirectoryHeading = By.xpath("//div[@id='root']//h1");

	private By searchField = By.xpath("//input[@placeholder='Search email or phone...']");

	private By statusFilter = By.xpath("//div[./select]/select");

	private By addPlatformUserButton = By
			.xpath("//h3[normalize-space()='No Platform Users Found']/following-sibling::button[1]");

	private By addPlatformUserPopup = By.xpath("//h3[normalize-space()='Add Platform User']");

	private By emailAddress = By.xpath("//input[@type='email']");

	private By initialPassword = By.xpath("//input[@type='password']");

	private By phoneNumber = By.xpath("(//input[@type='text'])[4]");

	private By assignedRoleDropdown = By
			.xpath("//label[normalize-space()='Assigned Role']/following-sibling::select[1]");

	private By createUserButton = By.xpath("//button[@type='submit']");

	private By successNotification = By.xpath("//section[@aria-label='Notifications Alt+T']");

	private By errorNotification = By.xpath("//section[@aria-label='Notifications Alt+T']//div[@role='alert']");

	private By roleManagement = By.xpath("//a[contains(@href,'/users/role')]");

	private By createPlatformRoleButton = By.xpath("//button[normalize-space()='Create Platform Role']");

	private By createPlatformRolePopup = By.xpath("//h3[normalize-space()='Create Platform Role']");

	private By roleName = By.xpath("//input[@value='billing_admin']");

	private By description = By.xpath("//input[@placeholder='Describe scope of authority']");

	private By auditPermission = By.xpath("(//input[@type='checkbox'])[2]");

	private By saveRoleButton = By.xpath("//button[@type='submit']");

	public UserDirectoryPage(WebDriver driver) {
		this.driver = driver;
		this.utils = new Elementutils(driver);
	}

	public boolean isHrmsLogoDisplayed() {
		return utils.isDisplayed(hrmsLogo);
	}

	public boolean isUsersRolesDisplayed() {
		return utils.isDisplayed(usersRoles);
	}

	public void clickUserDirectory() {
		utils.click(userDirectory);
	}

	public boolean isUserDirectoryHeadingDisplayed() {
		return utils.isDisplayed(userDirectoryHeading);
	}

	public boolean isSearchFieldDisplayed() {
		return utils.isDisplayed(searchField);
	}

	public boolean isStatusFilterDisplayed() {
		return utils.isDisplayed(statusFilter);
	}

	public String getDefaultStatus() {
		return utils.getSelectedOptionText(statusFilter);
	}

	public void clickAddPlatformUser() {
		utils.click(addPlatformUserButton);
	}

	public boolean isAddPlatformUserPopupDisplayed() {
		return utils.isDisplayed(addPlatformUserPopup);
	}

	public void enterEmailAddress(String email) {
		utils.sendKeys(emailAddress, email);
	}

	public String getEmailValidationMessage() {
		return driver.findElement(emailAddress).getDomProperty("validationMessage");
	}

	public void enterInitialPassword(String password) {
		utils.sendKeys(initialPassword, password);
	}

	public void enterPhoneNumber(String phone) {
		utils.sendKeys(phoneNumber, phone);
	}

	public void selectAssignedRole(String role) {
		utils.selectDropdownByVisibleText(assignedRoleDropdown, role);
	}

	public String getSelectedAssignedRole() {
		return utils.getSelectedOptionText(assignedRoleDropdown);
	}

	public void clickCreateUser() {
		utils.click(createUserButton);
	}

	public String getSuccessNotificationText() {
		return utils.getText(successNotification);
	}

	public boolean isErrorNotificationDisplayed() {
		return utils.isDisplayed(errorNotification);
	}

	public String getErrorNotificationText() {
		return utils.getText(errorNotification);
	}

	public void clickRoleManagement() {
		utils.click(roleManagement);
	}

	public void clickCreatePlatformRole() {
		utils.click(createPlatformRoleButton);
	}

	public boolean isCreatePlatformRolePopupDisplayed() {
		return utils.isDisplayed(createPlatformRolePopup);
	}

	public void enterRoleName(String name) {
		WebElement element = driver.findElement(roleName);
		element.clear();
		element.sendKeys(name);
	}

	public void enterDescription(String desc) {
		utils.sendKeys(description, desc);
	}

	public void selectPermission(String permission) {

		if (!permission.equals("platform_audit.read")) {
			throw new IllegalArgumentException("Unsupported Permission: " + permission);
		}

		WebElement checkbox = driver.findElement(auditPermission);

		if (!checkbox.isSelected()) {
			checkbox.click();
		}
	}

	public void clickSaveRole() {
		utils.click(saveRoleButton);
	}

}
