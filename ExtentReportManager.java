
package com.shopping.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                new ExtentSparkReporter("test-output/ExtentReport.html");

            extent = new ExtentReports();

            extent.attachReporter(reporter);

            extent.setSystemInfo("Project", "Online Shopping Automation");
            extent.setSystemInfo("Tester", "Sarthak");
            extent.setSystemInfo("Technology", "Selenium + TestNG");

        }

        return extent;
    }
}
