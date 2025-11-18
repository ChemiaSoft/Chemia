package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;

public class EStandaloneAtrTests extends EBaseTest {

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	private String atrFormNum;
	private String testNum;
	private String msg;
	private String dKey = getTodaysDateTime();
	
	
	@Test(priority = -2)
	public void TC_chemia_5_1_validate_ard_enable_publish_without_verification() {
		SoftAssert sa = new SoftAssert();
		try {
			login("qa");
			navigationToAnalyticalSettingsPage();
			boolean result = analyticalSettingsPage.isPublishWithoutVerificationSelected();
			if (!result) {
				analyticalSettingsPage.ClickPublishWithoutVerificationCheckbox();
				analyticalSettingsPage.clickSaveBtn();
				landingPage.waitForHalfSecond();
				analyticalSettingsPage.clickConfirmationYes();
				landingPage.waitForHalfSecond();
				analyticalSettingsPage.setRemarks("Switching to publish without verification");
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

	@Test(priority = -1)
	public void TC_chemia_5_1_validate_ard_new_standaloneatr_creation() {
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

			// document upload
			myAtrPage.clickUploadIcon();
			landingPage.waitForOneSecond();
			myAtrPage.setAttachmentName("SupDocs" + dKey);
			myAtrPage.setAttachmentType();
			myAtrPage.setDocumentDescription("Desc" + dKey);
			// myAtrPage.clickUploadButton();
			myAtrPage.setAtrDocument(AppConstants.NEW_ATR_ATTACHEMENT);
			myAtrPage.clickDocumentSave();
			// myAtrPage.uploadDocument(AppConstants.NEW_ATR_ATTACHEMENT);

			myAtrPage.clickAtrFormSave();
			landingPage.clickConfirmationClose();
			landingPage.waitForTwoSeconds();
			atrFormNum = myAtrPage.getAtrFormNumber("ATR Form");
			System.out.println(atrFormNum);
			myAtrPage.clickAtrFormSubmit();
			landingPage.waitForTwoSeconds();
			myAtrPage.clickAtrFormSubmit();
			myAtrPage.setPopupTeamName((String) data.get("TeamName"));
			myAtrPage.setPassword(password);
			myAtrPage.clickAtrPopupSubmit();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("Confirmation message is not displayed within the time limits");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	//@Test(priority = 1)
	public void TC_chemia_5_1_validate_analytical_new_atr_form_test_assigning() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickUnassignedIcon();
			landingPage.setUnassignedTestSearch(atrFormNum);
			landingPage.clickUnAssignedFirstResultCheckbox();
			landingPage.clickAssignBtn();
			landingPage.setArdChemist((String) data.get("Analyst1"));
			landingPage.setPassword(password);
			landingPage.clickAssignSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception("Confirmation message is not displayed after self assigning the test");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 1,dependsOnMethods= {"TC_chemia_5_1_validate_ard_new_standaloneatr_creation"})
	public void TC_chemia_5_1_validate_ard_analyst_self_assigning_and_test_submisson() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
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
				System.out.println("confirmaiton message is not displayed after self assigning");
			}
			landingPage.waitForTwoSeconds();
			landingPage.clickAssignedIcon();
			landingPage.waitForOneSecond();
			landingPage.setAssignedSearchFormNum(atrFormNum);
			landingPage.waitForHalfSecond();
			landingPage.clickAssignedFirstResultTestCheckbox();
			landingPage.clickProcessBtn();
			testProcessPage.clickGenerateBtn();
			testNum = testProcessPage.getTestNum();
			testProcessPage.setNotebookReference("NA");
			testProcessPage.clickNotebookReferenceSaveIcon();
			System.out.println(testNum);

			testProcessPage.clickComplies();
			testProcessPage.clickTestResultEditIcon();
			testProcessPage.setResultSpecification("Not more than 45");
			testProcessPage.setResultValue("46");
			testProcessPage.clickEditTestDetailSaveBtn();
			testProcessPage.setAdRemarks("Adding the remarks");
			testProcessPage.clickReportBtn();
			testProcessPage.clickUploadOptn();
			testProcessPage.setFinalReport(AppConstants.NEW_ATR_ATTACHEMENT);
			testProcessPage.clickReportSave();
			testProcessPage.clickActions();
			testProcessPage.clickSubmitOptn();
			testProcessPage.setReviewer((String) data.get("Reviewer"));
			testProcessPage.setRemarks("Please Verify");
			testProcessPage.setPassword(password);
			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception("Confirmation message is not displayed after test submission");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2,dependsOnMethods= {"TC_chemia_5_1_validate_ard_analyst_self_assigning_and_test_submisson"})
	public void TC_chemia_5_1_validate_ard_send_test_for_rework_to_second_analyst() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickVerificationRequestIcon();
			landingPage.waitForOneSecond();
			landingPage.setVerificationReqTestNum(testNum);
			landingPage.clickVerificationReqTestCheckbox();
			landingPage.clickProcessBtn();
			testProcessPage.clickReturnForRework();
			landingPage.waitForFourSeconds();
			testProcessPage.setReworkAnalyst((String) data.get("Analyst2"));
			testProcessPage.setReworkRemarks("Please rework");
			testProcessPage.setPassword(password);
			testProcessPage.clickReworkSubmit();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception("Confirmation message is not displayed after sending for rework");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 3,dependsOnMethods= {"TC_chemia_5_1_validate_ard_send_test_for_rework"})
	public void TC_chemia_5_1_validate_ard_processing_the_rework_requested_test() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst2");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
			landingPage.clickHomeIcon();
			landingPage.clickTestReworkIcon();
			landingPage.waitForOneSecond();
			landingPage.setTestReworkTestNum(testNum);
			landingPage.clickTestReworkFirstResultTestCheckbox();
			landingPage.clickTestReworkProcessBtn();
			testProcessPage.clickTestResultEditIcon();
			testProcessPage.setResultSpecification("NM34/432/2");
			testProcessPage.setResultValue("NM36/432/2");
			testProcessPage.clickEditTestDetailSaveBtn();
			testProcessPage.setAdRemarks("Ad Remarks after rework");
			testProcessPage.setResultRemarks("Result Remarks after rework");
			testProcessPage.clickActions();
			
//			testProcessPage.clickSubmitOptn();
//			landingPage.waitForTwoSeconds();
//			testProcessPage.setReviewer((String) data.get("Reviewer"));
//			testProcessPage.setRemarks("Please Verify");
//			testProcessPage.setPassword(password);
//			testProcessPage.clickSubmitBtn();
			try {
				msg = landingPage.getConfirmationMessage();
				System.out.println(msg);
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception("Confirmation message is not displayed after submitting the reworked test");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	//@Test(priority = 4, dependsOnMethods = {"TC_chemia_5_1_validate_ard_processing_the_rework_requested_test"})
	public void TC_chemia_5_1_validate_ard_verify_the_test_after_rework() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			landingPage.clickHomeIcon();
			landingPage.clickVerificationRequestIcon();
			landingPage.setVerificationReqTestNum(testNum);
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

	@Test(priority = 5,dependsOnMethods= {""})
	public void TC_chemia_5_1_validate_ard_new_atr_accept_test_result() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			navigationToMyAtrPage();
			myAtrPage.setSearchAtrFormInput(atrFormNum);
			myAtrPage.clickResultAtrLink();
			myAtrPage.clickTestProcessActionIcon();
			myAtrPage.clickTestProcessAcceptOptn();
			myAtrPage.setTestProcessRemarks("Satisfied");
			myAtrPage.clickTestProcessAcceptBtn();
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
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

}
