package com.chemia.analytical.base.etoetests;

import org.testng.TestNG;

import com.chemia.analytical.listeners.ExtentReportListeners;
public class ETestRunner {

	static TestNG testNg;
	public static void main(String[] args) {
		ExtentReportListeners extent = new ExtentReportListeners();
		testNg = new TestNG();
		testNg.addListener(extent);
		testNg.setTestClasses(new Class[] {
				KeyClass.class,
				EMasterDataCreation.class,
				ProjectNotebookTests.class,
				SmokeCases.class,
				EBaseTest.class});
		testNg.run();
	}
}
