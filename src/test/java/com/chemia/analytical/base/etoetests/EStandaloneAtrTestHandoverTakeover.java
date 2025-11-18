package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.RetryUtils;

public class EStandaloneAtrTestHandoverTakeover extends EBaseTest {

	private String atrFormNum;
	private String testNum1;
	private String testNum2;
	private String dKey = getTodaysDateTime();
	private String msg;

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = -1, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_handover_takeover_creating_standaloneatr() {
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
			myAtrPage.setSampleCode((String) data.get("SampleCode") + dKey);
			myAtrPage.setSampleType((String) data.get("SampleType"));
			myAtrPage.setSampleBatchNumber((String) data.get("BatchNum") + dKey);
			myAtrPage.setSampleQuantity("100");
			myAtrPage.setSampleQuantityUom((String) data.get("UOM"));
			landingPage.waitForHalfSecond();
			myAtrPage.clickSampleSave();
			landingPage.clickConfirmationClose();

			// test uploads
			String subTypes = (String) data.get("TestSubType");
			String[] Types = subTypes.split(",");
			int i = 1;
			for (String type : Types) {
				myAtrPage.clickAddTestIcon();
				myAtrPage.setTestDetailsTestType(i, (String) data.get("TestType"));
				myAtrPage.setTestDetailsTestSubType(i, type + testKey);
				myAtrPage.setTestDetailsQuantity(i, "40");
				landingPage.waitForOneSecond();
				myAtrPage.setTestDetailsPriority(i, (String) data.get("Priority"));
				myAtrPage.setTestRemarks(i, type);
				myAtrPage.clickSaveTestIcon();
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
				i = i + 2;
			}
			myAtrPage.clickAtrFormSave();
			landingPage.clickConfirmationClose();
			myAtrPage.waitForFormWithdrawBtn();//wait added
			landingPage.waitForThreeSeconds();
			atrFormNum = myAtrPage.getAtrFormNumber("ATR Form");
			System.out.println(atrFormNum);
			myAtrPage.clickAtrFormSubmit();
			landingPage.waitForTwoSeconds();
			myAtrPage.setPopupTeamName((String) data.get("TeamName"));
			myAtrPage.setPassword(password);
			myAtrPage.clickAtrPopupSubmit();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 0, dependsOnMethods = { "TC_chemia_5_1_validate_ard_handover_takeover_creating_standaloneatr" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_tl_test_assigning() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickUnassignedIcon();
			landingPage.waitForHalfSecond();
			landingPage.setUnassignedTestSearch(atrFormNum);
			String Type = ((String) data.get("TestSubType")).split(",")[0];
			landingPage.clickUnAssignedResultTypeCheckbox(Type);
			landingPage.clickAssignBtn();
			landingPage.setArdChemist((String) data.get("Analyst1"));
			landingPage.setPassword(password);
			landingPage.clickAssignSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
			landingPage.setUnassignedTestSearch(atrFormNum);
			landingPage.waitForTwoSeconds();
			landingPage.clickUnAssignedFirstResultCheckbox();
			landingPage.clickAssignBtn();
			landingPage.setArdChemist((String) data.get("Analyst2"));
			landingPage.setPassword(password);
			landingPage.clickAssignSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 1, dependsOnMethods = { "TC_chemia_5_1_validate_ard_handover_takeover_tl_test_assigning" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_delegating_test_to_tl() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickAssignedIcon();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForHalfSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickAssignedDelegateBtn();
			landingPage.setDelegateAdTeamLead((String) data.get("TeamLead"));
			landingPage.setDelegateRemarks("Please complete the test");
			landingPage.setDelegatePassword(password);
			landingPage.clickDelegateSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2, dependsOnMethods = { "TC_chemia_5_1_validate_ard_handover_takeover_delegating_test_to_tl" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_analyst1_taking_over() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
			landingPage.clickAssignedIcon();
			landingPage.clickAssignedAssignedToOthersTab();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForHalfSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickAssignedTakeoverBtn();
			landingPage.waitForOneSecond();
			landingPage.setTakeoverRemarks("Taking over the test");
			landingPage.setTakeoverPassword(password);
			landingPage.clickTakeoverSubmitBtn();
			landingPage.waitForTwoSeconds();
			// Confirmation message is not present for taking over the test
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 3, dependsOnMethods = { "TC_chemia_5_1_validate_ard_handover_takeover_delegating_test_to_tl" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_tl_test_assign_to_anayst2() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickDelegateToMeIcon();
			landingPage.setDelegateToMeAtrFormNum(atrFormNum);
			landingPage.clickDelegateToMeSearchBtn();
			landingPage.clickDelegateToMeFirstResultCheckbox();
			landingPage.clickDelegateToMeAssignBtn();
			landingPage.setArdChemist((String) data.get("Analyst2"));
			landingPage.setPassword(password);
			landingPage.clickAssignSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 4, dependsOnMethods = { "TC_chemia_5_1_validate_ard_handover_takeover_analyst1_taking_over" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_analyst1_test_number_generation_adding_dummy_reference() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
			landingPage.clickAssignedIcon();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForHalfSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickProcessBtn();
			landingPage.clickConfirmationClose();
			landingPage.waitForThreeSeconds();
			// Process the test
			testProcessPage.clickGenerateBtn();
			landingPage.waitForFourSeconds();
			testNum1 = testProcessPage.getTestNum();
			System.out.println(testNum1);
			testProcessPage.setNotebookReference("NA");
			testProcessPage.clickNotebookReferenceSaveIcon();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 5, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_handover_takeover_analyst1_test_number_generation_adding_dummy_reference" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_analyst1_test_submit_for_verification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickInProgressIcon();
			landingPage.setInProgressSearchInput(testNum1);
			landingPage.waitForHalfSecond();
			landingPage.clickInprogessFirstResultCheckbox();
			landingPage.clickProcessBtn();

			// Editing the Atr Results
			testProcessPage.clickComplies();
			testProcessPage.clickTestResultEditIcon();
			testProcessPage.setResultSpecification("Completeness of solution");
			testProcessPage.setResultValue("45");
			testProcessPage.clickEditTestDetailSaveBtn();
			testProcessPage.setAdRemarks("Adding the remarks");
			testProcessPage.clickReportBtn();
			testProcessPage.clickUploadOptn();
			testProcessPage.setFinalReport(AppConstants.NEW_ATR_ATTACHEMENT);
			// testProcessPage.clickUploadBtn(AppConstants.NEW_ATR_ATTACHEMENT);
			testProcessPage.clickReportSave();
			testProcessPage.clickActions();
			testProcessPage.clickSubmitOptn();
			landingPage.waitForFourSeconds();
			testProcessPage.setReviewer((String) data.get("Reviewer"));
			testProcessPage.setRemarks("Please Verify");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 6, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_handover_takeover_analyst1_test_submit_for_verification" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_test_verify_from_analyst1() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickVerificationRequestIcon();
			landingPage.waitForOneSecond();
			landingPage.setVerificationReqTestNum(testNum1);
			landingPage.waitForOneSecond();
			landingPage.clickVerificationReqTestCheckbox();
			landingPage.clickProcessBtn();
			testProcessPage.clickVerifyBtn();
			landingPage.waitForTwoSeconds();
			testProcessPage.setRemarks("Verified");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 7, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_handover_takeover_tl_test_assign_to_anayst2" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_handover_takeover_analyst2_test_number_generation_adding_dummy_reference() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst2");
			landingPage.clickHomeIcon();
			landingPage.clickAssignedIcon();
			landingPage.waitForOneSecond();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForHalfSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickProcessBtn();
			// Process the test
			landingPage.clickConfirmationClose();
			landingPage.waitForThreeSeconds();
			testProcessPage.clickGenerateBtn();
			System.out.println(landingPage.getConfirmationMessage());
			testNum2 = testProcessPage.getTestNum();
			System.out.println(testNum2);
			testProcessPage.setNotebookReference("NA");
			testProcessPage.clickNotebookReferenceSaveIcon();
			try {
				landingPage.getConfirmationMessage();
			} catch (Exception e) {
				System.out.println("Confirmation message is not displayed after test generation");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 8, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_handover_takeover_analyst2_test_number_generation_adding_dummy_reference" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_analyst2_test_submit_for_verification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst2");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickInProgressIcon();
			landingPage.setInProgressSearchInput(testNum2);
			landingPage.clickInprogessFirstResultCheckbox();
			landingPage.clickProcessBtn();

			// Editing the Atr Results
			testProcessPage.clickTestResultEditIcon();
			testProcessPage.setNumericSpecLowerLimit("20");
			testProcessPage.setNumericSpecUpperLimit("30");
			testProcessPage.setNumericSpecUom();
			testProcessPage.setNumericSpecValue("25");

			testProcessPage.clickEditTestDetailSaveBtn();
			testProcessPage.setAdRemarks("Adding the remarks");
			testProcessPage.clickReportBtn();
			testProcessPage.clickUploadOptn();
			testProcessPage.setFinalReport(AppConstants.NEW_ATR_ATTACHEMENT);
			// testProcessPage.clickUploadBtn(AppConstants.NEW_ATR_ATTACHEMENT);
			testProcessPage.clickReportSave();
			testProcessPage.clickActions();
			testProcessPage.clickSubmitOptn();
			landingPage.waitForFourSeconds();
			testProcessPage.setReviewer((String) data.get("Reviewer"));
			testProcessPage.setRemarks("Please Verify");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 9, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_handover_takeover_analyst2_test_submit_for_verification" })
	public void TC_chemia_5_1_validate_ard_handover_takeover_test_verify_from_analyst2() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickVerificationRequestIcon();
			landingPage.waitForOneSecond();
			landingPage.setVerificationReqTestNum(testNum2);
			landingPage.waitForHalfSecond();
			landingPage.clickVerificationReqTestCheckbox();
			landingPage.clickProcessBtn();
			testProcessPage.clickVerifyBtn();
			landingPage.waitForTwoSeconds();
			testProcessPage.setRemarks("Verified");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 10, dependsOnMethods = { "TC_chemia_5_1_validate_ard_handover_takeover_test_verify_from_analyst2",
			"TC_chemia_5_1_validate_ard_handover_takeover_test_verify_from_analyst1" })
	public void TC_chemia_5_1_validate_analytical_new_atr_accept_test_result() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			navigationToMyAtrPage();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			landingPage.waitForHalfSecond();
			myAtrPage.clickResultAtrLink();
			landingPage.waitForFourSeconds();
			myAtrPage.clickTestProcessActionIcon();
			myAtrPage.clickTestProcessAcceptOptn();
			myAtrPage.setTestProcessRemarks("Satisfied");
			myAtrPage.clickTestProcessAcceptBtn();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			landingPage.waitForTwoSeconds();
			myAtrPage.clickTestProcessActionIcon2();
			myAtrPage.clickTestProcessAcceptOptn();
			myAtrPage.setTestProcessRemarks("Satisfied");
			myAtrPage.clickTestProcessAcceptBtn();
			System.out.println(landingPage.getConfirmationMessage());
			myAtrPage.clickConfirmationClose();
			myAtrPage.clickPopupCancel();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

}
