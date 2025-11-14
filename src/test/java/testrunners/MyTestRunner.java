package testrunners;

import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/com.features/landingpage.feature",
        glue = {"stepdefinitions","hooks"},
        plugin = {"pretty"}
)

public class MyTestRunner {
}
