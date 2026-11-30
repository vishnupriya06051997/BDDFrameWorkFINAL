package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



    @CucumberOptions(features = "src/test/resources/Features/cart.feature",
            glue = {"stepDefenitions","hooks"},
//            tags="@homepage or @sanity",
            plugin = {"pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
            monochrome = true
    )
    

    public class runnerclass extends AbstractTestNGCucumberTests{

    }

