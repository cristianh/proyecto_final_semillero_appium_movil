package runners;


import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepDefinitions",
        snippets = SnippetType.CAMELCASE,
        plugin = {"pretty",
                "html:target/cucumber-reports/html-report.html"}
        //tags = "@CheckOutProducts"
)
public class Runner {
    //@LoginSuccess or @AddProducts or @DeleteProducts or @CheckOutProducts
}
