package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.RetryUtils;

public class EStandaloneAtrTestReqClarification extends EBaseTest {

	private String atrFormNum;
	private String testNum;
	private String dKey = getTodaysDateTime();
	private String msg;

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = -1, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_request_for_clarification_creating_standaloneatr() {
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
			
			//Upload document
			myAtrPage.clickUploadIcon();
			landingPage.waitForOneSecond();
			myAtrPage.setAttachmentName("SupDocs" + dKey);
			myAtrPage.setAttachmentType();
			myAtrPage.setDocumentDescription("Desc" + dKey);
			//myAtrPage.clickUploadButton();
			myAtrPage.setAtrDocument(AppConstants.NEW_ATR_ATTACHEMENT);
			landingPage.waitForOneSecond();
			myAtrPage.clickDocumentSave();
			landingPage.waitForOneSecond();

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

	@Test(priority = 0, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_request_for_clarification_creating_standaloneatr" })
	public void TC_chemia_5_1_validate_ard_tl_request_for_clarification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickUnassignedIcon();
			landingPage.waitForOneSecond();
			landingPage.setUnassignedTestSearch(atrFormNum);
			landingPage.waitForTwoSeconds();
			landingPage.clickUnassignedFirstResultSampleCodeLink();
			landingPage.waitForTwoSeconds();
			landingPage.clickRequestForClarificationBtn();
			landingPage.waitForTwoSeconds();
			landingPage.setReqClarificationRemarks("Please work on the report and reupload it");
			landingPage.setClarifyPassword(password);
			landingPage.clickReqClarificationSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
			} catch (Exception e) {
				System.out.println("Confirmation message is not displayed withint he time limtis");
			}
			landingPage.waitForFourSeconds();
			landingPage.clickPopupCancel("ATR Form");
			navigationToClarificationRequestsPage();
			landingPage.waitForThreeSeconds();
			clarificationRequestsPage.setSearchFormNum(atrFormNum);
			landingPage.waitForTwoSeconds();
			int count = clarificationRequestsPage.getTestCount();
			if (count != 1) {
				throw new Exception(
						"test clarification requested by team lead is not displayed in the clarification request page");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 1, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_request_for_clarification" })
	public void TC_chemia_5_1_validate_ard_analyst_send_clarified_test_to_tl() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			String analystRemarks = "Worked as per the comments";
			navigationToPendingClarificationPage();
			landingPage.waitForOneSecond();
			pendingClarificationPage.setAtrFormNumSearch(atrFormNum);
			landingPage.waitForOneSecond();
//			pendingClarificationPage.getRequestRemarks();
			pendingClarificationPage.clickClarifyTestFirstResultCheckbox();
			pendingClarificationPage.clickClarifyBtn();
			landingPage.waitForTwoSeconds();
			pendingClarificationPage.setObjectives("Edited objective at " + getTodaysDateTime());
			pendingClarificationPage.clickDocumentDeleteIcon();
			landingPage.waitForTwoSeconds();
			pendingClarificationPage.clickDocumentRemoveYes();
			try {
				landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmaition message is not displayed after deleting the report");
			}
			landingPage.waitForTwoSeconds();
			pendingClarificationPage.clickUploadIcon();
			landingPage.waitForTwoSeconds();
			pendingClarificationPage.setAttachmentName("NewSupDocs" + dKey);
			pendingClarificationPage.setAttachmentType();
			pendingClarificationPage.setDocumentDescription("NewDesc" + dKey);
			pendingClarificationPage.setAtrDocument(AppConstants.NEW_ATR_ATTACHEMENT2);
			// pendingClarificationPage.clickUploadBtn();
			// pendingClarificationPage.uploadDocument(AppConstants.NEW_ATR_ATTACHEMENT2);
			pendingClarificationPage.clickDocumentSave();
			landingPage.waitForThreeSeconds();
			pendingClarificationPage.clickPopupClarifyBtn();
			landingPage.waitForTwoSeconds();
			pendingClarificationPage.setClarificationRemarks(analystRemarks);
			pendingClarificationPage.clickClarifySubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
			} catch (Exception e) {
				System.out.println("confimation message is not displayed after sending the clarified test to tl");
			}
//			landingPage.clickPopupCancel("ATR Form");
//			navigationToClarificationRequestsPage();

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 2, dependsOnMethods = { "TC_chemia_5_1_validate_ard_analyst_send_clarified_test_to_tl" })
	public void TC_chemia_5_1_validate_ard_request_for_clarification_test_assigning() {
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
			landingPage.waitForThreeSeconds();
			landingPage.setArdChemist((String) data.get("Analyst1"));
			landingPage.waitForTwoSeconds();
			landingPage.setPassword(password);
			landingPage.waitForTwoSeconds();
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

	@Test(priority = 3, dependsOnMethods = { "TC_chemia_5_1_validate_ard_request_for_clarification_test_assigning" })
	public void TC_chemia_5_1_validate_ard_request_for_clarification_test_submission_adding_dummy_reference() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			landingPage.clickHomeIcon();
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickAssignedIcon();
			landingPage.waitForOneSecond();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForOneSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickProcessBtn();
			landingPage.clickConfirmationClose();
			landingPage.waitForThreeSeconds();
			testProcessPage.clickGenerateBtn();
			testNum = testProcessPage.getTestNum();
			testProcessPage.setNotebookReference("NA");
			testProcessPage.clickNotebookReferenceSaveIcon();
			landingPage.waitForTwoSeconds();
//			landingPage.clickInProgressIcon();
//			landingPage.setInProgressSearchInput(atrFormNum);
//			landingPage.clickInprogessFirstResultCheckbox();
//			landingPage.clickProcessBtn();
			// remove upper part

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
			landingPage.waitForTwoSeconds();
			testProcessPage.clickActions();
			testProcessPage.clickSubmitOptn();
			landingPage.waitForFourSeconds();
			testProcessPage.setReviewer((String) data.get("Reviewer"));
			testProcessPage.setRemarks("Please Verify");
			testProcessPage.setPassword(password);
			landingPage.waitForTwoSeconds();
			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed after test submission");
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
			"TC_chemia_5_1_validate_ard_request_for_clarification_test_submission_adding_dummy_reference" })
	public void TC_chemia_5_1_validate_ard_request_for_clarification_test_verify() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.waitForOneSecond();
			landingPage.clickVerificationRequestIcon();
			landingPage.waitForOneSecond();
			landingPage.setVerificationReqTestNum(testNum);
			landingPage.waitForOneSecond();
			landingPage.clickVerificationReqTestCheckbox();
			landingPage.clickProcessBtn();
			landingPage.waitForThreeSeconds();
			testProcessPage.clickVerifyBtn();
			landingPage.waitForThreeSeconds();
			testProcessPage.setRemarks("Verified");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				System.out.println(msg);
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
			testProcessPage.getTestStatus();

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 5, dependsOnMethods = { "TC_chemia_5_1_validate_ard_request_for_clarification_test_verify" })
	public void TC_chemia_5_1_validate_ard_request_for_clarification_test_report() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			navigationToMyAtrPage();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			landingPage.waitForHalfSecond();
			String status = myAtrPage.getFirstResultAtrStatus();
			if (!status.equalsIgnoreCase("Verified")) {
				throw new Exception("Status of the is not changed to verfied");
			}
			myAtrPage.clickResultAtrLink();
			landingPage.waitForThreeSeconds();
			myAtrPage.clickTestProcessActionIcon();
			try {
				myAtrPage.clickViewTestReportOptn();
				landingPage.waitForFiveSeconds();
				landingPage.waitForThreeSeconds();
				landingPage.clickPopupCancel("File");
			} catch (Exception e) {
				throw new Exception("Test Report is not displayed");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

}
