package org.example.automation.reporting;

import org.junit.jupiter.api.Test;

/**
 * Runs the report generator through Maven Surefire so runtime dependencies are
 * resolved by the normal Maven test classpath, without a separate classpath plugin.
 */
class ExtentReportGenerationTest {
    @Test
    void generateExtentReportFromCombinedAllureResults() throws Exception {
        String reactor = System.getProperty("reporting.reactor", ".");
        String output = System.getProperty(
                "reporting.extent.output",
                "reports/latest/extent/index.html"
        );
        ExtentReportGenerator.main(new String[]{reactor, output});
    }
}
