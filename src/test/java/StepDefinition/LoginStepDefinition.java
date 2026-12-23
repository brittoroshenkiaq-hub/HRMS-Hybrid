package StepDefinition;

import org.testng.Assert;
import DriverFactory.DriverFactoryClass;
import Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class LoginStepDefinition {
	LoginPage page;
	
	@Given("Admin is on the login page")
	public void admin_is_on_the_login_page() {
		page = new LoginPage(DriverFactoryClass.getDriver());
		String actual = page.getCurrentUrl();
		Assert.assertTrue(actual.contains("adminlogin"));
	}
	@Then("Admin should be able to view appropriate login page heading")
	public void admin_should_be_able_to_view_appropriate_login_page_heading() {
	    Assert.assertTrue(page.isHeadingDisplayed());
	}
	@When("Admin enters the {string} and {string}")
	public void admin_enters_the_and(String string, String string2){
	    page.sendKeysEmail(string);
	    page.sendKeysPassword(string2);
	}
	@And("Admin click Sign in to platform console button")
	public void admin_click_sign_in_to_platform_console_button(){
	    page.clickSignInToPlatformButton();
	}
	@Then("Admin should be navigated to dashboard page {string}")
	public void admin_should_be_navigated_to_dashboard_page(String string) {
	    if(string.contains("Success")){
	    	Assert.assertTrue(page.WelcomeMessageValidation());
	    	Assert.assertTrue(page.ProfileValidation());
		    String dashboardUrl = page.getCurrentUrl();
		    Assert.assertTrue(dashboardUrl.contains("dashboard"));
	    }
	    else if(string.contains("EmailToastMessage")){
	    	String emailToastMessage = page.getValidationMessageEmail();
	    	Assert.assertTrue(emailToastMessage.contains("Please"));
	    	String loginUrl = page.getCurrentUrl();
	    	Assert.assertTrue(loginUrl.contains("login"));
	    }
	    else if(string.contains("InvalidMessage")){
	    	Assert.assertTrue(page.invalidMessageValidation());
	    	String loginUrl = page.getCurrentUrl();
	    	Assert.assertTrue(loginUrl.contains("login"));
	    }
	    else {
	    	String passwordToastMessage = page.getValidationMessagePassword();
	    	Assert.assertTrue(passwordToastMessage.contains("Please fill"));
	    	String loginUrl = page.getCurrentUrl();
	    	Assert.assertTrue(loginUrl.contains("login"));
	    }
	}
	@Then("The system should hide the password on password field")
	public void the_system_should_hide_the_password_on_password_field() {
		page.sendKeysPassword("Admin");
	    String password = page.passwordHideCheck();
	    Assert.assertTrue(password.contains("password"));
	}
	@When("Admin clicks the password masked icon on password field")
	public void admin_clicks_the_password_masked_icon_on_password_field() {
	    page.passwordMaskedButtonClick();
	}
	@Then("The system should unhide the password")
	public void the_system_should_unhide_the_password() {
		String password = page.passwordUnHideCheck();
	    Assert.assertTrue(password.contains("text"));
	}
}