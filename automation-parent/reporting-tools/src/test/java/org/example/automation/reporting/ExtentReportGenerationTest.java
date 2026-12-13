package org.example.automation.reporting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

/**
 * Runs only in the report-aggregation job. Ordinary validation must not attempt
 * report generation before the independent jobs' Allure evidence is combined.
 */
@EnabledIfSystemProperty(named = "reporting.generate", matches = "true")
class ExtentReportGenerationTest {
    @Test
    void generateExtentReportFromCombinedAllureResults() throws Exception {
        String reactor = System.getProperty("reporting.reactor", "..");
        String output = System.getProperty(
                "reporting.extent.output",
                "reports/latest/extent/index.html"
        );
        ExtentReportGenerator.main(new String[]{reactor, output});
    }
}
