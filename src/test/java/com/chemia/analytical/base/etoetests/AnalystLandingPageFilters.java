package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AnalystLandingPageFilters extends EBaseTest {

	Map<String, Object> data;
	private String dKey = getTodaysDateTime();

	@BeforeClass
	public void LoginToApplication() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
		} catch (Exception e) {
			sa.assertTrue(false);
		} finally {
			sa.assertAll();
		}
	}

	@AfterClass
	public void LogoutFromApplication() {
		logout();
	}


	@Test(priority = 1)
	public void TC_chemia_5_1_validate_ard_atr_selected_form_displayed() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToMyAtrPage();
			myAtrPage.clickPopupCancel();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	

	



}
