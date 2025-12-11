package com.runner;
import com.reporting.Reporting;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src/test/resources"},glue = {"com/stepdefintion"},tags = "@Sample", plugin = {"json:target/api.json"})
public class TestRunner
{
    @AfterClass
    public static void afterClass()
    {
        Reporting.generateReport("D:\\Rest Assured\\API_Cucumber\\target\\api.json");
    }
}
