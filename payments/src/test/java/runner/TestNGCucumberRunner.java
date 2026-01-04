package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features", // path to your feature files
        glue = {"com.framework.hooks","taf.payments.api.steps"},          // package with step definitions
        plugin = {"pretty", "html:target/cucumber-html-report.html"},
        tags = "",
        monochrome = true
)
public class TestNGCucumberRunner extends AbstractTestNGCucumberTests {

    /**
     * Enables parallel execution at scenario level
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

