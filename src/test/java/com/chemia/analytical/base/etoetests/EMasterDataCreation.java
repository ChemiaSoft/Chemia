package com.chemia.analytical.base.etoetests;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.ExcelUtils;
import com.chemia.analytical.utils.RetryUtils;

public class EMasterDataCreation extends EBaseTest {

	Map<String, Object> data;
	private String dKey = getTodaysDateTime();

	public EMasterDataCreation() throws IOException {
		excelUtil = new ExcelUtils();
		data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "MasterData", 1);
	}

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = 0)
	public void TC_chemia_5_1_validate_ard_new_test_technique_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestTechniquesPage();
			testTechniquesPage.clickTestTechAdd();
			String techniqueName = (String) data.get("TestTechnique") + key;
			testTechniquesPage.setTechniqueName(techniqueName);
			testTechniquesPage.setTechniqueDescription("Elusive Technique");
			testTechniquesPage.clickSave();
			String result = landingPage.getConfirmationMessage().toLowerCase();
			if (!result.contains("successfully")) {
				System.out.println("Confirmation message is not displayed within the specified time");
			}
			landingPage.waitForOneSecond();
			testTechniquesPage.setSearchTechnique(techniqueName);
			testTechniquesPage.clickSearch();
			landingPage.waitForOneSecond();
			String result1 = testTechniquesPage.getFirstResultTechniqueName();
			if (!result1.equalsIgnoreCase(techniqueName)) {
				throw new Exception(
						"New test technique Creation failed as the added test technique is not displayed in the result");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 1, dependsOnMethods = { "TC_chemia_5_1_validate_ard_new_test_technique_creation" })
	public void TC_chemia_5_1_validate_ard_new_test_technique_edit() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestTechniquesPage();
			String techniqueName = (String) data.get("TestTechnique") + key;
			testTechniquesPage.setSearchTechnique(techniqueName);
			testTechniquesPage.clickSearch();
			testTechniquesPage.clickFirstResultEdit();
			String result1 = "Edited Description";
			landingPage.waitForTwoSeconds();
			testTechniquesPage.setTechniqueDescription(result1);
			testTechniquesPage.clickSave();
			String result = landingPage.getConfirmationMessage().toLowerCase();
			if (!result.contains("updated successfully")) {
				System.out.println("Confirmation message is not displayed within the specified time");
			}
			System.out.println(result);
			testTechniquesPage.setSearchTechnique(techniqueName);
			landingPage.waitForOneSecond();
			testTechniquesPage.clickSearch();
			String actual = testTechniquesPage.getFirstResultDescription();
			if (!actual.equalsIgnoreCase(result1)) {
				throw new Exception(
						"Edit test technique failed as the edited description is not displayed in the result");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2, dependsOnMethods = { "TC_chemia_5_1_validate_ard_new_test_technique_creation" }
	// ,alwaysRun=true
	)
	public void TC_chemia_5_1_validate_ard_duplicate_test_technique_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestTechniquesPage();
			testTechniquesPage.clickTestTechAdd();
			String techniqueName = (String) data.get("TestTechnique") + key;
			testTechniquesPage.setTechniqueName(techniqueName);
			testTechniquesPage.setTechniqueDescription("Elusive Technique");
			testTechniquesPage.clickSave();
			String result = landingPage.getConfirmationMessage().toLowerCase();
			if (result.contains("successfully")) {
				throw new Exception(result);
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 3
			, dependsOnMethods = { "TC_chemia_5_1_validate_ard_new_test_technique_creation" }
			)
	public void TC_chemia_5_1_validate_ard_test_technique_disable() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestTechniquesPage();
			String techniqueName = (String) data.get("TestTechnique") + key;
			testTechniquesPage.setSearchTechnique(techniqueName);
			testTechniquesPage.clickSearch();
			landingPage.waitForOneSecond();
			testTechniquesPage.clickDisable();
			String result = landingPage.getConfirmationMessage().toLowerCase();
			landingPage.clickConfirmationClose();
			if (!result.contains("disabled successfully")) {
				System.out.println("Disable test technique has inaccurate confirmation message");
			}
			landingPage.waitForTwoSeconds();
			boolean result1 = testTechniquesPage.isEditIconDisplayed();
			if (result1) {
				throw new Exception("Disable Test Technique Failed, Edit button is displayed");
			}
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			try {
				testConfigurationPage.setTestTechnique(techniqueName);
				throw new Exception("Technique disable failed, technique is displayed while adding the configuration");
			} catch (Exception e) {
				sa.assertTrue(true);
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 4, dependsOnMethods = { "TC_chemia_5_1_validate_ard_new_test_technique_creation" })
	public void TC_chemia_5_1_validate_ard_test_technique_enable() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestTechniquesPage();
			String techniqueName = (String) data.get("TestTechnique") + key;
			testTechniquesPage.setSearchTechnique(techniqueName);
			testTechniquesPage.clickSearch();
			landingPage.waitForOneSecond();
			testTechniquesPage.clickEnable();
			String result = landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			if (!result.contains("Enabled successfully")) {
				System.out.println("Success message is not displayed");
			}
			landingPage.waitForTwoSeconds();
			boolean result1 = testTechniquesPage.isEditIconDisplayed();
			if (!result1) {
				throw new Exception("enabled test technique failed, Edit button is not displayed");
			}
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			landingPage.waitForTwoSeconds();
			try {
				testConfigurationPage.setTestTechnique(techniqueName);
			} catch (Exception e) {
				throw new Exception(
						"Technique enabled failed, technique is not displayed while adding the configuration");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 5)
	public void TC_chemia_5_1_validate_ard_tl_test_with_result_paramter_as_text() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			// data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "MasterData", 1);
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			testConfigurationPage.setTechnicalCode((String) data.get("TechnicalCode"));
			testConfigurationPage.setTestType((String) data.get("TestType"));
			String testSubType = (String) data.get("SubType1") + key;
			testConfigurationPage.setTestSubType(testSubType);
			testConfigurationPage.setTestTechnique((String) data.get("TestTechnique") + key);
			testConfigurationPage.clickResultParamAddIcon();
			testConfigurationPage.setParameterName("param1");
			testConfigurationPage.setParameterResultType("TEXT");
			testConfigurationPage.clickResultParamSave();
			testConfigurationPage.clickConfirmationClose();
			testConfigurationPage.setDescription("Text type parameter description");
			testConfigurationPage.clickSave();
			String result = landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			if (!result.contains("successfully")) {
				System.out.println("Confirmation message is not displayed within the specified time");
			}
			landingPage.waitForTwoSeconds();
			testConfigurationPage.setTestSearch(testSubType);
			String result2 = testConfigurationPage.getFirstResultTestSubType();
			if (!result2.equalsIgnoreCase(testSubType)) {
				throw new Exception("** New test creation failed as the newly created test is not displayed**");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 6)
	public void TC_chemia_5_1_validate_ard_tl_test_with_result_paramter_as_number() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			testConfigurationPage.setTechnicalCode((String) data.get("TechnicalCode"));
			testConfigurationPage.setTestType((String) data.get("TestType"));
			String testSubType = (String) data.get("SubType2") + key;
			testConfigurationPage.setTestSubType(testSubType);
			testConfigurationPage.setTestTechnique((String) data.get("TestTechnique") + key);
			testConfigurationPage.clickResultParamAddIcon();
			testConfigurationPage.setParameterName("param1");
			testConfigurationPage.setParameterResultType("NUMBER");
			testConfigurationPage.setParameterUom((String) data.get("UOM"));
			testConfigurationPage.clickResultParamSave();
			testConfigurationPage.clickConfirmationClose();
			testConfigurationPage.setDescription("Number type parameter description");
			testConfigurationPage.clickSave();
			String result1 = landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			if (!result1.contains("successfully")) {
				System.out.println("confirmation message is not displayed within the specified time");
			}
			landingPage.waitForTwoSeconds();
			testConfigurationPage.setTestSearch(testSubType);
			String result2 = testConfigurationPage.getFirstResultTestSubType();
			if (!result2.equalsIgnoreCase(testSubType)) {
				throw new Exception("** New test creation failed as the newly created test is not displayed**");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 7)
	public void TC_chemia_5_1_validate_ard_tl_test_with_multiple_result_paramters() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			testConfigurationPage.setTechnicalCode((String) data.get("TechnicalCode"));
			testConfigurationPage.setTestType((String) data.get("TestType"));
			String testSubType = (String) data.get("SubType3") + key;
			testConfigurationPage.setTestSubType(testSubType);
			testConfigurationPage.setTestTechnique((String) data.get("TestTechnique") + key);
			testConfigurationPage.clickResultParamAddIcon();
			testConfigurationPage.setParameterName("param1");
			testConfigurationPage.setParameterResultType("TEXT");
			testConfigurationPage.clickResultParamSave();
			testConfigurationPage.clickConfirmationClose();
			testConfigurationPage.clickResultParamAddIcon();
			testConfigurationPage.setParameterName("param2");
			testConfigurationPage.setParameterResultType("NUMBER");
			testConfigurationPage.clickResultParamSave();
			testConfigurationPage.clickConfirmationClose();
			testConfigurationPage.setDescription("multiple result parameter description");
			testConfigurationPage.clickSave();
			String result1 = landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			if (!result1.contains("successfully")) {
				System.out.println("Confirmation message is not displayed within the specified time");
			}
			landingPage.waitForTwoSeconds();
			testConfigurationPage.setTestSearch(testSubType);
			String result2 = testConfigurationPage.getFirstResultTestSubType();
			if (!result2.equalsIgnoreCase(testSubType)) {
				throw new Exception("** New test creation failed as the newly created test is not displayed**");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 8, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_tl_test_with_multiple_result_paramters" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_tl_edit_test() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestConfigurationPage();
			String testSubType = (String) data.get("SubType3") + key;
			testConfigurationPage.setTestSearch(testSubType);
			testConfigurationPage.clickActionsIcon();
			testConfigurationPage.clickFirstResultEditOptn();
			String desc = testConfigurationPage.getFirstResultDescription();
			String newDesc = "Edited " + desc;
			testConfigurationPage.setDescription(newDesc);
			testConfigurationPage.clickSave();
			String result = landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			if (!result.contains("updated successfully")) {
				System.out.println("Confirmation message is not displayed within the specified time");
			}
			testConfigurationPage.setTestSearch(testSubType);
			landingPage.waitForTwoSeconds();
			desc = testConfigurationPage.getFirstResultDescription();
			if (!newDesc.equalsIgnoreCase(desc)) {
				throw new Exception("Edit test failed as the edited field is not replicated");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 9, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_test_with_multiple_result_paramters" })
	public void TC_chemia_5_1_validate_ard_test_disable() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestConfigurationPage();
			String testSubType = (String) data.get("SubType3") + key;
			testConfigurationPage.setTestSearch(testSubType);
			testConfigurationPage.clickActionsIcon();
			testConfigurationPage.clickDisable();
			String result = landingPage.getConfirmationMessage();
			if (!result.contains("disabled")) {
				throw new Exception("Test disabled failed");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 10, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_test_with_multiple_result_paramters",
			"TC_chemia_5_1_validate_ard_test_disable" })
	public void TC_chemia_5_1_validate_ard_test_enable() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestConfigurationPage();
			String testSubType = (String) data.get("SubType3") + key;
			testConfigurationPage.setTestSearch(testSubType);
			testConfigurationPage.clickActionsIcon();
			testConfigurationPage.clickEnable();
			String result = landingPage.getConfirmationMessage();
			if (!result.contains("enabled")) {
				System.out.println("Confirmation message is not displayed within the specified time");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 11)
	public void TC_chemia_5_1_validate_ard_test_saving_without_result_parameter() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			testConfigurationPage.setTechnicalCode((String) data.get("TechnicalCode"));
			testConfigurationPage.setTestType((String) data.get("TestType"));
			String testSubType = (String) data.get("SubType4") + key;
			testConfigurationPage.setTestSubType(testSubType);
			testConfigurationPage.setTestTechnique((String) data.get("TestTechnique") + key);
			testConfigurationPage.setDescription("No result Parameters description");
			testConfigurationPage.clickSave();
			String result = landingPage.getConfirmationMessage();
			if (result.contains("successfully")) {
				System.out.println("User able to save without adding the paramter and displays the cofirmation message as"
								+ result);
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 12)
	public void TC_chemia_5_1_validate_ard_tl_attribute_creation_text_type() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToAtrAttributesPage();
			String attrName = "labname-p" + key;
			landingPage.waitForOneSecond();
			atrAttributesPage.clickAtrAdd();
			landingPage.waitForTwoSeconds();
			atrAttributesPage.setAtrAttributeName(attrName);
			atrAttributesPage.setAtrTypeText();
			atrAttributesPage.setMaxLength("18");
			atrAttributesPage.clickSave();
			String result = atrAttributesPage.getConfirmationMessage();
			// System.out.println(result);
			if (!result.contains("successfully")) {
				sa.assertTrue(false);
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 13)
	public void TC_chemia_5_1_validate_ard_tl_attribute_creation_number_type() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToAtrAttributesPage();
			String attrName = "labnumber-p" + key;
			landingPage.waitForTwoSeconds();
			atrAttributesPage.clickAtrAdd();
			landingPage.waitForTwoSeconds();
			atrAttributesPage.setAtrAttributeName(attrName);
			atrAttributesPage.setAtrTypeNumber();
			atrAttributesPage.setMaxLength("18");
			atrAttributesPage.clickSave();
			String result = atrAttributesPage.getConfirmationMessage();
			// System.out.println(result);
			if (!result.contains("successfully")) {
				sa.assertTrue(false);
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 14)
	public void TC_chemia_5_1_validate_ard_tl_attribute_creation_date_type() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToAtrAttributesPage();
			String attrName = "date-p" + key;
			landingPage.waitForTwoSeconds();
			atrAttributesPage.clickAtrAdd();
			landingPage.waitForTwoSeconds();
			atrAttributesPage.setAtrAttributeName(attrName);
			atrAttributesPage.setAtrTypeDate();
			atrAttributesPage.setMaxLength("18");
			atrAttributesPage.clickSave();
			String result = atrAttributesPage.getConfirmationMessage();
			// System.out.println(result);
			if (!result.contains("successfully")) {
				sa.assertTrue(false);
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 15, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_attribute_creation_date_type" })
	public void TC_chemia_5_1_validate_ard_attribute_edit() {

		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToAtrAttributesPage();
			String attrName = "date-p" + key;
			atrAttributesPage.setAtrAttributeSearch(attrName);
			atrAttributesPage.clickFirstResultEdit();
			String newMaxLength = "30";
			atrAttributesPage.setMaxLength(newMaxLength);
			atrAttributesPage.clickSave();
			String result1 = atrAttributesPage.getConfirmationMessage();
			if (!result1.contains("updated successfully!")) {
				throw new Exception("** atr attribute edit failed due to incorrect confirmation message**");
			}
			atrAttributesPage.setAtrAttributeSearch(attrName);
			String result2 = atrAttributesPage.getFirstResultAtrMaxLength();
			if (!result2.equalsIgnoreCase(newMaxLength)) {
				throw new Exception("**atr attribute edit failed as edited max length is not replicated**");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 16, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_attribute_creation_date_type" })
	public void TC_chemia_5_1_validate_ard_attribute_disable() {

		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToAtrAttributesPage();
			String attrName = "date-p" + key;
			atrAttributesPage.setAtrAttributeSearch(attrName);
			atrAttributesPage.clickFirstResultDisable();
			String result1 = atrAttributesPage.getConfirmationMessage();
			if (!result1.contains("is disabled")) {
				throw new Exception(
						"** atr attribute disable failed due to incorrect confirmation message or " + result1 + " **");
			}
			boolean result2 = atrAttributesPage.isEditIconDisplayed();
			if (result2) {
				throw new Exception("**atr attribute disable failed as edit button is displayed**");
			}
			navigationToFormTypesPage();
			formTypesPage.setFormTypeFirstResult();
			formTypesPage.clickFormAttributeAdd();
			formTypesPage.setSearchAttributePopup("date-p" + key);
			int count = formTypesPage.getAttributeCount();
			if (count >= 1) {
				throw new Exception(
						"**atr attribute disable failed as the disabled attribute is displayed in form creation page**");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 17, dependsOnMethods = { "TC_chemia_5_1_validate_ard_attribute_disable" })
	public void TC_chemia_5_1_validate_ard_attribute_enable() {

		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToAtrAttributesPage();
			String attrName = "date-p" + key;
			atrAttributesPage.setAtrAttributeSearch(attrName);
			atrAttributesPage.clickFirstResultEnable();
			String result1 = atrAttributesPage.getConfirmationMessage();
			if (!result1.contains("is enabled")) {
				throw new Exception(
						"** atr attribute enable failed due to incorrect confirmation message or " + result1 + " **");
			}
			boolean result2 = atrAttributesPage.isEditIconDisplayed();
			if (!result2) {
				throw new Exception("**atr attribute enable failed as edit button is not displayed**");
			}
			navigationToFormTypesPage();
			formTypesPage.setFormTypeFirstResult();
			formTypesPage.clickFormAttributeAdd();
			formTypesPage.setSearchAttributePopup("date-p" + key);
			int count = formTypesPage.getAttributeCount();
			if (count < 1) {
				throw new Exception(
						"**atr attribute enabled failed as the enabled attribute is not displayed in form creation page**");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 18)
	public void TC_chemia_5_1_validate_ard_testgroup_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestGroupPage();
			testGroupPage.clickAddTestGroupIcon();
			String testGroupName = (String) data.get("TestType") + "Group" + key;
			testGroupPage.setTestGroupName(testGroupName);
			testGroupPage.setTestGroupDescription("This description is for test group");
			testGroupPage.clickTestGroupSaveIcon();
			try {
				String result = landingPage.getConfirmationMessage();
				System.out.println(result);
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed immediately");
			}
			testGroupPage.setTestGroupSearch(testGroupName);
			testGroupPage.clickFirstResultCheckbox();
			testGroupPage.clickFirstResultAccordian();

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 19, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_tl_new_form_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToFormTypesPage();
			String formName = (String) data.get("FormName") + key;
			formTypesPage.clickNewFormTypeAdd();
			formTypesPage.setNewFormTypeName(formName);
			formTypesPage.setNewFormTypeDescription("high performance chromatograhy group ");
			formTypesPage.clickNewFormTypeSave();
			String result = landingPage.getConfirmationMessage();
			if (!result.contains("been added")) {
				System.out.println("confirmation message is not displayed within the specified time");
			}
			try {
				formTypesPage.setFormType(formName);
			} catch (Exception e) {
				throw new Exception("new form creation failed as the created form is not displayed in the dropdown");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 20
			, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_new_form_creation" }
			)
	public void TC_chemia_5_1_validate_ard_tl_form_edit() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToFormTypesPage();
			String formName = (String) data.get("FormName") + key;
			formTypesPage.setFormType(formName);
			formTypesPage.clickFormTypeConfigEdit();
			landingPage.waitForOneSecond();
			formTypesPage.checkConfigMandateBatchNumber();
			formTypesPage.clickConfigSaveButton();
			landingPage.waitForOneSecond();
			formTypesPage.clickFormAttributeAdd();
			landingPage.waitForOneSecond();
			formTypesPage.checkFirstResultAttribute();
			formTypesPage.clickAttributePopupSave();
			landingPage.waitForOneSecond();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 21, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_new_form_creation" })
	public void TC_chemia_5_1_validate_ard_tl_disable_form() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToFormTypesPage();
			String formName = (String) data.get("FormName") + key;
			formTypesPage.clickDisableEnable();
			landingPage.waitForOneSecond();
			formTypesPage.setDisableFormFilter(formName);
			formTypesPage.clickFormDisableEnable();
			formTypesPage.closePopup();
			String result = landingPage.getConfirmationMessage();
			if (!result.contains("disabled")) {
				System.out.println("Confirmation messagae is not displayed within the specified time");
			}
			landingPage.waitForOneSecond();
			navigationToMyAtrPage();
			landingPage.waitForOneSecond();
			myAtrPage.clickNewAtr();
			try {
				myAtrPage.setFormType(formName);
				throw new Exception("Form disable failed, form is displayed while creating the atr form");
			} catch (Exception e) {
				sa.assertTrue(true);
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 22, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tl_new_form_creation" })
	public void TC_chemia_5_1_validate_ard_tl_enable_form() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToFormTypesPage();
			String formName = (String) data.get("FormName") + key;
			formTypesPage.clickDisableEnable();
			landingPage.waitForOneSecond();
			formTypesPage.setDisableFormFilter(formName);
			formTypesPage.clickFormDisableEnable();
			formTypesPage.closePopup();
			String result = landingPage.getConfirmationMessage();
			if (!result.contains("enabled")) {
				System.out.println("Confirmation messagae is not displayed within the specified time");
			}
			landingPage.waitForOneSecond();
			navigationToMyAtrPage();
			landingPage.waitForOneSecond();
			myAtrPage.clickNewAtr();
			try {
				myAtrPage.setFormType(formName);
			} catch (Exception e) {
				throw new Exception("Form enabled failed, form is not displayed while creating the atr form");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 23, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_analytical_template_dataitem_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			// data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "MasterData", 1);
			navigationToTemplateDataItemPage();
			String dataItemTypes = (String) data.get("DataItemTypes");
			String[] allTypes = dataItemTypes.split(",");

			for (String dataType : allTypes) {
				try {
					templateDataItemsPage.clickNewDataAdd();
					templateDataItemsPage.setDataItemName("DI_" + dataType + key);
					templateDataItemsPage.setDataItemType(dataType);
					templateDataItemsPage.setDataItemDesc(dataType);
					templateDataItemsPage.clickNewDataItemSave();
					templateDataItemsPage.clickAddMoreDataItemsLink();
				} catch (Exception e) {
					templateDataItemsPage.clickNewDataAdd();
				}
			}
			templateDataItemsPage.clickCancelIcon();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());

		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 24)
	public void TC_chemia_5_1_validate_ard_template_richtext_section_creation() {

		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToExperimentTemplateSectionsPage();
			String sections = (String) data.get("SectionsTypes");
			String[] sectionTypes = sections.split(",");
			templateSectionsPage.clickNewSectionAdd();
			templateSectionsPage.setSectionName(sectionTypes[0] + key);
			templateSectionsPage.setUniqueIdentifier(sectionTypes[0] + key);
			templateSectionsPage.setSectionType(sectionTypes[0]);
			templateSectionsPage.setSectionDesc("This is seciton description for " + sectionTypes[0]);
			templateSectionsPage.setSectionHeight("36");
			templateSectionsPage.clickNewSectionSave();
			templateSectionsPage.clickNewSectionBack();
			templateSectionsPage.setSearchSection(sectionTypes[0] + key);
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 25)
	public void TC_chemia_5_1_validate_ard_template_standard_preparation_section_creation() {

		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToExperimentTemplateSectionsPage();
			String sections = (String) data.get("SectionsTypes");
			String[] sectionTypes = sections.split(",");
			templateSectionsPage.clickNewSectionAdd();
			templateSectionsPage.setSectionName(sectionTypes[1] + key);
			templateSectionsPage.setUniqueIdentifier(sectionTypes[1] + key);
			templateSectionsPage.setSectionType(sectionTypes[1]);
			templateSectionsPage.setSectionDesc("This is seciton description for " + sectionTypes[1]);
			templateSectionsPage.setStandardPreparationHeight("36");
			templateSectionsPage.clickNewSectionSave();
			templateSectionsPage.clickNewSectionBack();
			templateSectionsPage.setSearchSection(sectionTypes[1] + key);
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 26)
	public void TC_chemia_5_1_validate_ard_template_combined_section_creation() {

		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToExperimentTemplateSectionsPage();
			String sections = (String) data.get("SectionsTypes");
			String[] sectionTypes = sections.split(",");
			templateSectionsPage.clickNewSectionAdd();
			templateSectionsPage.setSectionName(sectionTypes[2] + key);
			templateSectionsPage.setUniqueIdentifier(sectionTypes[2] + key);
			templateSectionsPage.setSectionType(sectionTypes[2]);
			templateSectionsPage.setSectionDesc("This is seciton description for " + sectionTypes[1]);
			String diTypes = (String) data.get("DataItemTypes");
			String[] types = diTypes.split(",");

			for (String type : types) {
				if (type.equalsIgnoreCase("Integer")) {
					templateSectionsPage.clickCombinedParamAdd();
					templateSectionsPage.clickCombinedParamDataItemDropdown();
					templateSectionsPage.setCombinedParamDataItemResult("DI_" + type + key);
					templateSectionsPage.clickCombinedParamSave();
					templateSectionsPage.clickNewSectionSave();

				} else {
					templateSectionsPage.setCombinedDatatableName(key);
					templateSectionsPage.setCombinedDatatableDesc(key);
					templateSectionsPage.clickCombinedDataTableAddBtn();
					templateSectionsPage.clickCombinedDatatableDataItemDropdown();
					templateSectionsPage.setCombinedDataTableDataItemResult("DI_" + type + key);
					templateSectionsPage.setCombinedDatatableRelativeWidth("40");
					templateSectionsPage.clickCombinedDatatableMandatory();
					templateSectionsPage.clickCombinedDataTableSaveBtn();
				}
			}
			templateSectionsPage.clickNewSectionSave();
			templateSectionsPage.clickNewSectionBack();
			templateSectionsPage.setSearchSection(sectionTypes[2] + key);

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 27)
	public void TC_chemia_5_1_validate_ard_template_embedded_excel_section_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToExperimentTemplateSectionsPage();
			String sections = (String) data.get("SectionsTypes");
			String[] sectionTypes = sections.split(",");
			templateSectionsPage.clickNewSectionAdd();
			templateSectionsPage.setSectionName(sectionTypes[3] + key);
			templateSectionsPage.setUniqueIdentifier(sectionTypes[3] + key);
			templateSectionsPage.setSectionType(sectionTypes[3]);
			templateSectionsPage.setSectionDesc("This is seciton description for " + sectionTypes[3]);
			//templateSectionsPage.clickEmbeddedAddIcon();
			templateSectionsPage.setEmbeddedFile(AppConstants.EMBEBBED_EXCEL);
//			templateSectionsPage.uploadEmbeddedExcel(AppConstants.EMBEBBED_EXCEL);
			landingPage.waitForTwoSeconds();
			templateSectionsPage.clickNewSectionSave();
			templateSectionsPage.clickNewSectionBack();
			templateSectionsPage.setSearchSection(sectionTypes[3] + key);
			
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 28, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_experiment_template_creation_and_submit_for_approval() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToExperimentTemplatePage();
			experimentTemplatePage.clickAddTemplateBtn();
			experimentTemplatePage.setTemplateName((String) data.get("TemplateName") + key);
			experimentTemplatePage.setTemplateDesc("Template created on " + key);
			experimentTemplatePage.clickAddSectionBtn();
			experimentTemplatePage.setFirstSection(1);
			experimentTemplatePage.clickSave();
			experimentTemplatePage.clickSubmit();
			experimentTemplatePage.clickConfirmationYes();
			String result = landingPage.getConfirmationMessage();
			System.out.println(result);
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 29, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_experiment_template_creation_and_submit_for_approval" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_experiment_template_approval() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			navigationToTemplatePendingApprovalPage();
			String templateName = (String) data.get("TemplateName") + key;
			templatePendingApprovalPage.setPagination("100");
			templatePendingApprovalPage.clickTemplateLink(templateName);
			templatePendingApprovalPage.clickApprove();
			landingPage.waitForOneSecond();
			templatePendingApprovalPage.setPassword(password);
			templatePendingApprovalPage.setRemarks(templateName);
			templatePendingApprovalPage.clickPopupApprove();
			String result = landingPage.getConfirmationMessage();
			System.out.println(result);
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 30, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_experiment_template_creation_and_submit_for_approval" })
	public void TC_chemia_5_1_validate_ard_template_cloning() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			String templateName = (String) data.get("TemplateName") + key;
			navigationToExperimentTemplatePage();
			experimentTemplatePage.setFilterTemplateName(templateName);
			experimentTemplatePage.clickFirstResultLink();
			experimentTemplatePage.clickCloneTemplate();
			String cloneTemplateName = (String) data.get("CloneTemplate") + key;
			landingPage.waitForTwoSeconds();
			experimentTemplatePage.setCloneTemplateName(cloneTemplateName);
			experimentTemplatePage.setCloneTemplateDescription("Cloning the template from the existing template");
			experimentTemplatePage.clickClone();
			experimentTemplatePage.clickNavigateToTemplateNo();
			experimentTemplatePage.clickBack();
			experimentTemplatePage.setFilterTemplateName(cloneTemplateName);
			String result = experimentTemplatePage.getFilterTemplateFirstResultText();
			if (!result.equalsIgnoreCase(cloneTemplateName)) {
				throw new Exception("Newly cloned template failed as the template is not visible in the result");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 31, dependsOnMethods = { "TC_chemia_5_1_validate_ard_template_cloning" })
	public void TC_chemia_5_1_validate_ard_remove_cloned_template() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			String cloneTemplateName = (String) data.get("CloneTemplate") + key;
			navigationToExperimentTemplatePage();
			experimentTemplatePage.setFilterTemplateName(cloneTemplateName);
			experimentTemplatePage.clickTemplateFirstResultCheckbox();
			experimentTemplatePage.clickRemove();
			experimentTemplatePage.clickRemoveConfirmYes();
			String result = landingPage.getConfirmationMessage();
			if (!result.contains("removed successfully")) {
				throw new Exception("Removing the template failed");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 32, dependsOnMethods = { "TC_chemia_5_1_validate_ard_experiment_template_approval" })
	public void TC_chemia_5_1_validate_ard_tempate_new_version_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			String templateName = (String) data.get("TemplateName") + key;
			navigationToExperimentTemplatePage();
			experimentTemplatePage.setFilterTemplateName(templateName);
			experimentTemplatePage.clickTemplateFirstResultCheckbox();
			experimentTemplatePage.clickNewVersion();
			landingPage.isUrlContains("editExperimentTemplate");
			int totalSections = experimentTemplatePage.getSectionsCount();
			for (int i = 1; i <= totalSections; i++) {
				experimentTemplatePage.clickSectionCheckbox(i);
				experimentTemplatePage.clickSectionEdit();
				experimentTemplatePage.clickIncudeInCloningCheckbox(i);
				experimentTemplatePage.clickSectionSave();
			}
			experimentTemplatePage.clickNewVersionSave();
			String result = landingPage.getConfirmationMessage();
			if (!result.equalsIgnoreCase("New version of template created successfully!!")) {
				throw new Exception("New Version Creation failed due to inaccurate confirmation message");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 33, dependsOnMethods = { "TC_chemia_5_1_validate_ard_tempate_new_version_creation" })
	public void TC_chemia_5_1_validate_ard_tempate_check_all_versions() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			String templateName = (String) data.get("TemplateName") + key;
			navigationToExperimentTemplatePage();
			experimentTemplatePage.setHeaderTemplateName(templateName);
			experimentTemplatePage.clickDisplayAllVersions();
			experimentTemplatePage.clickGo();
			int count = experimentTemplatePage.getTemplatesCount();
			if (count < 2) {
				throw new Exception("Failed, only " + count + " version is displayed");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 34)
	public void TC_chemia_5_1_validate_ard_add_param_section() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToExperimentTemplateSectionsPage();
			templateSectionsPage.clickNewSectionAdd();
			String section = "params";
			templateSectionsPage.setSectionName(section + dKey);
			templateSectionsPage.setUniqueIdentifier(section + dKey);
			templateSectionsPage.setSectionType(section);
			templateSectionsPage.setSectionDesc("This is seciton description for" + section);
			templateSectionsPage.clickNewParamAdd();
			String dataItemType = "Integer";
			landingPage.waitForTwoSeconds();
			templateSectionsPage.setParamNewDataItemName(dataItemType + dKey);
			templateSectionsPage.setParamNewDataItemType(dataItemType);
			templateSectionsPage.clickParamNewDataItemSubmit();
			landingPage.clickPopupCancel("Add Data Item");
			landingPage.waitForThreeSeconds();
			templateSectionsPage.clickParamAddBtn();
			templateSectionsPage.clickParamDataItemDropdown();
			templateSectionsPage.clickParamDataItemDropdownResult(dataItemType + dKey);
			templateSectionsPage.clickNewSectionSave();
			try {
				landingPage.getConfirmationMessage().toLowerCase();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("added param section confirmation message");
			}
			landingPage.waitForTwoSeconds();
			templateSectionsPage.clickNewSectionBack();
			templateSectionsPage.setSearchSection(section + dKey);
			landingPage.waitForOneSecond();
			int count = templateSectionsPage.getSearchResultCount();
			if (count != 1) {
				throw new Exception("created param section is not displayed in the result");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 35, dependsOnMethods = { "TC_chemia_5_1_validate_ard_add_param_section" })
	public void TC_chemia_5_1_validate_ard_section_remove() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToExperimentTemplateSectionsPage();
			String section = "params";
			templateSectionsPage.setSearchSection(section + dKey);
			templateSectionsPage.clickFirstResultCheckbox();
			templateSectionsPage.clickSectionRemove();
			templateSectionsPage.clickYes();
			try {
				landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed after removing the param section");
			}
			templateSectionsPage.setSearchSection(section + dKey);
			landingPage.waitForTwoSeconds();
			int count = templateSectionsPage.getSearchResultCount();
			if (count == 1) {
				throw new Exception("removed param section displayed in the result");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 37, dependsOnMethods = { "TC_chemia_5_1_validate_analytical_template_dataitem_creation" })
	public void TC_chemia_5_1_validate_ard_dataitem_remove() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTemplateDataItemPage();
			String dataItemTypes = (String) data.get("DataItemTypes");
			String[] Types = dataItemTypes.split(",");
			templateDataItemsPage.setDataItemSearchFilter("DI_" + Types[0] + key);
			templateDataItemsPage.clickFirstresultCheckbox();
			templateDataItemsPage.clickRemoveBtn();
			templateDataItemsPage.clickYesBtn();
			try {
				landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed after removing the data item");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 38, dependsOnMethods = { "TC_chemia_5_1_validate_ard_testgroup_creation" })
	public void TC_chemia_5_1_validate_ard_remove_testgroup() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTestGroupPage();
			String testGroupName = (String) data.get("TestType") + "Group" + key;
			testGroupPage.setTestGroupSearch(testGroupName);
			testGroupPage.clickFirstResultCheckbox();
			testGroupPage.clickDeleteIcon();
			try {
				landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				System.out.println("confirmation message is not displayed after removing the test group");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

}
