
package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            extent = new ExtentReports();
            System.out.println("Initializing ExtentReports..." + extent);

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html").viewConfigurer()
                    .viewOrder()
                    .as(new com.aventstack.extentreports.reporter.configuration.ViewName[]{
                            com.aventstack.extentreports.reporter.configuration.ViewName.DASHBOARD,
                            com.aventstack.extentreports.reporter.configuration.ViewName.CATEGORY,
                            com.aventstack.extentreports.reporter.configuration.ViewName.TEST,
                            com.aventstack.extentreports.reporter.configuration.ViewName.LOG
                    })
                    .apply();
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("Veeva Test Report");
            sparkReporter.config().setReportName("Veeva framework Test Report");

            extent.setSystemInfo("Author", "Nisha Bunage");
            extent.attachReporter(sparkReporter);
        }
        return extent;
    }

}
