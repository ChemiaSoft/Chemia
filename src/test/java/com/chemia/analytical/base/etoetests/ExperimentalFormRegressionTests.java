package com.chemia.analytical.base.etoetests;

import java.util.Map;

import org.openqa.selenium.Keys;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;

public class ExperimentalFormRegressionTests extends EBaseTest {

	Map<String, Object> data;
	private String dKey = getTodaysDateTime();
	String msg;
	String exCode = "";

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

	private void navigateToExperiment() throws Exception {
		try {
			notebookEditorPage.clickExperimentIcon();
			notebookEditorPage.setExperimentCodeSearch(exCode);
			notebookEditorPage.clickFirstResultExpCheckbox();
			notebookEditorPage.clickEditExperimentBtn();
		}catch(Exception e) {
			throw new Exception("Navigating to the  Experiment Failed");
		}
	}

	@Test(priority = -2)
	public void TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation() {
		SoftAssert sa = new SoftAssert();
		try {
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
			landingPage.waitForOneSecond();
			notebookEditorPage.setTemplate((String) data.get("Template") + testKey);
			notebookEditorPage.setTestType((String) data.get("TestType"));
			notebookEditorPage.setTestSubType((String) data.get("SubType1") + testKey);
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
	
	@Test(priority=-1,dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_sample_details() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			navigateToExperiment();
			experimentEditorPage.clickAtrAddIcon();
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickAtrFirstResultCheckbox();
			experimentEditorPage.clickAtrPopupSave();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			landingPage.waitForTwoSeconds();
			int count = experimentEditorPage.getSampleDetailsRowCount();
			experimentEditorPage.clickTestCheckbox(count);
			experimentEditorPage.clickSampleDeleteIcon();
			experimentEditorPage.clickYesBtn();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_weighing_details_manually() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickWdAddIcon();
			experimentEditorPage.clickWdEnterManuallyOptn();
			experimentEditorPage.setWdParticulars("Particular001");
			experimentEditorPage.setWdTareWeight("23");
			experimentEditorPage.setWdUom();
			experimentEditorPage.setWdGrossWeight("45");
			experimentEditorPage.setWdInstrumentId("Instrument" + Keys.ENTER);
			experimentEditorPage.setWdRemarks("Calculating");
			experimentEditorPage.clickWdSaveBtn();
			landingPage.clickConfirmationClose();
			experimentEditorPage.clickWdFirstCheckbox();
			experimentEditorPage.clickWdDeleteIcon();
			experimentEditorPage.clickYesBtn();
			experimentEditorPage.setWdDeleteRemarks("Deleting the weighing details");
			experimentEditorPage.clickDeleteSaveBtn();
			landingPage.waitForOneSecond();
			landingPage.clickConfirmationClose();

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_weighing_details_statistical_manually() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickWdAddIcon();
			experimentEditorPage.clickWdStatManuallyOptn();
			int weight = 100;
			experimentEditorPage.setWdStatManuallyTareWeight(weight);
			experimentEditorPage.setWdStatManuallyUom();
			experimentEditorPage.setWdStatManuallyParticulars("Particular01");
			for (int i = 1; i <= 2; i++) {
				experimentEditorPage.clickWdStatManuallyAddRecordIcon();
				experimentEditorPage.setWdStatManuallyAddNewRecord(i, weight + i);
			}
			experimentEditorPage.clickWdStatManuallyDeleteRecord(2);
			experimentEditorPage.setWdStatManuallyEquipmentId("Equid01" + Keys.ENTER);
			experimentEditorPage.setWdStatManuallyRemarks("Adding the statistical Manually Details");
			experimentEditorPage.clickWdStatManuallySave();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			experimentEditorPage.clickWdFirstCheckbox();
			experimentEditorPage.clickWdDeleteIcon();
			experimentEditorPage.clickYesBtn();
			experimentEditorPage.setWdDeleteRemarks("Deleting the weighing details");
			experimentEditorPage.clickDeleteSaveBtn();
			landingPage.waitForOneSecond();
			landingPage.clickConfirmationClose();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_ph_details_manually() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickPhDetailsAddIcon();
			experimentEditorPage.clickPhEnterManuallyOptn();
			experimentEditorPage.setPhParticulars("PhParticulars");
			experimentEditorPage.setPhValue("18");
			experimentEditorPage.setPhTemperature("18");
			experimentEditorPage.setPhInstrument("Instrument" + Keys.ENTER);
			experimentEditorPage.setPhRemarks("No Remarks");
			experimentEditorPage.clickPhSaveBtn();
			landingPage.clickConfirmationClose();
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickPhFirstCheckbox();
			experimentEditorPage.clickPhDeleteIcon();
			experimentEditorPage.clickYesBtn();
			experimentEditorPage.setPhDeleteRemarks("Deleting the ph details");
			experimentEditorPage.clickDeleteSaveBtn();
			landingPage.clickConfirmationClose();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_equipment_details_manually() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickEqDetailsAddIcon();
			experimentEditorPage.clickEqManualEntryCheckbox();
			experimentEditorPage.setEqEquipmentName("Centrifuse");
			experimentEditorPage.setEqEquipmentType("CentrifuseforHPLC");
			experimentEditorPage.setEqEquipmentCode("CHPLC");
			experimentEditorPage.setEqStartDate(Integer.parseInt(getTodayDateNum()));
			// experimentEditorPage.clickEqRefresh();
			// experimentEditorPage.setEqEndDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setEqRemarks("Equipment Remarks");
			experimentEditorPage.clickEqSave();
			landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			landingPage.waitForOneSecond();
			int count = experimentEditorPage.getEqRowCount();
			experimentEditorPage.clickEqDeleteIcon(count);
			experimentEditorPage.clickYesBtn();
			landingPage.waitForOneSecond();
			experimentEditorPage.setEqDeleteRemarks("Deleting the equipment details");
			experimentEditorPage.clickEqDeleteSaveBtn();
			landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			landingPage.waitForTwoSeconds();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_column_details_manually() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickClDetailsAddIcon();
			experimentEditorPage.clickClAddOptn();
			landingPage.waitForOneSecond();
			experimentEditorPage.setClColumnNum();
			experimentEditorPage.setClNumOfInjections("18");
			experimentEditorPage.setClInternalSampleNum("18");
			experimentEditorPage.setClBackPressure("18");
			experimentEditorPage.setClTheoriticalPlates("1");
			experimentEditorPage.setClTrailingFactor("18");
			experimentEditorPage.setClInstrumentType();
			landingPage.clickConfirmationClose();
			experimentEditorPage.setClInstrumentCode();
			experimentEditorPage.setClStartDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setClEndDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setClRemarks("No Remarks");
			experimentEditorPage.clickClSaveBtn();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			landingPage.waitForThreeSeconds();
			int count = experimentEditorPage.getClRowCount();
			experimentEditorPage.clickClDeleteIcon(count);
			experimentEditorPage.clickYesBtn();
			experimentEditorPage.setClDeleteRemarks("Deleting the column details");
			experimentEditorPage.clickClDeleteSaveBtn();
			landingPage.waitForOneSecond();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			landingPage.waitForHalfSecond();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	//@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_material_details_manually() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickClDetailsAddIcon();
			experimentEditorPage.clickClAddOptn();
			experimentEditorPage.setClColumnNum();
			experimentEditorPage.setClNumOfInjections("18");
			experimentEditorPage.setClInternalSampleNum("18");
			experimentEditorPage.setClBackPressure("18");
			experimentEditorPage.setClTheoriticalPlates("1");
			experimentEditorPage.setClTrailingFactor("18");
			experimentEditorPage.setClInstrumentType();
			experimentEditorPage.setClInstrumentCode();
			experimentEditorPage.setClStartDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setClEndDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setClRemarks("No Remarks");
			experimentEditorPage.clickClSaveBtn();
			landingPage.clickConfirmationClose();
			System.out.println(experimentEditorPage.getWdRowCount());
			experimentEditorPage.clickPhFirstCheckbox();
			experimentEditorPage.clickPhDeleteIcon();
			experimentEditorPage.clickYesBtn();
			experimentEditorPage.setPhDeleteRemarks("Deleting the ph details");
			experimentEditorPage.clickDeleteSaveBtn();
			landingPage.clickConfirmationClose();
			System.out.println(experimentEditorPage.getWdRowCount());
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_reference_experiment() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickReferenceExperimentAddIcon();
			experimentEditorPage.setReferenceExperimentSelectExperiment();
			experimentEditorPage.clickReferenceExperimentConfirmBtn();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickReferenceExperimentDeleteIcon();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_further_actions() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickFurtherActionsAddIcon();
			experimentEditorPage.setFurtherActions("Adding the further actions");
			experimentEditorPage.clickFurtherActionsSave();
			landingPage.waitForTwoSeconds();
			System.out.println(experimentEditorPage.getFurtherActionsCount());
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}
	
	@Test(dependsOnMethods={"TC_chemia_5_1_validate_ard_exp_further_actions"})
	public void TC_chemia_5_1_validate_ard_exp_further_actions_edit() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			int count = experimentEditorPage.getFurtherActionsCount();
			experimentEditorPage.clickFurtherActionsEditIcon(count);
			experimentEditorPage.setFurtherActions("Edited further actions");
			experimentEditorPage.clickFurtherActionsSave();
			landingPage.waitForTwoSeconds();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}
	
	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_attachment() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				landingPage.waitForTwoSeconds();
			}
			experimentEditorPage.clickExpAttachmentUploadIcon();
			experimentEditorPage.setPassword(password);
			experimentEditorPage.clickAuthenticateSubmit();
			experimentEditorPage.setExpAttachmentPath(AppConstants.NEW_ATR_ATTACHEMENT);
			experimentEditorPage.setExpAttachmentName("ATT1"+dKey);
			experimentEditorPage.setExpAttachmentDescription("DESC"+dKey);
			experimentEditorPage.clickExpAttachmentSave();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			landingPage.waitForOneSecond();
			int count = experimentEditorPage.getAttachmentRowCount();
			experimentEditorPage.clickExpAttachmentDeleteIcon(count);
			experimentEditorPage.clickYesBtn();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
//			landingPage.doPageRefresh();
		} finally {
			sa.assertAll();
		}
	}
	
	@Test(dependsOnMethods= {"TC_chemia_5_1_validate_ard_exp_form_regression_experiment_creation"})
	public void TC_chemia_5_1_validate_ard_exp_parameter() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			try {
				landingPage.clickPopupCancel2();
			}catch(Exception e) {
				
			}
			experimentEditorPage.clickExpParamAddIcon();
			landingPage.waitForOneSecond();
			int count = experimentEditorPage.getParamCount();;
			experimentEditorPage.setParameterCode(count, "Pa1");
			experimentEditorPage.setParameterName(count, "Param1");
			experimentEditorPage.setParamInputOutput(count, "INPUT");
			experimentEditorPage.setParamUserEnteredFormula(count, "USER ENTERED");
			experimentEditorPage.setParamterType2(count, "NUMERIC");
			experimentEditorPage.setParamterValue2(count, "23");
			experimentEditorPage.setParamUom(count, "mg");
			experimentEditorPage.clickParamterSaveIcon();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
			landingPage.waitForTwoSeconds();
			experimentEditorPage.clickParamterCheckbox(count);
			experimentEditorPage.clickExpParamDeleteIcon();
			System.out.println(landingPage.getConfirmationMessage());
			landingPage.clickConfirmationClose();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
//			landingPage.doPageRefresh();
		} finally {
			sa.assertAll();
		}
	}
	
	
	

}
