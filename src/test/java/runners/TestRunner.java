package runners;
import io.cucumber.testng.*;
@CucumberOptions(features="src/test/resources/features",glue="stepdefinitions",plugin={"pretty"})
public class TestRunner extends AbstractTestNGCucumberTests{}