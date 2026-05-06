package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import reports.ExtentManager;

public class ExtentReportTest {

    @Test
    public void generateReport() {

        ExtentReports extent = ExtentManager.getInstance();

        ExtentTest test =
                extent.createTest("Health Check API Test");

        test.pass("API executed successfully");

        extent.flush();

        System.out.println("Extent Report Generated");
    }
}