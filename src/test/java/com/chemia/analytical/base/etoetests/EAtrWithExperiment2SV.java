package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.RetryUtils;

public class EAtrWithExperiment2SV extends EBaseTest {

	private String atrFormNum = "";
	private String testNum = "";
	private String exCode = "";
	private String dKey = getTodaysDateTime();
	private String msg;	
	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = -1)
	public void TC_chemia_5_1_validate_enabling_two_step_verification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("qa");
			navigationToAnalyticalSettingsPage();
			boolean result = analyticalSettingsPage.isIncludeVerificationSelected();
			if (!result) {
				analyticalSettingsPage.clickIncludeVerificationCheckbox();
				analyticalSettingsPage.clickSaveBtn();
				landingPage.waitForHalfSecond();
				analyticalSettingsPage.clickConfirmationYes();
				landingPage.waitForHalfSecond();
				analyticalSettingsPage.setRemarks("Switching to two step verification");
				analyticalSettingsPage.clickConfirmationSavebtn();
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 0, dependsOnMethods = {
			"TC_chemia_5_1_validate_enabling_two_step_verification" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_tl_enable_include_verfication_flow_for_notebook() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + testKey);
			//landingPage.setProject("ProductCode_002");
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickRequiredNotebookIcon("Routine Analysis");
			landingPage.waitForOneSecond();
			notebookEditorPage.clickSummaryIcon();
			landingPage.waitForOneSecond();
			if (!notebookEditorPage.isIncludeVerificationCheckboxSelected()) {
				notebookEditorPage.clickSummaryEditBtn();
				notebookEditorPage.clickIncludeVerificationFlowCheckbox();
				notebookEditorPage.clickSummarySaveBtn();
				System.out.println(landingPage.getConfirmationMessage());
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 1, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_tl_enable_include_verfication_flow_for_notebook" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_2sv_experimental_flow_adding_new_experiment() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExperimentData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + testKey);
			//landingPage.setProject("ProductCode_002");
			landingPage.clickGo();
			landingPage.waitForOneSecond();
			projectEditorPage.clickRequiredNotebookIcon("Routine Analysis");
			landingPage.waitForTwoSeconds();
			notebookEditorPage.clickExperimentIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickAddExperimentBtn();
			notebookEditorPage.setTemplate((String) data.get("Template") + testKey);
			landingPage.waitForOneSecond();
			notebookEditorPage.setTestType((String) data.get("TestType"));
			landingPage.waitForOneSecond();
			notebookEditorPage.setTestSubType((String) data.get("SubType1") + testKey);
			landingPage.waitForOneSecond();
			notebookEditorPage.setAim((String) data.get("Aim") + dKey);
			notebookEditorPage.clickAddExperimentSave();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed after creating the new experiment");
			}

			exCode = notebookEditorPage.getFirstResultExperimentCode();
			System.out.println(exCode);

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2, dependsOnMethods = { "TC_chemia_5_1_validate_ard_2sv_experimental_flow_adding_new_experiment" },retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_2sv_creating_standaloneatr() {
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
			myAtrPage.setSampleQuantityUom((String) data.get("UOM"));
			landingPage.waitForOneSecond();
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

	@Test(priority = 3, dependsOnMethods = { "TC_chemia_5_1_validate_ard_2sv_creating_standaloneatr" })
	public void TC_chemia_5_1_validate_ard_2sv_self_assign_and_test_number_generation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
			landingPage.clickTeamQueueIcon();
			landingPage.waitForOneSecond();
			landingPage.setTeamQueueFormSearch(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickTeamQueueFirstResultCheckbox();
			landingPage.clickTeamQueueAcceptBtn();
			landingPage.waitForTwoSeconds();
			landingPage.setTeamQueuePassword(password);
			landingPage.clickTeamQueueSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmaiton message is not displayed");
			}
			landingPage.clickAssignedIcon();
			landingPage.waitForThreeSeconds();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickProcessBtn();
			landingPage.clickConfirmationClose();
			testProcessPage.clickGenerateBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception(e.getMessage());
			}
			testNum = testProcessPage.getTestNum();
			System.out.println(testNum);

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 4
	 ,dependsOnMethods = { "TC_chemia_5_1_validate_ard_2sv_self_assign_and_test_number_generation" }
	)
	public void TC_chemia_5_1_validate_ard_2sv_searching_experiment_add_notebook_reference() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExperimentData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickInProgressIcon();
			landingPage.waitForTwoSeconds();
			landingPage.setInProgressSearchInput(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickInprogessFirstResultCheckbox();
			landingPage.clickInProgessProcessbtn();

			// Adding Experiment
			testProcessPage.clickNotebookReferenceSearchIcon();
			landingPage.waitForTwoSeconds();
			testProcessPage.setSearchProject((String) data.get("ProjectCode") + testKey);
			//testProcessPage.setSearchProject("ProductCode_002");
			landingPage.waitForHalfSecond();
			testProcessPage.setSearchNotebook("Routine Analysis");
			landingPage.waitForHalfSecond();
			testProcessPage.setSearchExperiment(exCode);
			landingPage.waitForHalfSecond();
			testProcessPage.clickSearchExpPopupSavebtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("Confirmation message is not displayed");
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
			"TC_chemia_5_1_validate_ard_2sv_searching_experiment_add_notebook_reference" },retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_2sv_experiment_submit_for_verification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExperimentData", 1);
			landingPage.clickHomeIcon();
			// Navigation using on going experiment
			landingPage.clickOnGoingIcon();
			landingPage.waitForTwoSeconds();
			landingPage.setOnGoingExpSearchCode(exCode);
			landingPage.waitForOneSecond();
			landingPage.clickFirstResultOnGoingExperiment();
			landingPage.clickonGoingExperimentEditBtn();

			if (experimentEditorPage.isRestoreDisplayed()) {
				experimentEditorPage.clickNoBtn();
			}
			experimentEditorPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			// editing the test results
			experimentEditorPage.clickAtrEditIcon();
			experimentEditorPage.clickResultParameterEditIcon();
			experimentEditorPage.setResultParameterEditValue("21");
			experimentEditorPage.clickResultParamterSaveBtn();
			experimentEditorPage.setAtrResultRemarks((String) data.get("Remarks"));
			experimentEditorPage.setAdRemarks((String) data.get("Remarks"));
			experimentEditorPage.clickReportBtn();
			experimentEditorPage.clickFinalReportUploadOptn();
			experimentEditorPage.setAtrFinalReport(AppConstants.NEW_ATR_ATTACHEMENT);
			landingPage.waitForThreeSeconds();
			experimentEditorPage.clickFinalReportSave();
			experimentEditorPage.clickSaveBtn();

			// Conclusion
			experimentEditorPage.setConclusion("Test Performed");

			// submission
			experimentEditorPage.clickSubmitForReviewBtn();
			landingPage.waitForTwoSeconds();
			experimentEditorPage.setVerifier((String) data.get("TeamLead"));
			landingPage.waitForFiveSeconds();
			experimentEditorPage.setComments("Please verify");
			experimentEditorPage.setPassword(password);
			experimentEditorPage.clickVerifyConfirm();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("Success page is not displayed after submitting the experiment for review");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 4, dependsOnMethods = { "TC_chemia_5_1_validate_ard_2sv_experiment_submit_for_verification" })
	public void TC_chemia_5_1_validate_ard_2sv_experiment_verification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickVerificationIcon();
			landingPage.waitForTwoSeconds();
			landingPage.setVerificationExpSearchCode(exCode);
			landingPage.waitForHalfSecond();
			landingPage.clickFirstResultVerificationExperiment();
			landingPage.clickInitiateVerification();
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickVerifyButton();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.setVerifyComments("Verified");
			experimentViewerPage.setPassword(password);
			experimentViewerPage.clickSubmitBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("Success page is not displayed after verifying the experiment");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 5, dependsOnMethods = { "TC_chemia_5_1_validate_ard_2sv_experiment_verification" })
	public void TC_chemia_5_1_validate_ard_2sv_verified_experiment_submission() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + testKey);
			//landingPage.setProject("ProductCode_002");
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickRequiredNotebookIcon("Routine Analysis");
			landingPage.waitForTwoSeconds();
			notebookEditorPage.setExperimentCodeSearch(exCode);
			landingPage.waitForHalfSecond();
			notebookEditorPage.clickFirstResultExpCheckbox();
			notebookEditorPage.clickEditExperimentBtn();
			experimentEditorPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickSubmitForVerificationCheckbox();// sendingatrcheckbox
			landingPage.waitForOneSecond();
			experimentEditorPage.clickSubmitForApprovalBtn();
			experimentEditorPage.clickYesBtn();
			experimentEditorPage.setVerifier((String) data.get("TeamLead"));
			landingPage.waitForFourSeconds();
			experimentEditorPage.setComments("Please approve");
			landingPage.waitForTwoSeconds();
			experimentEditorPage.setPassword(password);
			landingPage.waitForOneSecond();
			experimentEditorPage.clickConfirmBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("Success page is not displayed after experiment submission");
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
			, dependsOnMethods = { "TC_chemia_5_1_validate_ard_2sv_verified_experiment_submission" }
	)
	public void TC_chemia_5_1_validate_ard_2sv_experiment_approval() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickApprovalIcon();
			landingPage.waitForTwoSeconds();
			landingPage.setApprovalExpSearchCode(exCode);
			landingPage.waitForHalfSecond();
			landingPage.clickFirstResultApprovalExperiment();
			landingPage.clickInitiateApproval();
			experimentEditorPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickAtrEditIcon();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickTestConfirmBtn();
			experimentViewerPage.setAtrApprovalComments("Approved");
			experimentViewerPage.clickAtrDoneBtn();
			landingPage.waitForFiveSeconds();
			experimentViewerPage.clickApproveBtn();
			landingPage.waitForFourSeconds();
			experimentViewerPage.setAimAchieved();
			experimentViewerPage.setVerifyComments("Approved");
			experimentViewerPage.setPassword(password);
			experimentViewerPage.clickSubmitBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("Success page is not displayed after experiment submission");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

}
