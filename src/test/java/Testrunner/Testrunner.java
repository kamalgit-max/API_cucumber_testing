package Testrunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(features = "src/test/java/Feature/Cucumber.feature",
        glue = {"stepdefinitions"},
        plugin = {"html:target/cucmber-reports/cucumber.html"},
        tags = "@samplerun",
        monochrome = true
)
public class Testrunner extends AbstractTestNGCucumberTests {
    @DataProvider(parallel = false)
    @Override
    public Object[][] scenarios()
    {
        return super.scenarios();
    }
}
