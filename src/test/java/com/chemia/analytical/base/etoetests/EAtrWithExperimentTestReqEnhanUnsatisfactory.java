package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.RetryUtils;

public class EAtrWithExperimentTestReqEnhanUnsatisfactory extends EBaseTest {

	private String atrFormNum = "";
	private String exCode = "";
	private String testNum = "";
	private String dKey = getTodaysDateTime();
	private String msg;

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = -1, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_request_enhancement_creating_standaloneatr() {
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
			String[] types = subTypes.split(",");
			myAtrPage.clickAddTestIcon();
			myAtrPage.setTestDetailsTestType(1, (String) data.get("TestType"));
			myAtrPage.setTestDetailsTestSubType(1, types[1] + testKey);
			myAtrPage.setTestDetailsQuantity(1, "40");
			landingPage.waitForOneSecond();
			myAtrPage.setTestDetailsPriority(1, (String) data.get("Priority"));
			myAtrPage.clickSaveTestIcon();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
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
			sa.assertAll();
		}
	}

	@Test(priority = 0, dependsOnMethods = { "TC_chemia_5_1_validate_ard_request_enhancement_creating_standaloneatr" })
	public void TC_chemia_5_1_validate_ard_request_enhancement_tl_test_assigning() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickUnassignedIcon();
			landingPage.setUnassignedTestSearch(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickUnAssignedFirstResultCheckbox();
			landingPage.clickAssignBtn();
			landingPage.waitForTwoSeconds();
			landingPage.setArdChemist((String) data.get("Analyst1"));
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

	@Test(priority = 1, dependsOnMethods = { "TC_chemia_5_1_validate_ard_request_enhancement_tl_test_assigning" })
	public void TC_chemia_5_1_validate_ard_request_enhancement_test_number_generation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
			landingPage.clickAssignedIcon();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickProcessBtn();
			landingPage.clickConfirmationClose();
			landingPage.waitForThreeSeconds();
			testProcessPage.clickGenerateBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
			landingPage.waitForTwoSeconds();
			testNum = testProcessPage.getTestNum();
			System.out.println(testNum);
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2, dependsOnMethods = { "TC_chemia_5_1_validate_ard_request_enhancement_test_number_generation" })
	public void TC_chemia_5_1_validate_ard_request_enhancement_create_experiment_and_add_notebook_reference() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExperimentData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickInProgressIcon();
			landingPage.setInProgressSearchInput(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickInprogessFirstResultCheckbox();
			landingPage.clickInProgessProcessbtn();

			// Adding Experiment
			testProcessPage.clickAddNewExperimentIcon();
			landingPage.waitForHalfSecond();
			testProcessPage.setSelectProject((String) data.get("ProjectCode") + testKey);
			landingPage.waitForHalfSecond();
			testProcessPage.setSelectNotebook((String) data.get("Notebook"));
			landingPage.waitForHalfSecond();
			testProcessPage.setSelectTemplate((String) data.get("Template") + testKey);
			landingPage.waitForHalfSecond();
			testProcessPage.setAim((String) data.get("Aim"));
			testProcessPage.clickAddExperimentPopupSave();
			landingPage.waitForHalfSecond();
			exCode = experimentEditorPage.getExperimentCode();
			System.out.println(exCode);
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

	@Test(priority = 3, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_request_enhancement_create_experiment_and_add_notebook_reference" }
	,retryAnalyzer = RetryUtils.class
	)
	public void TC_chemia_5_1_validate_ard_request_enhancement_experiment_submit_for_approval_along_with_atr() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExperimentData", 1);
			landingPage.clickHomeIcon();
			// Navigation using on going experiment
			landingPage.clickOnGoingIcon();
			landingPage.setOnGoingExpSearchCode(exCode);
			landingPage.waitForHalfSecond();
			landingPage.clickFirstResultOnGoingExperiment();
			landingPage.clickonGoingExperimentEditBtn();

			if (experimentEditorPage.isRestoreDisplayed()) {
				experimentEditorPage.clickNoBtn();
			}
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			// Add ATR Details
			experimentEditorPage.clickSubmitForVerificationCheckbox();
			// popup edit popup
			experimentEditorPage.clickAtrEditIcon();
			experimentEditorPage.clickResultParameterEditIcon();
			experimentEditorPage.setResultParameterEditValue("21");
			experimentEditorPage.clickResultParamterSaveBtn();
			experimentEditorPage.setAtrResultRemarks((String) data.get("Remarks"));
			experimentEditorPage.setAdRemarks((String) data.get("Remarks"));
			experimentEditorPage.clickReportBtn();
			experimentEditorPage.clickFinalReportUploadOptn();
			// experimentEditorPage.clickFinalReportUploadBtn();
			experimentEditorPage.setAtrFinalReport(AppConstants.NEW_ATR_ATTACHEMENT);
			// experimentEditorPage.uploadFile(AppConstants.NEW_ATR_ATTACHEMENT);
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickFinalReportSave();
			experimentEditorPage.clickSaveBtn();
			landingPage.waitForTwoSeconds();
			// Conclusion
			experimentEditorPage.setConclusion("Test Performed");

			// submission
			experimentEditorPage.clickSubmitForApprovalBtn();
			landingPage.waitForOneSecond();
			experimentEditorPage.clickYesBtn();
			landingPage.waitForOneSecond();
			experimentEditorPage.setVerifier((String) data.get("TeamLead"));
			landingPage.waitForFiveSeconds();
			experimentEditorPage.setComments("Please Approve");
			landingPage.waitForOneSecond();
			experimentEditorPage.setPassword(password);
			experimentEditorPage.clickConfirmBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("Success page is not displayed after submitting the experiment for approval");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 4, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_request_enhancement_experiment_submit_for_approval_along_with_atr" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_request_enhancement_experiment_approval() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickApprovalIcon();
			landingPage.setApprovalExpSearchCode(exCode);
			landingPage.clickFirstResultApprovalExperiment();
			landingPage.clickInitiateApproval();
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickAtrEditIcon();
			landingPage.waitForOneSecond();
			experimentViewerPage.clickTestConfirmBtn();
			landingPage.waitForOneSecond();
			experimentViewerPage.setAtrApprovalComments("Approved");
			experimentViewerPage.clickAtrDoneBtn();
			experimentViewerPage.clickApproveBtn();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.setAimAchieved();
			experimentViewerPage.setApprovalComments("Approved");
			experimentViewerPage.setPassword(password);
			experimentViewerPage.clickSubmitBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("success page is not displayed after approving the reworked experiment");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 4, dependsOnMethods = { "TC_chemia_5_1_validate_ard_request_enhancement_experiment_approval" })
	public void TC_chemia_5_1_validate_ard_analyst_raise_test_enhancement_request() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			navigationToMyAtrPage();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			landingPage.waitForHalfSecond();
			myAtrPage.clickFirstResultAtrLink(atrFormNum);
			myAtrPage.clickTestProcessActionIcon();
			myAtrPage.clickTestProcessEnhanReqOptn();
			myAtrPage.setTestProcessRemarks("Please do it again");
			myAtrPage.clickTestProcessEnhanReqBtn();
			try {
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed");
			}
			String status = myAtrPage.getTestStatus();
			if (!status.equalsIgnoreCase("ENHANCEMENT REQUESTED")) {
				throw new Exception("Status of the test is not changed after accepting the test");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {

			sa.assertAll();
		}
	}

	@Test(priority = 4, dependsOnMethods = { "TC_chemia_5_1_validate_ard_analyst_raise_test_enhancement_request" })
	public void TC_chemia_5_1_validate_ard_request_enhancement_test_assigning_from_enhacement_req_tab() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickEnhanReqIcon();
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.setEnhanReqTestSearch(testNum);
			landingPage.waitForHalfSecond();
			landingPage.clickEnhanReqFirstResultTestCheckbox();
			landingPage.clickEnhanReqAssignBtn();
			landingPage.waitForOneSecond();
			landingPage.setArdChemist((String) data.get("Analyst2"));//Changed here
			landingPage.setArtTestAssignRemarks("Assigning");
			landingPage.setPassword(password);
			landingPage.clickAssignSubmitBtn();
			landingPage.waitForTwoSeconds();
			try {
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 5, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_request_enhancement_test_assigning_from_enhacement_req_tab" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_request_enhancement_analyst_test_submission_of_enhancement_requested() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst2");//Changed here
			landingPage.clickHomeIcon();
			landingPage.clickInProgressIcon();
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.setInProgressSearchInput(testNum);
			landingPage.waitForOneSecond();
			landingPage.clickInprogessFirstResultCheckbox();
			landingPage.clickInProgessProcessbtn();

			// Edit test process page
			testProcessPage.clickComplies();
			testProcessPage.clickTestResultEditIcon();
			testProcessPage.setResultSpecification("Specification");
			testProcessPage.setResultValue("4543");
			testProcessPage.clickEditTestDetailSaveBtn();
			testProcessPage.setAdRemarks("Adding the remarks");
			testProcessPage.clickReportBtn();
			testProcessPage.clickUploadOptn();
			testProcessPage.setFinalReport(AppConstants.NEW_ATR_ATTACHEMENT);
			// testProcessPage.clickUploadBtn(AppConstants.NEW_ATR_ATTACHEMENT);
			landingPage.waitForTwoSeconds();
			testProcessPage.clickReportSave();
			testProcessPage.clickActions();
			testProcessPage.clickSubmitOptn();
			landingPage.waitForFourSeconds();
			testProcessPage.setReviewer((String) data.get("Reviewer"));
			testProcessPage.setRemarks("Please Verify");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			landingPage.waitForOneSecond();
			try {
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 6
			, dependsOnMethods = {"TC_chemia_5_1_validate_ard_request_enhancement_analyst_test_submission_of_enhancement_requested" }
			,retryAnalyzer=RetryUtils.class
	)
	public void TC_chemia_5_1_validate_ard_request_enhacement_teamlead_test_verify_of_enhanced_test() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickVerificationRequestIcon();
			landingPage.waitForOneSecond();
			landingPage.setVerificationReqTestNum(testNum);
			landingPage.waitForTwoSeconds();
			landingPage.clickVerificationReqTestCheckbox();
			landingPage.clickVerficationReqProcessBtn();
			testProcessPage.clickVerifyBtn();
			landingPage.waitForTwoSeconds();
			testProcessPage.setRemarks("Verified");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			landingPage.waitForTwoSeconds();
			try {
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 7, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_request_enhacement_teamlead_test_verify_of_enhanced_test" })
	public void TC_chemia_5_1_validate_ard_analyst_test_process_unsatisfactory() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			navigationToMyAtrPage();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			landingPage.waitForOneSecond();
			myAtrPage.clickFirstResultAtrLink(atrFormNum);
			landingPage.waitForHalfSecond();
			myAtrPage.clickTestProcessActionIcon();
			myAtrPage.clickTestProcessUnsatisfactoryOptn();
			myAtrPage.setTestProcessRemarks("Not Satisfied with the result");
			myAtrPage.clickTestProcessUnsatisfactoryOkBtn();
			try {
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed");
			}
			String status = myAtrPage.getTestStatus();
			if (!status.equalsIgnoreCase("UNSATISFACTORY")) {
				throw new Exception(
						"Status of the test is not changed after changes the status as unstatisfactory the test");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

}
