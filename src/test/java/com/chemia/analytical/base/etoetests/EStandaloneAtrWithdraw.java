package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.RetryUtils;

public class EStandaloneAtrWithdraw extends EBaseTest {

	private String atrFormNum = "";
	private String dKey = getTodaysDateTime();
	private String msg;

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = -1,retryAnalyzer=RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_withdraw_new_standaloneatr_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			navigationToMyAtrPage();
			String formName = (String) data.get("FormName") + testKey;
			myAtrPage.clickNewAtr();
			myAtrPage.setFormType(formName);
			myAtrPage.clickFormTypeSubmit();
			// summary
			myAtrPage.setProjectCode((String) data.get("ProductCode") + dKey);
			myAtrPage.setProductName((String) data.get("ProductName") + dKey);
			myAtrPage.setReportType("Coa");
			myAtrPage.setFormRemarks((String) data.get("Objective") + dKey);
			myAtrPage.setObjectives((String) data.get("Remarks") + dKey);

			// Sample Details
			myAtrPage.clickSampleAddIcon();
			landingPage.waitForOneSecond();
			myAtrPage.setSampleCode((String) data.get("SampleCode") + key);
			myAtrPage.setSampleType((String) data.get("SampleType"));
			myAtrPage.setSampleBatchNumber((String) data.get("BatchNum") + key);
			myAtrPage.setSampleQuantity("100");
			landingPage.waitForHalfSecond();
			myAtrPage.setSampleQuantityUom((String) data.get("UOM"));
			myAtrPage.clickSampleSave();

			// test uploads
			String subTypes = (String) data.get("TestSubType");
			String[] types = subTypes.split(",");
			myAtrPage.clickAddTestIcon();
			myAtrPage.setTestDetailsTestType(1, (String) data.get("TestType"));
			myAtrPage.setTestDetailsTestSubType(1, types[1] + testKey);
			myAtrPage.setTestDetailsQuantity(1, "40");
			landingPage.waitForOneSecond();
			myAtrPage.setTestDetailsPriority(1, (String) data.get("Priority"));
			myAtrPage.clickSaveTestIcon();
			landingPage.waitForTwoSeconds();
			myAtrPage.clickAtrFormSave();
			landingPage.clickConfirmationClose();
			myAtrPage.waitForFormWithdrawBtn();//wait added
			landingPage.waitForThreeSeconds();
			atrFormNum = myAtrPage.getAtrFormNumber("ATR Form");
			System.out.println(atrFormNum);
			myAtrPage.clickAtrFormSubmit();
			
			myAtrPage.setPopupTeamName((String) data.get("TeamName"));
			
			myAtrPage.setPassword(password);
			myAtrPage.clickAtrPopupSubmit();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			}catch(Exception e) {
				throw new Exception(e.getMessage());
			}

		} catch (Exception e) {
			sa.assertTrue(false,e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 0, dependsOnMethods = { "TC_chemia_5_1_validate_ard_withdraw_new_standaloneatr_creation" })
	public void TC_chemia_5_1_validate_analytical_new_atr_form_withdraw() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			navigationToMyAtrPage();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			myAtrPage.clickFirstResultAtrCheckbox();
			myAtrPage.clickWithdrawBtn();
			myAtrPage.setWithdrawRemarks("Withdrawing the ATR Form");
			myAtrPage.setRemarksPassowrd(password);
			myAtrPage.clickRemarkSubmitBtn();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			String expectedStatus = "WITHDRAWN";
			String actualStatus = myAtrPage.getFirstResultAtrStatus();
			if (!actualStatus.contains(expectedStatus)) {
				throw new Exception("Withdraw ATR failed as the status is not reflected");
			}

		} catch (Exception e) {
			sa.assertTrue(false,e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

}
