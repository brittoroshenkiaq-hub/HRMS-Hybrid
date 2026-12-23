package StepDefinition;

import Pages.DashboardPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class DashboardStepDefinition {
	DashboardPage page;
	@When("Admin enters {string} on search field")
	public void user_enters_on_search_field(String string) {
	   page.searchEnter(string); 
	}
	@Then("Search field should be enabled")
	public void search_field_should_be_enabled() {
	    Assert.assertTrue(page.isEnabledSearchField());
	}
	@And("Matching result should be {string}")
	public void matching_result_should_be(String string) {
	    Assert.assertTrue(page.productDetailPageValidation());
	}
}
