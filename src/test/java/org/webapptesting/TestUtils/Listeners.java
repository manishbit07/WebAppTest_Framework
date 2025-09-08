package org.webapptesting.TestUtils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.webapptesting.pageobject.utils.CommonUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;


public class Listeners extends CommonUtils implements  ITestListener{
	WebDriver driver;
	ExtentTest test;
	ExtentReports extent = ExtentReporterNG.getReporterObject(); //We can access this method without creating object as it was marked static
    
	@Override
	public void onTestStart(ITestResult result)
	{
		 test = extent.createTest(result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{ 
		test.log(Status.PASS, "Test Passed");
		
	}
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		test.fail(result.getThrowable());
		
		try 
		{
			//get driver instance of test case which is in execution to pass for taking screenshot
		driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			//to add screenshot to the report
			test.addScreenCaptureFromPath(getScreenshot(result.getMethod().getMethodName(), driver), result.getMethod().getMethodName());
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
	
	@Override
	public void onFinish(ITestContext context) {
	    System.out.println("Test suite finished: " + context.getName());
	    extent.flush();
	}

}
