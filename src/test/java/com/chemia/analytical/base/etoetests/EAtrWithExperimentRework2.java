package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.RetryUtils;

public class EAtrWithExperimentRework2 extends EBaseTest {

	private String atrFormNum = "";
	private String testNum;
	private String exCode = "";
	private String dKey = getTodaysDateTime();
	private String msg;

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = -2)
	public void TC_chemia_5_1_validate_disabling_two_step_verification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("qa");
			navigationToAnalyticalSettingsPage();
			boolean result = analyticalSettingsPage.isIncludeVerificationSelected();
			if (result) {
				analyticalSettingsPage.clickIncludeVerificationCheckbox();
				analyticalSettingsPage.clickSaveBtn();
				landingPage.waitForHalfSecond();
				analyticalSettingsPage.clickConfirmationYes();
				landingPage.waitForHalfSecond();
				analyticalSettingsPage.setRemarks("Switching to single step verification");
				analyticalSettingsPage.clickConfirmationSavebtn();
				landingPage.waitForTwoSeconds();
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = -1, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_rework_creating_standaloneatr() {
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
			myAtrPage.waitForFormWithdrawBtn();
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

	@Test(priority = 0, dependsOnMethods = { "TC_chemia_5_1_validate_ard_rework_creating_standaloneatr" })
	public void TC_chemia_5_1_validate_ard_rework_test_assigning() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickUnassignedIcon();
			landingPage.waitForOneSecond();
			landingPage.setUnassignedTestSearch(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickUnAssignedFirstResultCheckbox();
			landingPage.clickAssignBtn();
			landingPage.waitForOneSecond();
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

	@Test(priority = 1, dependsOnMethods = { "TC_chemia_5_1_validate_ard_rework_test_assigning" })
	public void TC_chemia_5_1_validate_ard_rework_test_number_generation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
			landingPage.clickAssignedIcon();
			landingPage.waitForOneSecond();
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

	@Test(priority = 2, dependsOnMethods = { "TC_chemia_5_1_validate_ard_rework_test_number_generation" },retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_rework_create_experiment_and_add_notebook_reference() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExperimentData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickInProgressIcon();
			landingPage.waitForOneSecond();
			landingPage.setInProgressSearchInput(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickInprogessFirstResultCheckbox();
			landingPage.clickInProgessProcessbtn();

			// Adding Experiment
			testProcessPage.clickAddNewExperimentIcon();
			testProcessPage.setSelectProject((String) data.get("ProjectCode") + testKey);
			testProcessPage.setSelectNotebook((String) data.get("Notebook"));
			testProcessPage.setSelectTemplate((String) data.get("Template") + testKey);
			landingPage.waitForOneSecond();
			testProcessPage.setAim((String) data.get("Aim"));
			testProcessPage.clickAddExperimentPopupSave();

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
			"TC_chemia_5_1_validate_ard_rework_create_experiment_and_add_notebook_reference" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_rework_experiment_submit_for_approval_along_with_atr() {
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
			experimentEditorPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			// Add ATR Details
			experimentEditorPage.clickSubmitForVerificationCheckbox();
			// popup edit popup
			experimentEditorPage.clickAtrEditIcon();
			experimentEditorPage.clickAtrComplies(1);
			experimentEditorPage.clickResultParameterEditIcon();
			experimentEditorPage.setResultParameterEditValue("21");
			experimentEditorPage.setResultParameterSpecificationValue("21");
			experimentEditorPage.clickResultParamterSaveBtn();
			experimentEditorPage.setAtrResultRemarks((String) data.get("Remarks"));
			experimentEditorPage.setAdRemarks((String) data.get("Remarks"));
			experimentEditorPage.clickReportBtn();
			experimentEditorPage.clickFinalReportUploadOptn();
			experimentEditorPage.setAtrFinalReport(AppConstants.NEW_ATR_ATTACHEMENT);
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickFinalReportSave();
			experimentEditorPage.clickSaveBtn();
			landingPage.waitForFourSeconds();
			// Conclusion
			experimentEditorPage.setConclusion("Test Performed");
			// submission
			experimentEditorPage.clickSubmitForApprovalBtn();
			experimentEditorPage.clickYesBtn();
			landingPage.waitForFourSeconds();
			experimentEditorPage.setVerifier((String) data.get("TeamLead"));
			experimentEditorPage.setComments("Please Approve");
			experimentEditorPage.setPassword(password);
			landingPage.waitForFiveSeconds();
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
			"TC_chemia_5_1_validate_ard_rework_experiment_submit_for_approval_along_with_atr" })
	public void TC_chemia_5_1_validate_ard_tl_return_for_rework() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickApprovalIcon();
			landingPage.setApprovalExpSearchCode(exCode);
			landingPage.waitForOneSecond();
			landingPage.clickFirstResultApprovalExperiment();
			landingPage.clickInitiateApproval();
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForOneSecond();
			experimentViewerPage.clickAtrEditIcon();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickTestConfirmBtn();
			experimentViewerPage.setAtrApprovalComments("Approve");
			experimentViewerPage.clickAtrDoneBtn();
			landingPage.waitForFiveSeconds();
			experimentViewerPage.clickComments("Experiment Parameters");
			landingPage.waitForOneSecond();
			experimentViewerPage.setComments("Add the experiment Parameters");
			experimentViewerPage.commentsPopupAddBtn();
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickReturnBtn();
			experimentViewerPage.setComments("work on the comments");
			experimentViewerPage.setPassword(password);
			experimentViewerPage.clickConfirmBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("success page is not displayed after returning the experiment for rework");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 5,dependsOnMethods = {"TC_chemia_5_1_validate_ard_tl_return_for_rework" }, retryAnalyzer = RetryUtils.class
			)
	public void TC_chemia_5_1_validate_analyst_working_on_rework() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickReworkIcon();
			landingPage.setReworkExpSearchCode(exCode);
			landingPage.clickFirstResultReworkExperiment();
			landingPage.clickReworkEditBtn();
			if(experimentEditorPage.isRestoreDisplayed()) {
				experimentEditorPage.clickNoBtn();
			}
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForOneSecond();
			experimentEditorPage.scrollToExperimentParamter();
			for (int i = 1; i <= 3; i++) {
				Map<String, Object> paramData = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExParam", i);
				experimentEditorPage.clickExpParamAddIcon();
				experimentEditorPage.setParameterCode(i, (String)paramData.get("Code"));
				experimentEditorPage.setParameterName(i, (String)paramData.get("ParameterName"));
				experimentEditorPage.setParamInputOutput(i, (String)paramData.get("Input/Output"));
				String resultType = (String) paramData.get("UserEntered/Formula");
				if (resultType.equalsIgnoreCase("Formula")) {
					experimentEditorPage.setParamUserEnteredFormula(i, (String)paramData.get("UserEntered/Formula"));
					experimentEditorPage.setParamFormula(i, (String)paramData.get("Formula"));
				} else {
					experimentEditorPage.setParamUserEnteredFormula(i, (String)paramData.get("UserEntered/Formula"));
					experimentEditorPage.setParamterType2(i, (String)paramData.get("Type"));
					experimentEditorPage.setParamterValue2(i, (String)paramData.get("Value"));
					experimentEditorPage.setParamUom(i, (String)paramData.get("UOM"));
				}
			}
			experimentEditorPage.clickParamterSaveIcon();
			landingPage.clickConfirmationClose();
			experimentEditorPage.clickSubmitForApprovalBtn();
			landingPage.waitForFourSeconds();
			experimentEditorPage.setVerifier((String) data.get("TeamLead"));
			landingPage.waitForThreeSeconds();
			experimentEditorPage.setComments("Please Approve");
			experimentEditorPage.setPassword(password);
			experimentEditorPage.clickConfirmBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("success page is not displayed sending the experiment to approve after rework");
			}
			

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 6, dependsOnMethods = { "TC_chemia_5_1_validate_analyst_working_on_rework" },retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_rework_teamlead_approve_experiment() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickApprovalIcon();
			landingPage.setApprovalExpSearchCode(exCode);
			landingPage.clickFirstResultApprovalExperiment();
			landingPage.clickInitiateApproval();
			experimentViewerPage.clickApproveBtn();
			landingPage.waitForFourSeconds();
			experimentViewerPage.setAimAchieved();
			experimentViewerPage.setComments("approved");
			experimentViewerPage.setPassword(password);
			landingPage.waitForTwoSeconds();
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
			sa.assertAll();
		}
	}

	@Test(priority = 7, dependsOnMethods = { "TC_chemia_5_1_validate_ard_rework_teamlead_approve_experiment" })
	public void TC_chemia_5_1_validate_ard_rework_analyst_test_accept() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			navigationToMyAtrPage();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			myAtrPage.clickFirstResultAtrLink(atrFormNum);
			myAtrPage.clickTestProcessActionIcon();
			myAtrPage.clickTestProcessAcceptOptn();
			myAtrPage.setTestProcessRemarks("Accepting the test");
			myAtrPage.clickTestProcessAcceptBtn();
			try {
				System.out.println(landingPage.getConfirmationMessage());
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed");
			}
			String status = myAtrPage.getTestStatus();
			if (!status.equalsIgnoreCase("ACCEPTED")) {
				throw new Exception("Status of the test is not changed after accepting the test");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 8, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_rework_teamlead_approve_experiment" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_highlight_the_experiment() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data1 = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data1.get("ProjectCode") + testKey);
			landingPage.clickGo();
			landingPage.waitForOneSecond();
			projectEditorPage.clickMethodDevelopmentIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickExperimentIcon();
			notebookEditorPage.setExperimentCodeSearch(exCode);
			notebookEditorPage.clickFirstResultExpCheckbox();
			notebookEditorPage.clickHighlightBtn();
			notebookEditorPage.setHighlightComments("Highlighting for future use");
			notebookEditorPage.clickHighlightSaveBtn();
			String expectedMessage = "Selected Experiment(s) has been highlighted successfully!";
			String actualMsg = landingPage.getConfirmationMessage();
			System.out.println(actualMsg);
			landingPage.clickConfirmationClose();
			if (!actualMsg.contains(expectedMessage)) {
				System.out.println("Highlight the experiment failed due to the incorrect confirmation message1");
			}
			String actualColor = notebookEditorPage.getHighlightedColor();
			if (!actualColor.equalsIgnoreCase("#FAFAD2")) {
				throw new Exception("Higlight the experiment failed due to color mismactch");
			}
			landingPage.waitForThreeSeconds();
			notebookEditorPage.clickHighlightDeleteBtn();
			notebookEditorPage.clickHighlightDeleteYesBtn();
			expectedMessage = "Experiment is removed from highlighted!!";
			actualMsg = landingPage.getConfirmationMessage();
			if (!expectedMessage.equalsIgnoreCase(actualMsg)) {
				System.out.println("Highlight the experiment failed due to the incorrect confirmation message2");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 9, dependsOnMethods = { "TC_chemia_5_1_validate_ard_rework_teamlead_approve_experiment" })
	public void TC_chemia_5_1_validate_ard_raise_unlock_request_for_verified_experiment_for_rejecting() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + testKey);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickMethodDevelopmentIcon();
			landingPage.waitForTwoSeconds();
			notebookEditorPage.clickExperimentIcon();
			notebookEditorPage.setExperimentCodeSearch(exCode);
			notebookEditorPage.clickFirstResultExpCheckbox();
			notebookEditorPage.clickExperimentViewBtn();
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForOneSecond();
			experimentViewerPage.clickRequestForUnlockButton();
			experimentViewerPage.setUnlockComments("Please unlock");
			experimentViewerPage.setPassword(password);
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickUnlockConfirmBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("success page is not displayed after requesting for unlock");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 10, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_raise_unlock_request_for_verified_experiment_for_rejecting" })
	public void TC_chemia_5_1_validate_ard_reject_unlock_request() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.clickUnlockIcon();
			landingPage.setUnlockExpSearchCode(exCode);
			landingPage.clickFirstResultUnlockExperiment();
			landingPage.clickUnlockRejectBtn();
			landingPage.waitForOneSecond();
			landingPage.setUnlockProcessComments("not required");
			landingPage.setUnlockPassword(password);
			landingPage.waitForOneSecond();
			landingPage.clickUnlockRejectSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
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

	@Test(priority = 11, dependsOnMethods = { "TC_chemia_5_1_validate_ard_rework_teamlead_approve_experiment" })
	public void TC_chemia_5_1_validate_ard_raise_unlock_request_for_verified_experiment_to_process() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + testKey);
			landingPage.clickGo();
			landingPage.waitForOneSecond();
			projectEditorPage.clickMethodDevelopmentIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickExperimentIcon();
			notebookEditorPage.setExperimentCodeSearch(exCode);
			landingPage.waitForOneSecond();
			notebookEditorPage.clickFirstResultExpCheckbox();
			notebookEditorPage.clickExperimentViewBtn();
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForOneSecond();
			experimentViewerPage.clickRequestForUnlockButton();
			experimentViewerPage.setUnlockComments("Please unlock");
			experimentViewerPage.setPassword(password);
			landingPage.waitForTwoSeconds();
			experimentViewerPage.clickUnlockConfirmBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("success page is not displayed after requesting for unlock");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 12, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_raise_unlock_request_for_verified_experiment_to_process" })
	public void TC_chemia_5_1_validate_analytical_process_unlock_request() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.clickUnlockIcon();
			landingPage.setUnlockExpSearchCode(exCode);
			landingPage.waitForOneSecond();
			landingPage.clickFirstResultUnlockExperiment();
			landingPage.clickUnlockProcessBtn();
			landingPage.waitForOneSecond();
			landingPage.setUnlockProcessComments("unlocked");
			landingPage.setUnlockPassword(password);
			landingPage.waitForTwoSeconds();
			landingPage.clickUnlockProcessSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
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

}
