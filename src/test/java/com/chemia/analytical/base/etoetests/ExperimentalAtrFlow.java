package com.chemia.analytical.base.etoetests;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.ExcelUtils;
import com.chemia.analytical.utils.RetryUtils;

public class ExperimentalAtrFlow extends EBaseTest {

	private Map<String, Object> data;
	private String dKey = getTodaysDateTime();
	private String exCode;
	private String msg;
	private String atrFormNum;

	public ExperimentalAtrFlow() throws IOException {
		excelUtil = new ExcelUtils();
		data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExperimentData", 1);
	}

	@AfterMethod
	private void doingLogout() {
		logout();
	}

	@Test(priority = -1,retryAnalyzer=RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_experimental_flow_atr_creation() {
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
			myAtrPage.waitForFormWithdrawBtn();// wait added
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
			sa.assertTrue(false);
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}
	


	@Test(priority=1,dependsOnMethods= {"TC_chemia_5_1_validate_ard_experimental_flow_atr_creation"})
	public void TC_chemia_5_1_validate_ard_experimental_flow_self_assigning_from_team_queue() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
			landingPage.clickTeamQueueIcon();
			landingPage.waitForOneSecond();
			landingPage.setTeamQueueFormSearch(atrFormNum);
			landingPage.clickTeamQueueFirstResultCheckbox();
			landingPage.clickTeamQueueAcceptBtn();
			landingPage.setTeamQueuePassword(password);
			landingPage.clickTeamQueueSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmaiton message is not displayed");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
		
	}
	
	@Test(priority = 2
	,dependsOnMethods= {"TC_chemia_5_1_validate_ard_experimental_flow_self_assigning_from_team_queue"},retryAnalyzer=RetryUtils.class
			)
	public void TC_chemia_5_1_validate_ard_experimental_flow_adding_new_experiment() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + testKey);
			//landingPage.setProject("ProductCode_002");
			landingPage.clickGo();
			landingPage.waitForOneSecond();
			projectEditorPage.clickMethodDevelopmentIcon();
			landingPage.waitForTwoSeconds();
			notebookEditorPage.clickExperimentIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickAddExperimentBtn();
			notebookEditorPage.setTemplate((String) data.get("Template") + testKey);
			landingPage.waitForHalfSecond();
			notebookEditorPage.setTestType((String) data.get("TestType"));
			landingPage.waitForHalfSecond();
			notebookEditorPage.setTestSubType((String) data.get("SubType1") + testKey);
			landingPage.waitForHalfSecond();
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

	@Test(priority = 3
	, dependsOnMethods = { "TC_chemia_5_1_validate_ard_experimental_flow_adding_new_experiment" }
	)
	public void TC_chemia_5_1_validate_ard_experimental_flow_edit_the_experiment_and_add_atr_reference() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
		    landingPage.setProject((String) data.get("ProjectCode") + testKey);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickMethodDevelopmentIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickExperimentIcon();
			notebookEditorPage.setExperimentCodeSearch(exCode);
			notebookEditorPage.clickFirstResultExpCheckbox();
			notebookEditorPage.clickEditExperimentBtn();
			if (experimentEditorPage.isRestoreDisplayed()) {
				experimentEditorPage.clickYesBtn();
			}
			experimentEditorPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			// Adding Test
			experimentEditorPage.clickAtrAddIcon();
			landingPage.waitForOneSecond();
			experimentEditorPage.setAtrFormSearch(atrFormNum);
			experimentEditorPage.clickAtrFirstResultCheckbox();
			experimentEditorPage.clickAtrPopupSave();
			// Saving the experiment adding this after some time
