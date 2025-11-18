package com.chemia.analytical.listeners;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.chemia.analytical.factory.DriverFactory;

public class ExtentReportListeners implements ITestListener {

	private static final String OUTPUT_FOLDER = "./reports/";
	//private static final String FILE_NAME = "TestExecutionReport.html";
	private static final String FILE_NAME = "TestExecutionReport_"+getTodaysDateTime()+".html";

	private static ExtentReports extent = init();
	public static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
	private static ExtentReports extentReports;

	private static ExtentReports init() {

		Path path = Paths.get(OUTPUT_FOLDER);
		if (!Files.exists(path)) {
			try {
				Files.createDirectories(path);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		extentReports = new ExtentReports();
		ExtentSparkReporter reporter = new ExtentSparkReporter(OUTPUT_FOLDER + FILE_NAME);
		reporter.config().setReportName("Analytical_5.1");
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("System", "Windows");
		extentReports.setSystemInfo("Author", "Preetham");
		extentReports.setSystemInfo("Build#", "5.1");
		extentReports.setSystemInfo("Team", "TVG");
		return extentReports;
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Suite started!");

	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println(("Test Suite is ending!"));
		extent.flush();
		test.remove();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName(),
				result.getMethod().getDescription());
		test.set(extentTest);
		test.get().getModel().setStartTime(getTime(result.getStartMillis()));
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println((methodName + " passed!"));
		test.get().pass("Test passed");
		test.get().pass(MediaEntityBuilder
				.createScreenCaptureFromPath(DriverFactory.getScreenshot(methodName), methodName).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println((result.getMethod().getMethodName() + " failed!"));
		String methodName = result.getMethod().getMethodName();
		test.get().fail("Test failed");
		test.get().fail(result.getThrowable(), MediaEntityBuilder
				.createScreenCaptureFromPath(DriverFactory.getScreenshot(methodName), methodName).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println((result.getMethod().getMethodName() + " skipped!"));
		String methodName = result.getMethod().getMethodName();
		test.get().skip("Test skipped");
		test.get().skip(result.getThrowable(), MediaEntityBuilder
				.createScreenCaptureFromPath(DriverFactory.getScreenshot(methodName), methodName).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}

	private Date getTime(long millis) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(millis);
		return calendar.getTime();
	}
	
	public static String getTodaysDateTime() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH:mm:ss");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString().replaceAll("[-:]","_");
		
	}

}
