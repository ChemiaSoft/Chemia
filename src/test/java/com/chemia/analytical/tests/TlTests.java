package com.chemia.analytical.tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.base.BaseTest2;

public class TlTests extends BaseTest2 {

	@Test(priority = -1)
	public void TC_chemia_5_1_validate_analytical_teamlead_login() {
		SoftAssert sa = new SoftAssert();
		try {
			String username = prop.getProperty("tl");
			String password = prop.getProperty("password");
			loginPage.setUserNamePasswordAndLogin(username, password);
			boolean result1;
			result1 = dashboardPage.isLogoDisplayed();
			if (!result1) {
				throw new Exception("**TL Login Failed**");
			}
			dashboardPage.clickAnalyticalRD();
			boolean result2 = landingPage.isLogoDisplayed();
			if (!result2) {
				throw new Exception("**TL Login Failed**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority =0)
	public void TC_chemia_5_1_validate_analytical_teamlead_new_test_technique_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestTechniquesPage();
			testTechniquesPage.clickTestTechAdd();
			String techName = "Nicolia Technique";
			testTechniquesPage.setTechniqueName(techName);
			testTechniquesPage.setTechniqueDescription("test1");
			testTechniquesPage.clickSave();
			String result = landingPage.getConfirmationMessage();
			if (!result.equalsIgnoreCase("Test Technique Saved Successfully")) {
				throw new Exception(result);
			}
			testTechniquesPage.setSearchTechnique(techName);
			testTechniquesPage.clickSearch();
			String result1 = testTechniquesPage.getFirstResultTechniqueName();
			if (!result1.equalsIgnoreCase(techName)) {
				throw new Exception(
						"new test technique creation failed as the added test technique is not displayed in the list");
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
			sa.assertTrue(false);
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}
	
	@Test(priority = 1)
	public void TC_chemia_5_1_validate_analytical_teamlead_test_technique_disable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestTechniquesPage();
			String techniqueName = "NewTechnique" ;
			testTechniquesPage.setSearchTechnique(techniqueName);
			testTechniquesPage.clickSearch();
			testTechniquesPage.clickDisable();
			boolean result1 = testTechniquesPage.isEditIconDisplayed();
			if (result1) {
				throw new Exception("**Test Technique disable failed as the user can view the edit icon**");
			}
			String result2 =landingPage.getConfirmationMessage();
			if (!result2.equalsIgnoreCase("Test Technique Disabled successfully")) {
				throw new Exception("**Test Technique disable failed due to incorrect confirmation message**");
			}
		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority =2)
	public void TC_chemia_5_1_validate_analytical_teamlead_test_technique_enable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestTechniquesPage();
			String techniqueName = "NewTechnique" ;
			testTechniquesPage.setSearchTechnique(techniqueName);
			testTechniquesPage.clickSearch();
			testTechniquesPage.clickEnable();
			boolean result1 = testTechniquesPage.isEditIconDisplayed();
			if (!result1) {
				throw new Exception("**Test technique disable failed as edit button is not visible**");
			}
			String result2 =landingPage.getConfirmationMessage();
			if (!result2.equalsIgnoreCase("Test Technique Enabled successfully")) {
				throw new Exception("**Test technique enabled failed due to incorrect confirmation message**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}
	}

	

	// @Test(priority =3)
	public void TC_chemia_5_1_validate_analytical_teamlead_test_technique_edit() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestTechniquesPage();
			testTechniquesPage.setSearchTechnique("Nicolia Technique");
			testTechniquesPage.clickSearch();
			testTechniquesPage.clickFirstResultEdit();
			String newDescription = "EditedDescription";
			testTechniquesPage.setTechniqueDescription(newDescription);
			testTechniquesPage.clickSave();
			String result1 =landingPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("Test Technique updated successfully!")) {
				throw new Exception("**Test Technique failed due to incorrect confirmation message**");
			}
			testTechniquesPage.setSearchTechnique("Nicolia Technique");
			testTechniquesPage.clickSearch();
			String result2 = testTechniquesPage.getFirstResultDescription();
			if (!result2.equalsIgnoreCase(newDescription)) {
				throw new Exception(
						"**Test Technique failed due to edit field is not replicated with the edited data**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority = 4)
	public void TC_chemia_5_1_validate_analytical_teamlead_test_configuration_new_test_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestConfigurationPage();
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			testConfigurationPage.setTechnicalCode("hplc-p");
			testConfigurationPage.setTestType("assay-p");
			String testSubType ="gc-p";
			testConfigurationPage.setTestSubType(testSubType);
			testConfigurationPage.setTestTechnique("Nicolia Technique");
			testConfigurationPage.setResultTypeText();
			testConfigurationPage.clickResultParamAddIcon();
			testConfigurationPage.setParameterName("NicolaiP1");
			testConfigurationPage.setParameterTextResultType();
			testConfigurationPage.clickResultParamSave();
			testConfigurationPage.clickConfirmationClose();
			testConfigurationPage.setDescription("Test Description");
			testConfigurationPage.clickSave();
			String result1 =landingPage.getConfirmationMessage();
			System.out.println(result1);
			if (!result1.contains("added successfully!")) {
				throw new Exception("** new test creation failed due to incorrect confirmation message**");
			}
			testConfigurationPage.setTestSearch(testSubType);
			String result2 = testConfigurationPage.getFirstResultTestSubType();

			if (!result2.equalsIgnoreCase(testSubType)) {
				throw new Exception("** new test creation failed as the newly created test is not displayed**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=5)
	public void TC_chemia_5_1_validate_analytical_teamlead_test_configuration_test_disable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestConfigurationPage();
			String testId = "TT_Nicolai 001";
			testConfigurationPage.setTestSearch(testId);
			testConfigurationPage.clickActionsIcon();
			testConfigurationPage.clickDisable();
			String result1 =landingPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("ATR Test " + testId + " is disabled")) {
				throw new Exception("**Test disable failed due to incorrect confirmation message**");
			}

			testConfigurationPage.clickActionsIcon();
			boolean result2 = testConfigurationPage.isEditIconDisplayed();
			testConfigurationPage.clickActionsIcon();
			if (result2) {
				throw new Exception("**Test disable failed due to edit link is visible**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=6)
	public void TC_chemia_5_1_validate_analytical_teamlead_test_configuration_test_enable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestConfigurationPage();
			String testId = "TT_Nicolai 001";
			testConfigurationPage.setTestSearch(testId);
			testConfigurationPage.clickActionsIcon();
			testConfigurationPage.clickEnable();
			String result1 =landingPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("The ATR Test is enabled successfully!")) {
				throw new Exception("**Test disable failed due to incorrect confirmation message**");
			}
			testConfigurationPage.clickActionsIcon();
			boolean result2 = testConfigurationPage.isEditIconDisplayed();
			testConfigurationPage.clickActionsIcon();
			if (!result2) {
				throw new Exception("**Test enabled failed due to edit link is not visible**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=7)
	public void TC_chemia_5_1_validate_analytical_teamlead_test_configuration_test_edit() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestConfigurationPage();
			String testId = "TT_Nicolai 001";
			testConfigurationPage.setTestSearch(testId);
			testConfigurationPage.clickActionsIcon();
			testConfigurationPage.clickFirstResultEditOptn();
			String descriptionText = "Adding the test description edit";
			testConfigurationPage.setDescription(descriptionText);
			testConfigurationPage.clickSave();
			String result1 =landingPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("ATR Test " + testId + " updated successfully!")) {
				throw new Exception("**Test edit failed due to incorrect confirmation message**");
			}
			testConfigurationPage.setTestSearch(testId);
			String result2 = testConfigurationPage.getFirstResultDescription();

			if (!descriptionText.equalsIgnoreCase(result2)) {
				throw new Exception("**Test edit failed due to edited description is not replicated **");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=8)
	public void TC_chemia_5_1_validate_analytical_teamlead_atr_attribute_new_atr_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToAtrAttributesPage();
			String attrName = "BetaB1";
			atrAttributesPage.clickAtrAdd();
			atrAttributesPage.setAtrAttributeName(attrName);
			atrAttributesPage.setAtrTypeText();
			atrAttributesPage.setMaxLength("18");
			// atrAttributesPage.clickCancel();
			atrAttributesPage.clickSave();
			String result1 = atrAttributesPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("ATR Attribute " + attrName + " added successfully!")) {
				throw new Exception(
						"** new atr attribute failed due to incorrect confirmation message or " + result1 + " **");
			}
			atrAttributesPage.setAtrAttributeSearch(attrName);
			String result2 = atrAttributesPage.getFirstResultAtrAttribute();
			System.out.println(result2);
			if (!attrName.equalsIgnoreCase(result2)) {
				throw new Exception("**atr attribute failed as newly created atr attribute is not displayed**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=9)
	public void TC_chemia_5_1_validate_analytical_teamlead_atr_attribute_disable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToAtrAttributesPage();
			String attrName = "BetaB1";
			atrAttributesPage.setAtrAttributeSearch(attrName);
			atrAttributesPage.clickFirstResultDisable();
			String result1 = atrAttributesPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("ATR Attribute " + attrName + " is disabled")) {
				throw new Exception(
						"** atr attribute disable failed due to incorrect confirmation message or " + result1 + " **");
			}
			boolean result2 = atrAttributesPage.isEditIconDisplayed();
			if (result2) {
				throw new Exception("**atr attribute disable failed as edit button is displayed**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=10)
	public void TC_chemia_5_1_validate_analytical_teamlead_atr_attribute_enable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToAtrAttributesPage();
			String attrName = "BetaB1";
			atrAttributesPage.setAtrAttributeSearch(attrName);
			atrAttributesPage.clickFirstResultEnable();
			String result1 = atrAttributesPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("The ATR Attribute is enabled successfully!")) {
				throw new Exception(
						"** atr attribute enable failed due to incorrect confirmation message or " + result1 + " **");
			}
			boolean result2 = atrAttributesPage.isEditIconDisplayed();
			if (!result2) {
				throw new Exception("**atr attribute enabled failed as edit button is not displayed**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=11)
	public void TC_chemia_5_1_validate_analytical_teamlead_atr_attribute_atr_edit() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToAtrAttributesPage();
			String attrName = "BetaB1";
			atrAttributesPage.setAtrAttributeSearch(attrName);
			atrAttributesPage.clickFirstResultEdit();
			String newMaxLength = "55";
			atrAttributesPage.setMaxLength(newMaxLength);
			atrAttributesPage.clickSave();
			String result1 = atrAttributesPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("ATR Attribute " + attrName + " updated successfully!")) {
				throw new Exception("** atr attribute edit failed due to incorrect confirmation message**");
			}
			atrAttributesPage.setAtrAttributeSearch(attrName);
			String result2 = atrAttributesPage.getFirstResultAtrMaxLength();
			if (!result2.equalsIgnoreCase(newMaxLength)) {
				throw new Exception("**atr attribute edit failed as edited max length is not replicated**");
			}

		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();

		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=12)
	public void TC_chemia_5_1_validate_analytical_teamlead_form_type_new_form_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToFormTypesPage();
			String formName = "BetaB1FT"; 
			formTypesPage.clickNewFormTypeAdd();
			formTypesPage.setNewFormTypeName(formName);
			formTypesPage.setNewFormTypeDescription("ss");
			formTypesPage.clickNewFormTypeSave();
			String result1 = formTypesPage.getConfirmationMessage();
			if (!result1.equalsIgnoreCase("form "+formName+" updated successfully!")){
				throw new Exception("** new form type creation failed due to incorrect confirmation message**");
			}
			boolean result2 = formTypesPage.isFormTypeDisplayed(formName);
			if(!result2) {
				throw new Exception("** new form type creation failed as newly created form type is not displayed in the list**");
			}
		}catch(Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();
		}finally {
			sa.assertAll();
		}
	}

	@Test
	public void TC_chemia_5_1_validate_analytical_teamlead_form_type_configuration_edit() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToFormTypesPage();
			String formName = "BetaB1FT";
			formTypesPage.setFormType(formName);

			boolean result2 = formTypesPage.isFormTypeDisplayed(formName);
			if (!result2) {
				throw new Exception(
						"** new form type creation failed as newly created form type is not displayed in the list**");
			}
		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();
			landingPage.doPageRefresh();
		} finally {
			sa.assertAll();
		}
	}
}
