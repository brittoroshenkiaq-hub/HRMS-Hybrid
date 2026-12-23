package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Utilities.ElementUtils;

public class LoginPage {
	
	private ElementUtils utils;

	private By LoginHeading = By.xpath("//h1[text()='Platform Super Admin']");
	private By AdminEmail = By.xpath("//input[@type='email']");
	private By AdminPassword = By.xpath("//input[@type='password']");
	private By AdminPasswordUnhide = By.xpath("//input[@type='text']");
	private By submitButton = By.xpath("//button[@type='submit']");
	private By RememberSessionBox = By.xpath("//input[@type='checkbox']");
	private By WelcomeBackMessage = By.xpath("//div[contains(text(),'Welcome back')]");
	private By Profile = By.xpath("//button[@title='Notifications']/following-sibling::button");
	private By InvalidMessage = By.xpath("//div[contains(text(),'Invalid')]");
	private By PasswordMaskedIcon = By.xpath("//input[@placeholder='••••••••']/following-sibling::button");
	private By signOut = By.xpath("//*[text()=' Sign Out of Platform']");
	private By LoggedOutMessage = By.xpath("//div[contains(text(),'Logged out')]");

	public LoginPage(WebDriver driver) {
		this.utils = new ElementUtils(driver);
	}
	public boolean isHeadingDisplayed() {
		return utils.isDisplayed(LoginHeading);
	}
	public String getCurrentUrl() {
		return utils.getCurrentUrl();
	}
	public void sendKeysEmail(String email) {
		utils.sendKeys(AdminEmail,email);
	}
	public void sendKeysPassword(String password) {
		utils.sendKeys(AdminPassword, password);
	}
	public String passwordHideCheck() {
		return utils.getAttribute(AdminPassword,"type");
	}
	public String passwordUnHideCheck() {
		return utils.getAttribute(AdminPasswordUnhide,"type");
	}
	public void SubmitClick() {
		utils.click(submitButton);
	}
	public boolean WelcomeMessageValidation() {
		return utils.isDisplayed(WelcomeBackMessage);
	}
	public boolean ProfileValidation() {
		utils.waitForInvisibility(WelcomeBackMessage);
		return utils.isDisplayed(Profile);
	}
	public void clickSignInToPlatformButton() {
		utils.click(submitButton);
	}
	public String getValidationMessageEmail(){
		return utils.getDomProperty(AdminEmail,"validationMessage");
	}
	public String getValidationMessagePassword(){
		return utils.getDomProperty(AdminPassword,"validationMessage");
	}
	public boolean invalidMessageValidation() {
		return utils.isDisplayed(InvalidMessage);
	}
	public void passwordMaskedButtonClick() {
		utils.click(PasswordMaskedIcon);
	}
	public boolean rememberCheckBoxIsDisplayed(){
		return utils.isDisplayed(RememberSessionBox);
	}
	public void rememberCheckboxClick() {
		utils.click(RememberSessionBox);
	}
	public boolean rememberCheckBoxIsSelected() {
		return utils.isSelected(RememberSessionBox);
	}
	public void profileClick() {
		utils.waitForInvisibility(WelcomeBackMessage);
		utils.click(Profile);
	}
	public void signOutClick() {
		utils.click(signOut);
	}
	public boolean loggedOutMessageValidation() {
		return utils.isDisplayed(LoggedOutMessage);
	}
}



