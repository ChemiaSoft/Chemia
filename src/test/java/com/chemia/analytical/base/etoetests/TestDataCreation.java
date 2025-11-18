package com.chemia.analytical.base.etoetests;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.ExcelUtils;
import com.chemia.analytical.utils.RetryUtils;

public class TestDataCreation extends EBaseTest {

	Map<String, Object> data;
	private String dKey = getTodaysDateTime();
	private String regKey;

	public TestDataCreation() throws IOException {
		excelUtil = new ExcelUtils();
		data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "MasterData", 1);
		regKey = (String) data.get("RegCycle");
	}

	@Test(priority = 0)
	public void TC_chemia_5_1_validate_ard_new_test_technique_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			navigationToTestTechniquesPage();
			testTechniquesPage.clickTestTechAdd();
			String techniqueName = (String) data.get("TestTechnique") + regKey;
			testTechniquesPage.setTechniqueName(techniqueName);
			testTechniquesPage.setTechniqueDescription("Elusive Technique");
			testTechniquesPage.clickSave();
			System.out.println(landingPage.getConfirmationMessage());
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 1)
	public void TC_chemia_5_1_validate_ard_tl_test_with_result_paramter_as_text() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			testConfigurationPage.setTechnicalCode((String) data.get("TechnicalCode"));
			testConfigurationPage.setTestType((String) data.get("TestType"));
			String testSubType = (String) data.get("SubType1") + regKey;
			testConfigurationPage.setTestSubType(testSubType);
			testConfigurationPage.setTestTechnique((String) data.get("TestTechnique") + regKey);
			testConfigurationPage.clickResultParamAddIcon();
			testConfigurationPage.setParameterName("param1");
			testConfigurationPage.setParameterResultType("TEXT");
			testConfigurationPage.clickResultParamSave();
			testConfigurationPage.clickConfirmationClose();
			testConfigurationPage.setDescription("Text type parameter description");
			testConfigurationPage.clickSave();
			System.out.println(landingPage.getConfirmationMessage());
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 2)
	public void TC_chemia_5_1_validate_ard_tl_test_with_result_paramter_as_number() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTestConfigurationPage();
			testConfigurationPage.clickAdd();
			testConfigurationPage.setTechnicalCode((String) data.get("TechnicalCode"));
			testConfigurationPage.setTestType((String) data.get("TestType"));
			String testSubType = (String) data.get("SubType2") + regKey;
			testConfigurationPage.setTestSubType(testSubType);
			testConfigurationPage.setTestTechnique((String) data.get("TestTechnique") + regKey);
			testConfigurationPage.clickResultParamAddIcon();
			testConfigurationPage.setParameterName("param1");
			testConfigurationPage.setParameterResultType("NUMBER");
			testConfigurationPage.setParameterUom((String) data.get("UOM"));
			testConfigurationPage.clickResultParamSave();
			testConfigurationPage.clickConfirmationClose();
			testConfigurationPage.setDescription("Number type parameter description");
			testConfigurationPage.clickSave();
			System.out.println(landingPage.getConfirmationMessage());
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 3)
	public void TC_chemia_5_1_validate_ard_tl_attribute_creation_text_type() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToAtrAttributesPage();
			String attrName = "labname-p" + regKey;
			atrAttributesPage.clickAtrAdd();
			atrAttributesPage.setAtrAttributeName(attrName);
			atrAttributesPage.setAtrTypeText();
			atrAttributesPage.setMaxLength("18");
			atrAttributesPage.clickSave();
			landingPage.getConfirmationMessage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 4)
	public void TC_chemia_5_1_validate_ard_tl_attribute_creation_number_type() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToAtrAttributesPage();
			String attrName = "labnumber-p" + regKey;
			atrAttributesPage.clickAtrAdd();
			atrAttributesPage.setAtrAttributeName(attrName);
			atrAttributesPage.setAtrTypeNumber();
			atrAttributesPage.setMaxLength("18");
			atrAttributesPage.clickSave();
			landingPage.getConfirmationMessage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 5)
	public void TC_chemia_5_1_validate_ard_tl_attribute_creation_date_type() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToAtrAttributesPage();
			String attrName = "date-p" + regKey;
			atrAttributesPage.clickAtrAdd();
			atrAttributesPage.setAtrAttributeName(attrName);
			atrAttributesPage.setAtrTypeDate();
			atrAttributesPage.setMaxLength("18");
			atrAttributesPage.clickSave();
			landingPage.getConfirmationMessage();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 6)
	public void TC_chemia_5_1_validate_ard_tl_new_form_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToFormTypesPage();
			String formName = (String) data.get("FormName") + regKey;
			formTypesPage.clickNewFormTypeAdd();
			formTypesPage.setNewFormTypeName(formName);
			formTypesPage.setNewFormTypeDescription("high performance chromatograhy group ");
			formTypesPage.clickNewFormTypeSave();
			try {
				formTypesPage.setFormType(formName);
			} catch (Exception e) {
				throw new Exception("new form creation failed as the created form is not displayed in the dropdown");
			}
			String[] attrAttributes = new String[] { "date-p", "labnumber-p", "labname-p" };
			for (String attribute : attrAttributes) {
				formTypesPage.clickFormAttributeAdd();
				formTypesPage.setSearchAttributePopup(attribute + regKey);
				formTypesPage.checkFirstResultAttribute();
				formTypesPage.clickAttributePopupSave();
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 7)
	public void TC_chemia_5_1_validate_analytical_template_dataitem_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToTemplateDataItemPage();
			String dataItemTypes = (String) data.get("DataItemTypes");
			String[] allTypes = dataItemTypes.split(",");

			for (String dataType : allTypes) {
				try {
					templateDataItemsPage.clickNewDataAdd();
					templateDataItemsPage.setDataItemName("DI_" + dataType + regKey);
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
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 8)
	public void TC_chemia_5_1_validate_analytical_template_sections_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToExperimentTemplateSectionsPage();
			String sections = (String) data.get("SectionsTypes");
			String[] sectionTypes = sections.split(",");
			for (String section : sectionTypes) {
				try {
					templateSectionsPage.clickNewSectionAdd();
					templateSectionsPage.setSectionName(section + regKey);
					templateSectionsPage.setUniqueIdentifier(section + regKey);
					templateSectionsPage.setSectionType(section);
					templateSectionsPage.setSectionDesc("This is seciton description");
					switch (section) {
					case "Richtext":
						templateSectionsPage.setSectionHeight("36");
						templateSectionsPage.clickNewSectionSave();
						templateSectionsPage.clickNewSectionBack();

						break;
					case "Standard Preparation":
						templateSectionsPage.setStandardPreparationHeight("36");
						templateSectionsPage.clickNewSectionSave();
						templateSectionsPage.clickNewSectionBack();
						break;
					case "Embedded":
						templateSectionsPage.setEmbeddedFile(AppConstants.EMBEBBED_EXCEL);
						landingPage.waitForTwoSeconds();
						templateSectionsPage.clickNewSectionSave();
						templateSectionsPage.clickNewSectionBack();
						break;
					case "Combined":
						String diTypes = (String) data.get("DataItemTypes");
						String[] types = diTypes.split(",");

						for (String type : types) {
							if (type.equalsIgnoreCase("Integer")) {
								templateSectionsPage.clickCombinedParamAdd();
								templateSectionsPage.clickCombinedParamDataItemDropdown();
								templateSectionsPage.setCombinedParamDataItemResult("DI_" + type + regKey);
								templateSectionsPage.clickCombinedParamSave();
								templateSectionsPage.clickNewSectionSave();

							} else {
								templateSectionsPage.setCombinedDatatableName("DataTableName" + regKey);
								templateSectionsPage.setCombinedDatatableDesc("TableDesc" + regKey);
								templateSectionsPage.clickCombinedDataTableAddBtn();
								templateSectionsPage.clickCombinedDatatableDataItemDropdown();
								templateSectionsPage.setCombinedDataTableDataItemResult("DI_" + type + regKey);
								templateSectionsPage.setCombinedDatatableRelativeWidth("40");
								templateSectionsPage.clickCombinedDatatableMandatory();
								templateSectionsPage.clickCombinedDataTableSaveBtn();
							}
						}
						templateSectionsPage.clickNewSectionSave();
						templateSectionsPage.clickNewSectionBack();
						break;
					default:
						break;
					}

				} catch (Exception e) {
					System.out.println(e.getMessage());
					templateSectionsPage.clickNewSectionCancel();
				}
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());

		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 9)
	public void TC_chemia_5_1_validate_analytical_experiment_template_creation_and_submit_for_approval() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToExperimentTemplatePage();
			experimentTemplatePage.clickAddTemplateBtn();
			experimentTemplatePage.setTemplateName((String) data.get("TemplateName") + regKey);
			experimentTemplatePage.setTemplateDesc("Template created on " + regKey);

			String sections = (String) data.get("SectionsTypes");
			String[] sectionTypes = sections.split(",");

			int i = 1;
			for (String section : sectionTypes) {
				experimentTemplatePage.clickAddSectionBtn();
				experimentTemplatePage.setSection(section + regKey, i++);
			}
			experimentTemplatePage.clickSave();
			experimentTemplatePage.clickSubmit();
			experimentTemplatePage.clickConfirmationYes();
			System.out.println(landingPage.getConfirmationMessage());
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 10, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_project_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			landingPage.clickHomeIcon();
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickAddProjectIcon();
			newProjectPage.setProductName((String) data.get("ProductName") + regKey);
			newProjectPage.setProductCode((String) data.get("ProjectCode") + regKey);
			newProjectPage.setCustomerMarket((String) data.get("Customer/Market"));
			newProjectPage.setProjectType((String) data.get("ProjectType"));
			newProjectPage.setDescription((String) data.get("Description"));
			newProjectPage.clickProjectSave();
			newProjectPage.clickDefaultNotebookYes();
			System.out.println(landingPage.getConfirmationMessage());

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			landingPage.doPageRefresh();
			sa.assertAll();
		}
	}

	@Test(priority = 11)
	public void TC_chemia_5_1_validate_analytical_adding_user_to_project_notebook() {
		SoftAssert sa = new SoftAssert();
		try {
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "UserData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + regKey);
			landingPage.clickGo();

			String roles = (String) data.get("Roles");
			String[] roleList = roles.split(",");

			String users = (String) data.get("UsersList");
			String[] userList = users.split(",");

			int i = 0, j = 0;

			while (i < userList.length) {
				projectEditorPage.clickProjectUserIcon();
				projectEditorPage.clickAddUserBtn();
				projectEditorPage.setUserRoleDropdown(roleList[i]);
				while (j < userList.length) {
					projectEditorPage.setUserSearch(userList[i]);
					try {
						projectEditorPage.checkFirstUserResult();
						projectEditorPage.checkAllNotebooks();
						projectEditorPage.clickSave();
						String message = landingPage.getConfirmationMessage();
						System.out.println(message);
					} catch (Exception e) {
						System.out.println("Entered " + userList[i] + " is not available");
						landingPage.doPageRefresh();
					}
					j++;
					break;
				}
				i++;
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());

		} finally {
			logout();
			sa.assertAll();
		}
	}

	@Test(priority = 12, dependsOnMethods = {
			"TC_chemia_5_1_validate_analytical_experiment_template_creation_and_submit_for_approval" })
	public void TC_chemia_5_1_validate_ard_experiment_template_approval() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			navigationToTemplatePendingApprovalPage();
			String templateName = (String) data.get("TemplateName") + regKey;
			templatePendingApprovalPage.setPagination("100");
			templatePendingApprovalPage.clickTemplateLink(templateName);
			templatePendingApprovalPage.clickApprove();
			templatePendingApprovalPage.setPassword(password);
			templatePendingApprovalPage.setRemarks(templateName);
			templatePendingApprovalPage.clickPopupApprove();
			System.out.println(landingPage.getConfirmationMessage());
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			logout();
			sa.assertAll();
		}
	}

}
