package com.chemia.analytical.base.etoetests;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.ExcelUtils;

public class AtrPageRegressionCases extends EBaseTest {

	Map<String, Object> data;
	private String dKey = getTodaysDateTime();

	public AtrPageRegressionCases() throws IOException {
		excelUtil = new ExcelUtils();
		data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "AtrData", 1);
	}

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

	private void navigatedToPopupPage() throws InterruptedException {
		String formName = (String) data.get("FormName") + testKey;
		myAtrPage.clickNewAtr();
		myAtrPage.setFormType(formName);
		myAtrPage.clickFormTypeSubmit();
	}

	@Test(priority = 1)
	public void TC_chemia_5_1_validate_ard_atr_selected_form_displayed() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToMyAtrPage();
			String formName = (String) data.get("FormName") + testKey;
			myAtrPage.clickNewAtr();
			myAtrPage.setFormType(formName);
			myAtrPage.getFormDropdownLabel();
			String actualFormName = myAtrPage.getFormDropdownLabel();
			if (!formName.equalsIgnoreCase(actualFormName)) {
				throw new Exception("selected dropdown is not reflected to the user");
			}
			landingPage.clickPopupCancel();
		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2)
	public void TC_chemia_5_1_validate_ard_atr_selected_form_type_displayed_in_summary_section()
			throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			String formName = (String) data.get("FormName") + testKey;
			myAtrPage.clickNewAtr();
			myAtrPage.setFormType(formName);
			myAtrPage.clickFormTypeSubmit();
			String actualFormName = myAtrPage.getNewAtrPopupFormTypeLabel();
			if (!formName.equalsIgnoreCase(actualFormName)) {
				throw new Exception("selected form type is not reflected in the summary section");
			}
		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
			navigatedToPopupPage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 3)
	public void TC_chemia_5_1_validate_ard_atr_summary_section() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			String projectCode = (String) data.get("ProjectCode") + dKey;
			String productName = (String) data.get("ProductName") + dKey;
			String remarks = (String) data.get("Remarks") + dKey;
			String objective = (String) data.get("Objective") + dKey;

			myAtrPage.setProjectCode(projectCode);
			String actualProjectCode = myAtrPage.getProjectCode();
			if (!projectCode.equalsIgnoreCase(actualProjectCode)) {
				throw new Exception("entered project code is not reflected in new atr pop up form summary section");
			}

			myAtrPage.setProductName(productName);
			String actualProductName = myAtrPage.getProductName();
			if (!productName.equalsIgnoreCase(actualProductName)) {
				throw new Exception("entered product name is not reflected in new atr pop up form summary section");
			}

			myAtrPage.setFormRemarks(remarks);
			String actualRemarks = myAtrPage.getFormRemarks();
			if (!remarks.equalsIgnoreCase(actualRemarks)) {
				throw new Exception("entered remarks is not reflected in new atr pop up form summary section");
			}

			myAtrPage.setObjectives(objective);
			String actualObjective = myAtrPage.getObjectives();
			if (!objective.equalsIgnoreCase(actualObjective)) {
				throw new Exception("entered objective is not reflected in new atr pop up form summary section");
			}

		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
			navigatedToPopupPage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 4)
	public void TC_chemia_5_1_validate_ard_atr_attribute_values() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			String attrText = "Laurus";
			String wrongNumFormat = "5495dfjkbdj";
			String correctNumFormat = "13445";
			String date = getTodaysDate();
			myAtrPage.setAttributeValue("Date", date);
			landingPage.waitForTwoSeconds();
