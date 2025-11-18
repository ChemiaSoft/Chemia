package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SpecificationTests extends EBaseTest {

	Map<String, Object> data;
	private String dKey = getTodaysDateTime();


	@Test(priority = 1)
	public void TC_chemia_5_1_validate_ard_specification_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst");
			landingPage.clickHomeIcon();
			// landingPage.setProject((String) data.get("ProjectCode") + testKey);
			landingPage.setProject("ProductCode_002");
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			notebookEditorPage.clickSpecificationIcon();
			landingPage.waitForOneSecond();
			specificationTab.clickAddSpecificationIcon();
			specificationTab.setSpecificationName("Spec01");
			specificationTab.setSpecificationType("Raw");
			specificationTab.setShortCode("SP001");
			specificationTab.setSpecificationDescrition("This is the description for the specification");
			specificationTab.clickAddTestIcon();
			specificationTab.setTestType(dKey);
			specificationTab.setTestSubType(dKey);
//			specificationTab.
			
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	

	



}
