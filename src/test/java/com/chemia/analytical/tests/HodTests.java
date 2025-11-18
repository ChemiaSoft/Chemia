package com.chemia.analytical.tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.analytical.base.BaseTest2;

public class HodTests extends BaseTest2 {

	@Test(priority = -1)
	public void TC_chemia_5_1_validate_analytical_hod_login() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			String username = prop.getProperty("hod");
			String password = prop.getProperty("password");
			loginPage.setUserNamePasswordAndLogin(username, password);
			boolean result1;
			result1 = dashboardPage.isLogoDisplayed();
			if(!result1) {
				throw new Exception("**Login Failed**");
			}
			dashboardPage.clickAnalyticalRD();
			boolean result2 = landingPage.isLogoDisplayed();
			if(!result2) {
				throw new Exception("**Login Failed**");
			}
			
		} catch (Exception e) {
			sa.assertTrue(false);
			e.printStackTrace();
			System.out.println(e.getMessage());
		} finally {
			sa.assertAll();
		}
	}

	@Test
	public void TC_chemia_5_1_validate_analytical_hod_project_creation() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		try {
			landingPage.clickAddProjectIcon();
			boolean navNewProject = newProjectPage.isUrlContains("addNewProject");
			if (navNewProject) {
				newProjectPage.setProductName("Lupin Alpha2");
				newProjectPage.setProductCode("LuAlpha2");
				newProjectPage.setCustomerMarket("India");
				newProjectPage.setProjectType("Pharma");
				newProjectPage.setDescription("Description");
				newProjectPage.clickProjectSave();
				newProjectPage.clickDefaultNotebookYes();
				String actualMessage = newProjectPage.getConfirmationMessage();
				if (actualMessage.equalsIgnoreCase("Successfully saved project details")) {
					boolean navProjectEditor = projectEditorPage.isUrlContains("projectEditor");
					if (navProjectEditor) {
						sa.assertTrue(true);
					} else {
						System.out.println("Navigation to project editor failed");
						sa.assertTrue(false);
					}
				} else {
					sa.assertTrue(false);
					System.out.println(actualMessage);
				}
			} else {
				System.out.println("Navigation to add new project failed");
				sa.assertTrue(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			sa.assertTrue(false);

		} finally {

			sa.assertAll();
		}
	}
	
	@Test(priority=1)
	public void TC_chemia_5_1_validate_hod_adding_team_lead_to_project() {
		SoftAssert sa = new SoftAssert();
		try {
			landingPage.clickHomeIcon();
			landingPage.setProject("Nicolai");
			landingPage.clickGo();
			projectEditorPage.clickProjectUserIcon();
			projectEditorPage.clickAddUserBtn();
			projectEditorPage.setUserRoleDropdown("team");
			String user = "Preetham TL";
			projectEditorPage.setUserSearch(user);
			projectEditorPage.checkFirstUserResult();
			projectEditorPage.checkAllNotebooks();
			projectEditorPage.clickSave();
			String message = landingPage.getConfirmationMessage();
			System.out.println(message);
			String expectedMessage = "User \"Mr. "+user+"\" is added successfully!";
			if (message.contains(expectedMessage)) {
				sa.assertTrue(true);
			} else {
				sa.assertTrue(false);
			}
		} catch (Exception e) {
			projectEditorPage.clickCancel();
			sa.assertTrue(false);
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 2)
	public void TC_chemia_5_1_validate_hod_ard_team_creation() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToArdTeamPage();
			ardTeamPage.clickAddTeamIcon();
			ardTeamPage.setArdTeamLead("RC-01 ARD@TL");
			ardTeamPage.setArdHod("Mr. ARD HOD");
			ardTeamPage.setTeamName("Nicolai Team");
			ardTeamPage.setDescription("Creating new Team");
			ardTeamPage.clickSave();
			String message = landingPage.getConfirmationMessage();
			if (message.contains("success")) {
				sa.assertTrue(true);
			} else {
				sa.assertTrue(false);
			}
		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority=3)
	public void TC_chemia_5_1_validate_hod_ard_team_disable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToArdTeamPage();
			ardTeamPage.setTeamNameSearch("Nicolai");
			ardTeamPage.clickSearchBtn();
			ardTeamPage.clickEditTeamIcon();
			ardTeamPage.clickDisable();
			ardTeamPage.clickYes();
			String message = landingPage.getConfirmationMessage();
			if (message.equalsIgnoreCase("Team Nicolai Team is disabled.")) {
				ardTeamPage.clickSearchBtn();
				boolean result = ardTeamPage.isDisableIconDisplayed();
				if (result) {
					sa.assertTrue(true);
				} else {
					sa.assertTrue(false);
				}

			} else {
				sa.assertTrue(false);
			}
		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}
	
	@Test(priority=3, dependsOnMethods= {"TC_chemia_5_1_validate_hod_ard_team_disable"})
	public void TC_chemia_5_1_validate_hod_ard_team_enable() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToArdTeamPage();
			ardTeamPage.setTeamNameSearch("Nicolai");
			ardTeamPage.clickSearchBtn();
			ardTeamPage.clickDisableTeamIcon();
			String message = landingPage.getConfirmationMessage();
			if (message.equalsIgnoreCase("Team Nicolai Team is enabled.")) {
				ardTeamPage.clickSearchBtn();
				boolean result = ardTeamPage.isEditIconDisplayed();
				if (result) {
					sa.assertTrue(true);
				} else {
					sa.assertTrue(false);
				}

			} else {
				sa.assertTrue(false);
			}
		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}
	
	@Test(priority=4)
	public void TC_chemia_5_1_validate_hod_ard_team_edit() {
		SoftAssert sa = new SoftAssert();
		try {
			navigationToArdTeamPage();
			ardTeamPage.setTeamNameSearch("Nicolai");
			ardTeamPage.clickSearchBtn();
			ardTeamPage.clickEditTeamIcon();
			String newTeamName ="Nicolai Team"; 
			ardTeamPage.setTeamName(newTeamName);
			ardTeamPage.clickSave();
			String message = landingPage.getConfirmationMessage();
			if (message.equalsIgnoreCase("Team Nicolai Team has been Updated.")) {
				ardTeamPage.clickSearchBtn();
				String actualName = ardTeamPage.getTeamName();
				if (actualName.equalsIgnoreCase(newTeamName)) {
					sa.assertTrue(true);
				} else {
					sa.assertTrue(false);
				}

			} else {
				System.out.println("wrong confirmation message is displayed");
				sa.assertTrue(false);
			}
		} catch (Exception e) {
			sa.assertTrue(false);
			System.out.println(e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}
	
	

}
