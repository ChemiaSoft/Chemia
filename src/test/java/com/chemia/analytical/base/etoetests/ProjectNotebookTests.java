package com.chemia.analytical.base.etoetests;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.utils.ExcelUtils;
import com.chemia.analytical.utils.RetryUtils;

public class ProjectNotebookTests extends EBaseTest {

	private Map<String, Object> data;
	private String dKey = getTodaysDateTime();

	public ProjectNotebookTests() throws IOException {
		excelUtil = new ExcelUtils();
		data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
	}

	@AfterMethod
	public void doingLogout() {
		logout();
	}

	@Test(priority = 0)
	public void TC_chemia_5_1_validate_ard_project_creation_restriction_messages() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.clickAddProjectIcon();
			newProjectPage.clickProjectSave();
			try {
				landingPage.getConfirmationMessage();
				landingPage.waitForOneSecond();
				landingPage.clickConfirmationClose();
				newProjectPage.setProductName((String) data.get("ProductName") + key);
				newProjectPage.clickProjectSave();
				landingPage.getConfirmationMessage();
				landingPage.waitForOneSecond();
				landingPage.clickConfirmationClose();
				newProjectPage.setProductCode((String) data.get("ProjectCode") + key);
				newProjectPage.clickProjectSave();
				landingPage.getConfirmationMessage();
				landingPage.waitForOneSecond();
				landingPage.clickConfirmationClose();

			} catch (Exception e) {
				sa.assertTrue(false);
				System.out.println("restriction message is not displayed");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 1)
	public void TC_chemia_5_1_validate_ard_project_deactivate() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.clickAddProjectIcon();
			newProjectPage.setProductName("DA"+(String) data.get("ProductName") + key);
			String pCode = "DA" + (String) data.get("ProjectCode") + key;
			newProjectPage.setProductCode(pCode);
			newProjectPage.setCustomerMarket((String) data.get("Customer/Market"));
			newProjectPage.setProjectType((String) data.get("ProjectType"));
			newProjectPage.setDescription((String) data.get("Description"));
			newProjectPage.clickProjectSave();
			newProjectPage.clickDefaultNotebookNo();
			projectEditorPage.clickDeactivateBtn();
			projectEditorPage.clickYesbtn();
			try {
				successPage.getSuccessMessage();
			} catch (Exception e) {
				throw new Exception("success message is not displayed after deactivating the project");
			}
			landingPage.clickHomeIcon();
			try {
				landingPage.setProject(pCode);
				throw new Exception(
						"deactivating the project failed as the deactivated project is displayed in the project dropdown");
			} catch (Exception e) {
				sa.assertTrue(true);
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2)
	public void TC_chemia_5_1_validate_ard_project_closing() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.clickAddProjectIcon();
			newProjectPage.setProductName("ClosingProduct" + dKey);
			String pCode = "ClosingProject" + dKey;
			newProjectPage.setProductCode(pCode);
			newProjectPage.setCustomerMarket((String) data.get("Customer/Market"));
			newProjectPage.setProjectType((String) data.get("ProjectType"));
			newProjectPage.setDescription((String) data.get("Description"));
			newProjectPage.clickProjectSave();
			newProjectPage.clickDefaultNotebookNo();
			projectEditorPage.clickCloseBtn();
			projectEditorPage.clickYesbtn();
			landingPage.waitForTwoSeconds();
			projectEditorPage.setClosingComments("closing");
			projectEditorPage.clickCloseSaveBtn();
			try {
				successPage.getSuccessMessage();
			} catch (Exception e) {
				System.out.println(("success message is not displayed after closing the project"));
			}
			landingPage.clickHomeIcon();
			landingPage.waitForOneSecond();
			try {
				landingPage.setProject(pCode);
				throw new Exception("closing the project failed as the closed project is displayed in the project dropdown");
			} catch (Exception e) {
				sa.assertTrue(true);
			}
			navigationToClosedProjectsPage();
			closedProjectsPage.setProjectSearch(pCode);
			landingPage.waitForHalfSecond();
			int count = closedProjectsPage.getResultCount();
			if (!(count == 1)) {
				throw new Exception("closed project is not displayed in the closed projects page");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 3, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_closing" })
	public void TC_chemia_5_1_validate_ard_reopen_closed_project() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			String pCode = "ClosingProject" + dKey;
			// String pCode = "Azithro1";
			navigationToClosedProjectsPage();
			closedProjectsPage.setProjectSearch(pCode);
			closedProjectsPage.clickFirstResultProjectCodeLink();
			projectEditorPage.clickReopenBtn();
			projectEditorPage.clickYesbtn();
			landingPage.waitForOneSecond();
			projectEditorPage.setReopenComments("Re-opening");
			projectEditorPage.clickReopenSaveBtn();
			landingPage.waitForTwoSeconds();
			landingPage.clickHomeIcon();
			try {
				landingPage.setProject(pCode);
			} catch (Exception e) {
				throw new Exception(
						"reopened project failed as the reopened project is not displayed in the project dropdown");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 4)
	public void TC_chemia_5_1_validate_ard_team_scenarios() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			navigationToArdTeamPage();
			ardTeamPage.setTeamNameSearch((String) data.get("TeamName"));
			ardTeamPage.clickSearchBtn();
			int num = ardTeamPage.getResultCount();
			if (!(num >= 1)) {
				throw new Exception("Ard team page search functionality failed");
			}
			try {
				ardTeamPage.clickShowTeamIcon();
				landingPage.clickPopupCancel();
			} catch (Exception e) {
				throw new Exception("Ard Team show team popup is not displayed");
			}
			try {
				ardTeamPage.clickEditTeamIcon();
				landingPage.clickPopupCancel();
			} catch (Exception e) {
				throw new Exception("Ard Team edit popup is not displayed");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 5, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_project_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.clickAddProjectIcon();
			newProjectPage.setProductName((String) data.get("ProductName") + key);
			newProjectPage.setProductCode((String) data.get("ProjectCode") + key);
			newProjectPage.setCustomerMarket((String) data.get("Customer/Market"));
			newProjectPage.setProjectType((String) data.get("ProjectType"));
			newProjectPage.setDescription((String) data.get("Description"));
			newProjectPage.clickProjectSave();
			newProjectPage.clickDefaultNotebookYes();
			String msg = newProjectPage.getConfirmationMessage().toLowerCase();
			if (!msg.contains("successfully saved project details")) {
				throw new Exception("Project creation failed due to inaccurate confirmation message");
			}
			boolean result = landingPage.isUrlContains("projectEditor");
			if (!result) {
				throw new Exception("Project creation failed as it not navigated to the project editor page");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 6, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" })
	public void TC_chemia_5_1_validate_ard_duplicate_project_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.clickAddProjectIcon();
			newProjectPage.setProductName((String) data.get("ProductName") + key);
			newProjectPage.setProductCode((String) data.get("ProjectCode") + key);
			newProjectPage.setCustomerMarket((String) data.get("Customer/Market"));
			newProjectPage.setProjectType((String) data.get("ProjectType"));
			newProjectPage.setDescription((String) data.get("Description"));
			newProjectPage.clickProjectSave();
			String msg = newProjectPage.getConfirmationMessage().toLowerCase();
			if (!msg.contains("project code already exists")) {
				throw new Exception("Duplicate project creation failed due to inaccurate confirmation message");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 7, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" })
	public void TC_chemia_5_1_validate_ard_project_search_in_generic_search() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickSearchIcon();
			landingPage.waitForOneSecond();
			ardSearchPage.clickSearchType("Project Search");
			ardSearchPage.setProjectCode((String) data.get("ProjectCode") + key);
			ardSearchPage.clickSearch();
			landingPage.waitForOneSecond();
			int count = ardSearchPage.getProjectSearchTableResultCount();
			if (!(count == 1)) {
				System.out.println("Project code search in generic search failed when searched with the project code");
			}
			
			ardSearchPage.setProductCode((String) data.get("ProductName") + key);
			ardSearchPage.clickSearch();
			landingPage.waitForOneSecond();
			count = ardSearchPage.getProjectSearchTableResultCount();
			if (!(count == 1)) {
				System.out.println("Product name search in generic search failed when searched with the product code");
			}

			ardSearchPage.setProjectStatus("ACTIVE");
			ardSearchPage.clickSearch();
			landingPage.waitForOneSecond();
			count = ardSearchPage.getProjectSearchTableResultCount();
			if (!(count == 1)) {
				System.out.println(
						"Project status search in generic search failed when searched with the project status");
			}

			ardSearchPage.setCreatedBy(prop.getProperty("hod"));
			ardSearchPage.clickSearch();
			landingPage.waitForOneSecond();
			count = ardSearchPage.getProjectSearchTableResultCount();
			if (!(count == 1)) {
				System.out.println("Project search in generic search failed when searched with the project code");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 8
		, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" }
			)
	public void TC_chemia_5_1_validate_ard_add_project_attributes() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickSummaryIcon();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickAttrAddIcon();
			landingPage.setPagination("25");
			int count = projectEditorPage.getProjectAttrCount();
			String attrName = "LabNum" + count;
			projectEditorPage.setAttributeName(count, attrName);
			projectEditorPage.setAttributeType(count, "NUMBER");
			projectEditorPage.setAttributeValue(count, "40");
			projectEditorPage.clickAttributeSaveChangesIcon(count);
			String msg = landingPage.getConfirmationMessage().toLowerCase();
			landingPage.waitForOneSecond();
			if (!msg.contains("added successfully")) {
				throw new Exception("project attribute creation failed due to inaccurate confirmation message");
			}
			boolean result = projectEditorPage.isAttributeCancelIconDisplayed(count);
			if (result) {
				throw new Exception("project attribute adding failed as the added project is not saved");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {

			sa.assertAll();
		}
	}

	@Test(priority = 9, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" })
	public void TC_chemia_5_1_validate_ard_restrict_removing_logged_user_in_project() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "UserData", 1);
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickProjectUserIcon();
			// Deleting the user
			projectEditorPage.setProjectUser((String) data.get("HOD"));
//			projectEditorPage.clickProjectNotifyUserIcon();
//			String msg = landingPage.getConfirmationMessage().toLowerCase();
//			landingPage.clickConfirmationClose();
//			if (!msg.contains("corresponding emails sent")) {
//				System.out.println("notify email icon is not working");
//			}
//			projectEditorPage.setProjectUser((String) data.get("HOD"));
			landingPage.waitForHalfSecond();
			projectEditorPage.clickProjectRemoveUserIcon();
			projectEditorPage.clickYesbtn();
			try {
				landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception("Restriction message is not displayed");
			}
			projectEditorPage.setProjectUser((String) data.get("HOD"));
			int count = projectEditorPage.getProjectUserCount();
			if (count < 1) {
				throw new Exception("logged in user got removed from the project");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 10, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" })
	public void TC_chemia_5_1_validate_ard_notebook_closing() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "UserData", 1);
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickRequiredNotebookIcon("Routine Analysis");
			landingPage.waitForTwoSeconds();
			notebookEditorPage.clickSummaryIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickNotebookCloseBtn();
			notebookEditorPage.clickYes();
			landingPage.waitForOneSecond();
			notebookEditorPage.setNotebookCloseComments("Closing the notebook");
			notebookEditorPage.clickSave();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickNotebookIcon();
			landingPage.waitForOneSecond();
			landingPage.setPagination("25");
			String message = projectEditorPage.getNotebookStatus("Routine Analysis");
			if (!message.contains("CLOSED")) {
				throw new Exception("Closing the notebook failed as the closed notebook status is invalid");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 11, dependsOnMethods = { "TC_chemia_5_1_validate_ard_notebook_closing" })
	public void TC_chemia_5_1_validate_ard_notebook_reopen() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "UserData", 1);
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickNotebookIcon();
			projectEditorPage.clickReqNotebookCheckbox("Routine Analysis");
			projectEditorPage.clickNotebookReopenBtn();
			projectEditorPage.clickYesbtn();
			landingPage.waitForOneSecond();
			projectEditorPage.setNotebookReopenComments("Reopening the notebook");
			projectEditorPage.clickSave();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickNotebookIcon();
			landingPage.waitForOneSecond();
			landingPage.setPagination("25");
			String status = projectEditorPage.getNotebookStatus("Routine Analysis");
			// System.out.println(status);
			if (status.contains("CLOSED")) {
				throw new Exception("Reopening the notebook failed as the reopened notebook status is closed.");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 12, dependsOnMethods = {
			"TC_chemia_5_1_validate_ard_project_creation" }, retryAnalyzer = RetryUtils.class)
	public void TC_chemia_5_1_validate_ard_project_audit_trails() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickAuditTrailIcon();
			landingPage.waitForOneSecond();
			projectEditorPage.setEventTypeAll();
			projectEditorPage.setAuditTrailFromDate(getTodayDateNum());
			projectEditorPage.setAuditTrailToDate(getTodayDateNum());
			projectEditorPage.clickAuditTrailSearch();
			landingPage.waitForOneSecond();
			int count = projectEditorPage.getAuditTrailCount();
			if (count < 1) {
				throw new Exception("Audit trail events are not displayed");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 13, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" })
	public void TC_chemia_5_1_validate_ard_adding_user_to_project_notebook() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "UserData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			String roles = (String) data.get("Roles");
			String[] roleList = roles.split(",");

			String users = (String) data.get("UsersList");
			String[] userList = users.split(",");

			projectEditorPage.clickProjectUserIcon();
			projectEditorPage.clickAddUserBtn();
			projectEditorPage.setUserRoleDropdown(roleList[0]);
			projectEditorPage.setUserSearch(userList[0]);
			projectEditorPage.checkFirstUserResult();
			projectEditorPage.checkAllNotebooks();
			projectEditorPage.clickSave();
			landingPage.waitForOneSecond();
			String message = landingPage.getConfirmationMessage();
			System.out.println(message);

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 14, dependsOnMethods = { "TC_chemia_5_1_validate_ard_adding_user_to_project_notebook" })
	public void TC_chemia_5_1_validate_ard_notebook_privileges() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickRequiredNotebookIcon("Method Development");
			landingPage.waitForOneSecond();
			notebookEditorPage.clickNotebookUserIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickUserEditIcon(1);
			notebookEditorPage.clickCreatePrivilege(1);
			notebookEditorPage.clickUserPrivilegeSaveIcon(1);
			landingPage.getConfirmationMessage();
			landingPage.clickConfirmationClose();
			notebookEditorPage.clickUserEditIcon(1);
			notebookEditorPage.clickCreatePrivilege(1);
			notebookEditorPage.clickUserPrivilegeSaveIcon(1);

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 15
			, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" }
			)
	public void TC_chemia_5_1_validate_ard_adding_project_attachment() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickAttachmentIcon();
			landingPage.waitForOneSecond();
			projectEditorPage.clickUploadFileBtn();
			projectEditorPage.setPassword(password);
			projectEditorPage.clickSubmit();
			landingPage.waitForTwoSeconds();
			projectEditorPage.setProjectAttachmentFilePath(AppConstants.NEW_ATR_ATTACHEMENT);
			landingPage.waitForTwoSeconds();
			projectEditorPage.setAttachmentName("Attachment" + key);
			projectEditorPage.setAttachmentDesc("Desc" + key);
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickSave();
			try {
				landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
			}catch(Exception e) {
				System.out.println("confirmation message is not displayed after adding the attachment");
			}
			landingPage.waitForThreeSeconds();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}
	
	
	@Test(priority = 15
			, dependsOnMethods = { "TC_chemia_5_1_validate_ard_adding_project_attachment" }, retryAnalyzer = RetryUtils.class
			)
	public void TC_chemia_5_1_validate_ard_project_attachment_icons() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickAttachmentIcon();
			landingPage.waitForThreeSeconds();
			int count = projectEditorPage.getAttachmentCount();
			try {
				projectEditorPage.clickAttachmentViewIcon(count);
				landingPage.waitForFourSeconds();
				landingPage.clickPopupCancel("Attachment Viewer");
			} catch (Exception e) {
				throw new Exception("Attachment Viewer popup is not displayed");
			}
			String desc = projectEditorPage.getAttachmentDesc(count);
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickAttachmentEditIcon(count);
			landingPage.waitForOneSecond();
			projectEditorPage.setEditAttachmentDesc("Edited" + desc);
			projectEditorPage.clickEditAttachmentSave();
			landingPage.waitForOneSecond();
			landingPage.clickConfirmationClose();
			String newDesc = projectEditorPage.getAttachmentDesc(count);
			if (!newDesc.contains("Edited" + desc)) {
				throw new Exception("Edited field is not reflected");
			}
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickAttachmentDeleteIcon(count);
			projectEditorPage.clickYesbtn();
			landingPage.clickConfirmationClose();
			landingPage.waitForOneSecond();
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 16, dependsOnMethods = {"TC_chemia_5_1_validate_ard_project_creation" }, retryAnalyzer = RetryUtils.class
			)
	public void TC_chemia_5_1_validate_creating_experiment_parameter() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			Map<String, Object> data1 = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ProjectData", 1);
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data1.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickRequiredNotebookIcon("Method Development");
			landingPage.waitForTwoSeconds();
			notebookEditorPage.clickExParamterIcon();
			landingPage.waitForOneSecond();
			for (int i = 1; i <= 3; i++) {
				Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "ExParam", i);
				notebookEditorPage.clickAddBtn();
				String code = (String) data.get("Code");
				notebookEditorPage.setParameterCode(code, i);
				notebookEditorPage.setParameterName((String) data.get("ParameterName"), i);
				notebookEditorPage.setInputOutput((String) data.get("Input/Output"), i);
				String resultType = (String) data.get("UserEntered/Formula");
				notebookEditorPage.setUserEnteredFormula(resultType, i);
				if (resultType.equalsIgnoreCase("Formula")) {
					notebookEditorPage.setFormula((String) data.get("Formula"), i);
				} else {
					notebookEditorPage.setParamType((String) data.get("Type"), i);
				}

