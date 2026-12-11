package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

// Builds reports/ExtentReport.html for the whole suite (registered in testng.xml)
public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        if (extent == null) {
            extent = new ExtentReports();
            extent.attachReporter(new ExtentSparkReporter("reports/ExtentReport.html"));
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getTestClass().getRealClass().getSimpleName()
                + " - " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (test == null) {
            onTestStart(result);
        }
        test.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (test == null || !test.getModel().getName().endsWith(result.getMethod().getMethodName())) {
            onTestStart(result);
        }
        test.skip("Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }
}
