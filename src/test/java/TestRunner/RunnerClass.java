package TestRunner;

import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources",
		glue = {"StepDefinition","Hooks"},
        plugin = {"pretty",
        		"html:target/cucumber-report.html",
        		"json:target/cucumber.json",
        		"rerun:target/failed_scenarios.txt",
        		"io.qameta.allure.cucumber8jvm.AllureCucumber8Jvm"},
        dryRun = false)

public class RunnerClass extends AbstractTestNGCucumberTests {
	@Override
    @DataProvider(parallel = false)
    public Object[][] scenarios(ITestContext context) {
        return super.scenarios(context);
    }
}

	
