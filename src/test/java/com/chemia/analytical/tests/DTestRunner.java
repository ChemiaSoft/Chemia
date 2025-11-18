package com.chemia.analytical.tests;

import java.util.Collections;

import org.testng.TestNG;

public class DTestRunner {

	static TestNG testNg;
	public static void main(String[] args) {
		//ExtentReportListeners extent = new ExtentReportListeners();
		testNg = new TestNG();
		//testNg.addListener(extent);
		testNg.setTestSuites(Collections.singletonList("./src/test/java/com/chemia/analytical/tests/testng.xml"));
		testNg.run();
	}
}
