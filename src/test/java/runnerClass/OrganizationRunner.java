package runnerClass;


	import org.testng.annotations.DataProvider;
	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;

	@CucumberOptions(
	        features = "src/test/resources/feature/organization.feature",
	        glue = {"stepdefinitions"},
	        plugin = {
	                "pretty",
	                "html:target/cucumber-reports/cucumber.html",
	                "json:target/cucumber-reports/cucumber.json"
	        },
	        monochrome = true,
	        dryRun = false
	)
	public class OrganizationRunner extends AbstractTestNGCucumberTests {

	    @Override
	    @DataProvider(parallel = false)
	    public Object[][] scenarios() {
	        return super.scenarios();
	    }
	}



	
