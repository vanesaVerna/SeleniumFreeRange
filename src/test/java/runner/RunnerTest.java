package runner;

import org.junit.runner.RunWith;
import org.junit.AfterClass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import pages.BasePage;


@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources",
    glue = "steps",
    //plugin = {    "pretty", "html:target/cucumber-report.html"},
    plugin = {"pretty", "html:build/reports/cucumber-report.html", "json:build/reports/cucumber-report.json"},
    tags = "@Navigation",
    monochrome = true
)

public class RunnerTest {
    @AfterClass
    public static void cleanDriver() {
        BasePage.closeBrowser();
    }
    
}
