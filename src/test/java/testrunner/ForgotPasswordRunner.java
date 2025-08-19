package testrunner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
    features = "src/test/resources/forgotpassword.feature",
    glue = "scripts",
    plugin = {"pretty", "html:target/ForgotPasswordReport.html", "json:target/ForgotPasswordReport.json"},
    monochrome = true
)
public class ForgotPasswordRunner extends AbstractTestNGCucumberTests {
}
