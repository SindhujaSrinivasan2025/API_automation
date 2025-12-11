package com.reporting;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Reporting {

    public static void generateReport(String json)
    {
        File file = new File("D:\\Rest Assured\\API_Cucumber\\target");
        Configuration configuration = new Configuration(file, "Flight module");
        configuration.addClassifications("Test Lead","Sindhuja");
        configuration.addClassifications("Flex","API Automation");
        configuration.addClassifications("Sprint 1","RCBC");
        List<String> jsonFiles = new ArrayList<String>();
        jsonFiles.add(json);
        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
        reportBuilder.generateReports();
    }
}
