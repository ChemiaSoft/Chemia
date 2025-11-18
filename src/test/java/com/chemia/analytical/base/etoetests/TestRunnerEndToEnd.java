package com.chemia.analytical.base.etoetests;

import org.testng.TestNG;

import com.chemia.analytical.listeners.ExtentReportListeners;
public class TestRunnerEndToEnd {

	static TestNG testNg;
	public static void main(String[] args) {
		ExtentReportListeners extent = new ExtentReportListeners();
		testNg = new TestNG();
		testNg.addListener(extent);
		testNg.setTestClasses(new Class[] {
				EAtrWithExperimentRework2.class,
				EAtrWithExperimentTestReqEnhanUnsatisfactory.class,
				EStandaloneAtrTestHandoverTakeover.class,
				EStandaloneAtrTestReqClarification.class,
				EStandaloneAtrWithdraw.class,
				ExperimentalAtrFlow.class,
				EAtrWithExperiment2SV.class,
				AtrPageRegressionCases.class,
				ExperimentalFormRegressionTests.class,
				EBaseTest.class});
		testNg.run();
	}
}
