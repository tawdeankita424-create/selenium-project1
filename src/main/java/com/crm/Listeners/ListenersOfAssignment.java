package com.crm.Listeners;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.BaseClass.BaseClass;

public class ListenersOfAssignment implements ITestListener {
	public class TakeScreenshotListeners  extends BaseClass implements ITestListener{
		public static ExtentSparkReporter spark = null;
		public static ExtentReports report = null;
		public static ExtentTest test = null;

		@Override
		public void onTestStart(ITestResult result) {
			String name = result.getMethod().getMethodName();
			Reporter.log(name + " is onteststart", true);
			test = report.createTest(name);
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			String name = result.getMethod().getMethodName();
//			Reporter.log(name + " is ontestsuccess", true);
			test.log(Status.PASS, name+"is pass");

		}

		@Override
		public void onTestFailure(ITestResult result) {
			String date = LocalDateTime.now().toString().replace(';', '-');
			String name = result.getMethod().getMethodName();
			String dynamicname = date + name;
			try {
				Thread.sleep(2000);
			} catch (InterruptedException ie) {
				ie.printStackTrace();
			}
			Reporter.log(name + " ontestfailure", true);
			TakesScreenshot ts = (TakesScreenshot) driver;
			String from = ts.getScreenshotAs(OutputType.BASE64);
			test.addScreenCaptureFromBase64String(from);
			
//			File to = new File(".\\src\\test\\resources\\Screenshot\\" + dynamicname + ".png");
//			try {
//				FileHandler.copy(from, to);
//			} catch (IOException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			test.log(Status.FAIL,name+"is fail");
		}

		@Override
		public void onTestSkipped(ITestResult result) {
			String name = result.getMethod().getMethodName();
			Reporter.log(name + " onTestSkipped", true);
			test.log(Status.SKIP,name+"is skip");
		}

		@Override
		public void onStart(ITestContext context) {
//			String name=result.getMethod().getMethodName();
			Reporter.log(" onstart", true);
			spark = new ExtentSparkReporter(".\\src\\test\\resources\\ExtendReportForLogin\\report1.html");
			spark.config().setDocumentTitle("orangeHrm");
			spark.config().setReportName("Ankita");
			spark.config().setTheme(Theme.STANDARD);
//			ExtentReport
			report = new ExtentReports();
//			set System configuration
			report.setSystemInfo("system Brand", "hp");
			report.setSystemInfo("os", "window-11");
			report.setSystemInfo("Browser", "chrome-111");
//			attach spark to report
			report.attachReporter(spark);

		}

		@Override
		public void onFinish(ITestContext context) {
//			String name=result.getMethod().getMethodName();
			Reporter.log(" onfinish", true);
			report.flush();

		}

	}

	}

		