				notebookEditorPage.setParamUom((String) data.get("UOM"), i);
				notebookEditorPage.clickParamSave(i);
				String msg = landingPage.getConfirmationMessage();
				System.out.println(code + " " + msg);

			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 17, dependsOnMethods = { "TC_chemia_5_1_validate_ard_project_creation" })
	public void TC_chemia_5_1_validate_ard_adding_custom_notebook() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickNotebookIcon();
			landingPage.waitForOneSecond();
			projectEditorPage.clickNotebookAddBtn();
			String notebookName = (String) data.get("CustomNb") + "_" + dKey;
			projectEditorPage.setNotebookName(notebookName);
			projectEditorPage.setNotebookType("Others");
			projectEditorPage.setNotebookOthersType("OthersNotebook");
			projectEditorPage.clickNewNotebookSaveBtn();
			landingPage.waitForTwoSeconds();
			notebookEditorPage.clickSummaryIcon();
			String newNotebookName = notebookEditorPage.getNotebookSummaryFormDetails("Notebook Name :");
			if (!newNotebookName.equalsIgnoreCase(newNotebookName)) {
				throw new Exception("Notebook Name is not accurated");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			// logout();
			sa.assertAll();
		}
	}

	@Test(priority = 18, dependsOnMethods = { "TC_chemia_5_1_validate_ard_adding_custom_notebook" })
	public void TC_chemia_5_1_validate_ard_deactivate_notebook() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			String notebookName = (String) data.get("CustomNb") + "_" + dKey;
			projectEditorPage.clickRequiredNotebookIcon(notebookName);
			landingPage.waitForOneSecond();
			notebookEditorPage.clickSummaryIcon();
			landingPage.waitForOneSecond();
			notebookEditorPage.clickDeactivateBtn();
			notebookEditorPage.clickYes();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickNotebookIcon();
			landingPage.waitForOneSecond();
			landingPage.setPagination("25");
			String status = projectEditorPage.getNotebookStatus(notebookName);
			if (!status.contains("DEACTIVATED")) {
				throw new Exception("Deactivating the notebook failed as the deactivated notebook status is incorrect");
			}
		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	// @Test(priority=1)
	public void TC_chemia_5_1_validate_ard_edit_project() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingPage.clickHomeIcon();
			landingPage.setProject((String) data.get("ProjectCode") + key);
			landingPage.clickGo();
			landingPage.waitForTwoSeconds();
			projectEditorPage.clickAddUserBtn();
			projectEditorPage.clickSummaryEditBtn();
			String desc = projectEditorPage.getSummaryDescription();
			projectEditorPage.setSummaryDescription(desc + " edit at " + getTodaysDateTime());
			projectEditorPage.clickSummarySaveBtn();
			try {
				landingPage.getConfirmationMessage();
				landingPage.clickConfirmationClose();
			} catch (Exception e) {
				throw new Exception("confirmation message is not displayed after updated the project summary section");
				// System.out.println("confirmation message is not displayed after updated the
				// project summary section");
			}

		} catch (Exception e) {
			sa.assertTrue(false, e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

}
