package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/userRegistration.feature", 
    glue = {"scripts"},                       
    plugin = {"pretty", "html:target/cucumber-report.html", "json:target/cucumber-report.json"},
    monochrome = true
)
public class UserRegistrationrunner extends AbstractTestNGCucumberTests {
}