//			String actualDate = dateFormatter(myAtrPage.getAttributeValue("Date"));
//			if (!date.equalsIgnoreCase(actualDate)) {
//				throw new Exception("adding attribute values date failed as the added date value is not reflected");
//			}
			myAtrPage.setAttributeValue("Number", wrongNumFormat);
			landingPage.waitForTwoSeconds();
			String actualNum = myAtrPage.getAttributeValue("Number");
			if (actualNum.equals(wrongNumFormat)) {
				throw new Exception(
						"adding attribute values number failed as input field is accepting the alphabets characters");
			}

			myAtrPage.setAttributeValue("Number", correctNumFormat);
			landingPage.waitForTwoSeconds();
			actualNum = myAtrPage.getAttributeValue("Number");
			if (!actualNum.equalsIgnoreCase(correctNumFormat)) {
				throw new Exception("adding attribute values number failed as correct number format is not reflected");
			}

			myAtrPage.setAttributeValue("Text", attrText);
			landingPage.waitForTwoSeconds();
			String actualText = myAtrPage.getAttributeValue("Text");
			if (!actualText.equalsIgnoreCase(attrText)) {
				throw new Exception("adding attribute values number failed as correct text field is not reflected");
			}

		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
			navigatedToPopupPage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 5)
	public void TC_chemia_5_1_validate_ard_atr_new_attributes() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			String attrName = "laurus";
			String attrType = "text";
			String confirmationMsg = "added succesfully";
			myAtrPage.clickAttributeAddIcon();
			myAtrPage.clickNewAttributeSubmit();
			String msg = landingPage.getConfirmationMessage().toLowerCase();
			landingPage.clickConfirmationClose();
			if (!msg.contains("attribute name cannot be empty")) {
				System.out.println(" new attribute blank data failed due to inaccurate error message1");
			}
			myAtrPage.setNewAttributeName(attrName);
			myAtrPage.clickNewAttributeSubmit();
			msg = landingPage.getConfirmationMessage().toLowerCase();
			landingPage.clickConfirmationClose();
			if (!msg.contains("attribute value cannot be empty")) {
				System.out.println(" new attribute blank data failed due to inaccurate error message2");
			}
			myAtrPage.setNewAttributeFormType(attrType);
			myAtrPage.clickNewAttributeSubmit();
			msg = landingPage.getConfirmationMessage().toLowerCase();
			landingPage.clickConfirmationClose();
			if (!msg.contains("attribute value cannot be empty")) {
				System.out.println(" new attribute blank data failed due to inaccurate error message3");
			}
			myAtrPage.setNewAttributeValue(attrType);
			myAtrPage.clickNewAttributeSubmit();
			String actualMsg = myAtrPage.getConfirmationMessageS().toLowerCase();
			landingPage.clickConfirmationClose();
			landingPage.waitForOneSecond();
			if (!actualMsg.contains(confirmationMsg)) {
				System.out.println("adding new attribute failed due to inaccurate confirmation message");
			}
			int actualAttrCount = myAtrPage.getAttrCount();
			if (actualAttrCount != 4) {
				System.out.println("adding new attribute failed as the newly added atr is not reflected");
			}
			myAtrPage.clickAttributeDeleteIcon();
			int attrCount = myAtrPage.getAttrCount();
			if (attrCount == 4) {
				throw new Exception(" attribute deletion failed as deleted attribute is still located");
			}

		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
			navigatedToPopupPage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 6)
	public void TC_chemia_5_1_validate_ard_atr_sample_details() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			myAtrPage.clickSampleAddIcon();
			String sampleDetails = "SpleCode_" + dKey;
			String batchNum = "Bnum_" + dKey;
			landingPage.waitForOneSecond();
			myAtrPage.setSampleCode(sampleDetails);
			myAtrPage.setSampleType("raw");
			myAtrPage.setSampleBatchNumber(batchNum);
			myAtrPage.setSampleQuantity("100");
			myAtrPage.setSampleQuantityUom((String) data.get("UOM"));
			myAtrPage.clickSampleSave();
			String msg = landingPage.getConfirmationMessage();
			if (!msg.equalsIgnoreCase("No tests are associated to the selected test group/selected form type")) {
				System.out.println(" adding new sample details failed due to inaccurate error message");
			}
			landingPage.clickConfirmationClose();
			if (myAtrPage.getSampleDetailsCount() != 2) {
				throw new Exception(" adding new sample details failed as the added detials is not reflected");
			}
			myAtrPage.clickSampleDetailsCheckbox();
			myAtrPage.clickSampleDetailsDeleteIcon();
			try {
				msg = myAtrPage.getConfirmationMessageS().toLowerCase();
			} catch (Exception e) {
				System.out.println("delete confirmation message is not displayed");
			}
			if (!msg.contains("single sample cannot be deleted")) {
				System.out.println(
						"confirmation message is not displayed when trying to remove the single sample details");
			}
			landingPage.clickConfirmationClose();
			myAtrPage.clickSampleDetailsEditIcon();
			try {
				myAtrPage.clickPopupCancel("Edit Sample");
			} catch (Exception e) {
				System.out.println("Edit pop is not displayed");
			}
			try {
				int index = 1;
				String subTypes = (String) data.get("TestSubType");
				String type = subTypes.split(",")[index];
				myAtrPage.clickAddTestIcon();
				myAtrPage.setTestDetailsTestType(index, (String) data.get("TestType"));
				myAtrPage.setTestDetailsTestSubType(index, type + testKey);
				myAtrPage.setTestDetailsQuantity(index, "40");
				landingPage.waitForOneSecond();
				myAtrPage.setTestDetailsPriority(index, (String) data.get("Priority"));
				myAtrPage.setTestRemarks(index, "Test Remarks Added");
				myAtrPage.clickSaveTestIcon();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception("Adding test details failed");
			}

		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
			navigatedToPopupPage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 7)
	public void TC_chemia_5_1_validate_ard_atr_supporting_document_upload() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			myAtrPage.clickUploadIcon();
			String key = getTodaysDateTime();
			landingPage.waitForOneSecond();
			myAtrPage.setAttachmentName("AttName" + key);
			myAtrPage.setAttachmentType();
			myAtrPage.setDocumentDescription("Desc" + key);
			myAtrPage.setAtrDocument(AppConstants.NEW_ATR_ATTACHEMENT);
			//myAtrPage.uploadDocument(AppConstants.NEW_ATR_ATTACHEMENT);
			myAtrPage.clickDocumentSave();
			landingPage.waitForFiveSeconds();
			int count = myAtrPage.getAttachmentTableCount();
			if (count < 1) {
				throw new Exception("Added attachment is not displayed");
			}
			try {
				myAtrPage.clickDocumentViewIcon();
				landingPage.waitForThreeSeconds();
				myAtrPage.clickPopupCancel("File");
			} catch (Exception e) {
				System.out.println("Uploaded file is not displayed in the view mode");
			}

			try {
				myAtrPage.clickDocumentEditIcon();
				String newDesc = "newDesc";
				myAtrPage.setEditAttachmentDescription(newDesc);
				myAtrPage.clickEditAttachmentSave();
				String msg = myAtrPage.getConfirmationMessageD().toLowerCase();
				landingPage.clickConfirmationClose();
				if (!msg.contains("attachment details are updated successfully")) {
					System.out.println("edit attached document failed due to inaccurated confirmation message");
				}
				landingPage.waitForTwoSeconds();
				String actualAttachDesc = myAtrPage.getDocumentAttachDesc();

				if (!actualAttachDesc.equalsIgnoreCase(newDesc)) {
					throw new Exception(
							"edit attached document failed as the edited attachment description is not reflected");
				}
			} catch (Exception e) {
				System.out.println("Editor popup is not displayed");
			}
			myAtrPage.clickDocumentDeleteIcon();
			myAtrPage.clickDocumentRemoveYes();
			landingPage.waitForTwoSeconds();
			count = myAtrPage.getAttachmentTableCount();
			if (count > 0) {
				System.out.println("Deleted document is still displayed");
			}
			String msg = "";
			try {
				msg = landingPage.getConfirmationMessage().toLowerCase();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("Confirmation message is not displayed");
			}
			if (!msg.contains("attachment removed successfully")) {
				System.out.println("confirmation message while deleting the attachment is incorrect");
			}

		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
			navigatedToPopupPage();
		} catch (Exception e) {
			sa.assertTrue(false,e.getMessage());
			System.out.println(e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 8)
	public void TC_chemia_5_1_validate_ard_atr_footer_buttons() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			myAtrPage.clickAtrFormSave();
			try {
				String msg = landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
				if (!msg.contains("ATR Form Saved Successfully")) {
					System.out.println("Confirmation displayed is incorrect after saving the atr form");
				}
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed");
			}
			landingPage.waitForTwoSeconds();
			String status = myAtrPage.getFormStatus();
			if (!status.contains("SAVED")) {
				throw new Exception("Status of the form is not upated after saving the form");
			}
			try {
				myAtrPage.clickAtrFormLabel();
				myAtrPage.clickPopupCancel("ATR Form Label");
			} catch (Exception e) {
				System.out.println("Label poup is not displayed");
			}
			try {
				myAtrPage.clickAtrFormClone();
				myAtrPage.clickPopupCancel("Clone ATR");
			} catch (Exception e) {
				System.out.println("Clone popup is not displayed");
			}
			try {
				myAtrPage.clickAtrFormWithdraw();
				myAtrPage.clickPopupCancel("Withdraw ATR");
			} catch (Exception e) {
				System.out.println("Withdraw popup is not displayed");
			}
			try {
				myAtrPage.clickAtrFormSubmit();
				myAtrPage.clickPopupCancel("Submit Form");
			} catch (Exception e) {
				System.out.println("Submit form popup is not displayed");
			}
			
		} catch (SQLException e) {
			sa.assertTrue(false, e.getMessage());
			landingPage.doPageRefresh();
			navigatedToPopupPage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

}