//			experimentEditorPage.clickSaveExperimentBtn();
//			experimentEditorPage.setSaveRemarks("Saving the experiment");
//			experimentEditorPage.clickSaveRemarks();
//			try {
//				System.out.println(successPage.getSuccessMessage());
//			} catch (Exception e) {
//				throw new Exception("Success page is not displayed after saving");
//			}
//			successPage.clickEditLink();
			// Edit Test
			experimentEditorPage.clickAtrEditIcon();
			experimentEditorPage.clickResultParameterEditIcon();
			experimentEditorPage.setResultParameterEditValue("21");
			experimentEditorPage.clickResultParamterSaveBtn();
			experimentEditorPage.setAtrResultRemarks("Result Remarks");
			experimentEditorPage.setAdRemarks(("AD Remarks"));
			experimentEditorPage.setChromatographyFile(AppConstants.CHROMATOGRAPHY_FILE);
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickChromatographyDeleteIcon();
//				experimentEditorPage.clickReportBtn();
//				experimentEditorPage.clickFinalReportUploadOptn();
//				experimentEditorPage.clickFinalReportUploadBtn();
//				experimentEditorPage.uploadFile(AppConstants.NEW_ATR_ATTACHEMENT);
//				experimentEditorPage.clickFinalReportSave();
			experimentEditorPage.clickSaveBtn();
			landingPage.waitForThreeSeconds();
			experimentEditorPage.clickSubmitForVerificationCheckbox();
			experimentEditorPage.setConclusion("Adding the conclusion");
			// Submitting the experiment
			experimentEditorPage.clickSubmitForApprovalBtn();
			experimentEditorPage.clickYesBtn();
			landingPage.waitForTwoSeconds();
			experimentEditorPage.setVerifier((String) data.get("TeamLead"));
			landingPage.waitForThreeSeconds();
			experimentEditorPage.setComments("Please Approve");
			experimentEditorPage.setPassword(password);
			landingPage.waitForTwoSeconds();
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
			sa.assertAll();
		}

	}
	
	
	@Test(priority = 4
			,dependsOnMethods = { "TC_chemia_5_1_validate_ard_experimental_flow_edit_the_experiment_and_add_atr_reference" }
			)
	public void TC_chemia_5_1_validate_ard_experimental_flow_experiment_tl_add_comments_and_approve() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickApprovalIcon();
			landingPage.waitForHalfSecond();
			landingPage.setApprovalExpSearchCode(exCode);
			landingPage.clickFirstResultApprovalExperiment();
			landingPage.clickInitiateApproval();
			experimentViewerPage.waitforScrollComponent();
			landingPage.waitForTwoSeconds();
			String[] sectionList = {"Summary","Aim","Sample Details","Weighing Details","PH Details","Equipment Details","Column Details","Attachments","Experiment Parameters","Conclusion"};
			for(String section:sectionList) {
				experimentViewerPage.clickComments(section);
				landingPage.waitForOneSecond();
				experimentViewerPage.setComments("Added " +section+" comments");
				experimentViewerPage.commentsPopupAddBtn();
			}
			experimentViewerPage.clickAtrEditIcon();
			experimentViewerPage.clickTestConfirmBtn();
			experimentViewerPage.setAtrApprovalComments("Approved");
			experimentViewerPage.clickAtrDoneBtn();
			landingPage.waitForFourSeconds();
			experimentViewerPage.clickApproveBtn();
			experimentViewerPage.setAimAchieved();
			experimentViewerPage.setApprovalComments("Approved");
			experimentViewerPage.setPassword(password);
			experimentViewerPage.clickSubmitBtn();
			try {
				System.out.println(successPage.getSuccessMessage());
			} catch (Exception e) {
				throw new Exception("Success page is not displayed after submitting the experiment for approval");
			}
		} catch (Exception e) {
			sa.assertTrue(false,e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}
	
	@Test(priority = 4
			,dependsOnMethods = { "TC_chemia_5_1_validate_ard_experimental_flow_experiment_tl_add_comments_and_approve" }
			)
	public void TC_chemia_5_1_validate_ard_experimental_flow_version_comparision() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
		    landingPage.setProject((String) data.get("ProjectCode") + testKey);
			//landingPage.setProject("ProductCode_002");
			landingPage.clickGo();
			landingPage.waitForOneSecond();
			projectEditorPage.clickMethodDevelopmentIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickExperimentIcon();
			notebookEditorPage.setExperimentCodeSearch(exCode);
			notebookEditorPage.clickFirstResultExpCheckbox();
			notebookEditorPage.clickHistoryBtn();
			landingPage.waitForOneSecond();
			experimentVersionsPage.setModifiedVersion("2");
			landingPage.waitForOneSecond();
			experimentVersionsPage.setReferenceVersion("1");
			experimentVersionsPage.clickCompareBtn();
			experimentVersionsPage.scrollToSampleDetails1();
			experimentVersionsPage.scrollToSampleDetails2();
			landingPage.waitForTwoSeconds();
		} catch (Exception e) {
			sa.assertTrue(false,e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}
}
