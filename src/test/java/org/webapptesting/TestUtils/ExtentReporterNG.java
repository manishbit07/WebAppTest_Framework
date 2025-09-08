package org.webapptesting.TestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	static ExtentReports extent;
	
	public static ExtentReports getReporterObject()
	{
		//ExtentReports   //ExtentSparkReporter
		String reportPath= "//WebAppTestingFramework//reports//ExtentReportIndex.html";
		ExtentSparkReporter reporter= new ExtentSparkReporter(reportPath);
		
		reporter.config().setReportName("Web App Report");
		reporter.config().setDocumentTitle("Web AppTest Basic Result");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Manish");
		
		return extent;
	}
	
}
