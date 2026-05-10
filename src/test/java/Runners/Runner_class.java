package Runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
 
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "D:/Selenium programs/Ecrayon/src/test/resources/Features",
    glue = "Login_steps",
    monochrome = true,
    plugin = {"pretty", "html:target/cucumber-reports"}//report
)
public class Runner_class {
//	api /JDBC/mobile / git SDET
}




