package com.orangehrm.genericscripts;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.orangehealth.utilities.CaptureDefects;
import com.orangehealth.utilities.ReadPropertyFile;
import com.orangehealth.utilities.TimeStamp;

public class EventListners implements ITestListener, I_ApplicationConstants
{
	ExtentSparkReporter reporter;
	ExtentReports reports;
	public void onStart(ITestContext context)
	{
		reporter = new ExtentSparkReporter(reportsPath+" "+context.getName()+ " "+TimeStamp.CurrentTime()+"report.html");
		String docTitle = null;
		String reportname = null;
		try {
			docTitle = ReadPropertyFile.readData("docTitle");
			reportname = ReadPropertyFile.readData("reportname");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		reporter.config().setDocumentTitle(docTitle);
		reporter.config().setReportName(reportname);
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		System.out.println("the test suite"+" "+ context.getName() +" "+"is started");
	}
	public void onFinish(ITestContext context)
	{
		reports.flush();
		System.out.println("the test suite" +" "+ context.getName() +" "+" "+"is finished");
	}
	public void onTestStart(ITestResult result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.INFO,result.getName()+"is started");
		System.out.println("the test case"+" "+ result.getName() +" "+"is finished");
	}
	public void onTestSuccess(ITestResult result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.PASS,result.getName()+"is passed");
		System.out.println("the test case"+" "+ result.getName() +" "+"is passed");
	}
	public void onTestFailure(ITestResult result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.FAIL,result.getName()+"is failed");
		System.out.println("the test case"+" "+ result.getName() +" "+"is failed");
		try
		{
			CaptureDefects.getDefect(result.getName());
		}
		catch(Exception e)
		{
			
		}
	}
	public void onTestSkippede(ITestResult result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.SKIP,result.getName()+"is skipped");
		System.out.println("the test case"+" "+ result.getName() +" "+"is skipped");
	}

}
