package com.chemia.analytical.base.etoetests;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.Keys;
//import org.apache.logging.log4j.Logger;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.chemia.analytical.constants.AppConstants;
import com.chemia.analytical.factory.DriverFactory;
import com.chemia.analytical.pages.AddNewProjectPage;
import com.chemia.analytical.pages.AnalyticalSettingsPage;
import com.chemia.analytical.pages.ArdSearchPage;
import com.chemia.analytical.pages.ArdTeamPage;
import com.chemia.analytical.pages.AtrAttributesPage;
import com.chemia.analytical.pages.ClarificationRequestsPage;
import com.chemia.analytical.pages.ClosedProjectsPage;
import com.chemia.analytical.pages.CompanyPage;
import com.chemia.analytical.pages.DashboardPage;
import com.chemia.analytical.pages.ExperimentEditorPage;
import com.chemia.analytical.pages.ExperimentTemplatePage;
import com.chemia.analytical.pages.ExperimentVersionsPage;
import com.chemia.analytical.pages.ExperimentViewerPage;
import com.chemia.analytical.pages.FormTypesPage;
import com.chemia.analytical.pages.LandingDashboardPage;
import com.chemia.analytical.pages.LoginPage;
import com.chemia.analytical.pages.MyAtrPage;
import com.chemia.analytical.pages.NotebookEditorPage;
import com.chemia.analytical.pages.PendingClarificationPage;
import com.chemia.analytical.pages.ProjectEditorPage;
import com.chemia.analytical.pages.RegisterTrfFormPage;
import com.chemia.analytical.pages.SpecificationTab;
import com.chemia.analytical.pages.SuccessPage;
import com.chemia.analytical.pages.TemplateDataItemsPage;
import com.chemia.analytical.pages.TemplatePendingApprovalPage;
import com.chemia.analytical.pages.TemplateSectionsPage;
import com.chemia.analytical.pages.TestConfigurationPage;
import com.chemia.analytical.pages.TestGroupPage;
import com.chemia.analytical.pages.TestProcessPage;
import com.chemia.analytical.pages.TestTechniquesPage;
import com.chemia.analytical.utils.ExcelUtils;

public class EBaseTest {

	public WebDriver driver;
	public DriverFactory driverFactory;
	public LoginPage loginPage;
	public SuccessPage successPage;
	public CompanyPage companyPage;
	public DashboardPage dashboardPage;
	public TestGroupPage testGroupPage;
	public LandingDashboardPage landingPage;
	public AddNewProjectPage newProjectPage;
	public SpecificationTab specificationTab;
	public ProjectEditorPage projectEditorPage;
	public ClosedProjectsPage closedProjectsPage;
	public TestTechniquesPage testTechniquesPage;
	public TestConfigurationPage testConfigurationPage;
	public ExperimentTemplatePage experimentTemplatePage;
	public ExperimentVersionsPage experimentVersionsPage;
	public ClarificationRequestsPage clarificationRequestsPage;
	public TemplatePendingApprovalPage templatePendingApprovalPage;
	public PendingClarificationPage pendingClarificationPage;
	public AnalyticalSettingsPage analyticalSettingsPage;
	public TemplateDataItemsPage templateDataItemsPage;
	public ExperimentEditorPage experimentEditorPage;
	public ExperimentViewerPage experimentViewerPage;
	public TemplateSectionsPage templateSectionsPage;
	public RegisterTrfFormPage registerTrfFormPage;
	public NotebookEditorPage notebookEditorPage;
	public AtrAttributesPage atrAttributesPage;
	public TestProcessPage testProcessPage;
	public ArdSearchPage ardSearchPage;
	public FormTypesPage formTypesPage;
	public ArdTeamPage ardTeamPage;
	public MyAtrPage myAtrPage;
	public Properties prop;
	public ExcelUtils excelUtil;
	public ArrayList<String> userIds;
	public String key;
	public String testKey;
	public String password;

	@BeforeClass
	public void driverSetupAndLaunchAppication() throws Exception {
		driverFactory = new DriverFactory();
		driver = driverFactory.getDriver();
		prop = driverFactory.prop;
		loginPage = new LoginPage(driver);
		companyPage = new CompanyPage(driver);
		successPage = new SuccessPage(driver);
		testGroupPage = new TestGroupPage(driver);
		ardSearchPage = new ArdSearchPage(driver);
		dashboardPage = new DashboardPage(driver);
		landingPage = new LandingDashboardPage(driver);
		newProjectPage = new AddNewProjectPage(driver);
		specificationTab = new SpecificationTab(driver);
		projectEditorPage = new ProjectEditorPage(driver);
		testTechniquesPage = new TestTechniquesPage(driver);
		closedProjectsPage = new ClosedProjectsPage(driver);
		testConfigurationPage = new TestConfigurationPage(driver);
		experimentVersionsPage = new ExperimentVersionsPage(driver);
		clarificationRequestsPage = new ClarificationRequestsPage(driver);
		templatePendingApprovalPage = new TemplatePendingApprovalPage(driver);
		pendingClarificationPage = new PendingClarificationPage(driver);
		experimentTemplatePage = new ExperimentTemplatePage(driver);
		analyticalSettingsPage = new AnalyticalSettingsPage(driver);
		templateDataItemsPage = new TemplateDataItemsPage(driver);
		experimentEditorPage = new ExperimentEditorPage(driver);
		experimentViewerPage = new ExperimentViewerPage(driver);
		templateSectionsPage = new TemplateSectionsPage(driver);
		registerTrfFormPage = new RegisterTrfFormPage (driver);
		notebookEditorPage = new NotebookEditorPage(driver);
		atrAttributesPage = new AtrAttributesPage(driver);
		testProcessPage = new TestProcessPage(driver);
		formTypesPage = new FormTypesPage(driver);
		ardTeamPage = new ArdTeamPage(driver);
		myAtrPage = new MyAtrPage(driver);
		password = prop.getProperty("password");
		excelUtil = new ExcelUtils();
		Map<String, Object> data = excelUtil.prepareRowData(AppConstants.ARD_TEST_DATA, "MasterKey", 1);
		key = (String) data.get("Key");
		testKey = (String) data.get("RegCycle");
		// DriverFactory.directoryCleanup();
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

	public void chooseCompany() {
		try {
			boolean result = companyPage.isCompanyLogoDisplayed();
			if (!result) {
				throw new Exception("Company Page not displayed");
			}
			companyPage.setCompanyName("cpl");
			companyPage.clickNextButton();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	public void triggerLogin(String role) throws Exception {
		try {
			driver.get(driverFactory.prop.getProperty("url"));
			String username = role;
			String password = prop.getProperty("password");
			loginPage.setUserNamePasswordAndLogin(username, password);
			boolean result1;
			result1 = dashboardPage.isLogoDisplayed();
			if (!result1) {
				throw new Exception("**Login failed as the common login page is not displayed**");
			}
			dashboardPage.clickAnalyticalRD();
			// boolean result2 = landingPage.isLogoDisplayed();
			boolean result2 = true;
			try {
				result2 = landingPage.isLogoDisplayed();
			} catch (Exception e) {
				triggerLogin(role);
			} // remove this if the blank issue got resolved
			if (!result2) {
				throw new Exception("**Login failed as the department dashboard page is not displayed**");
			}

		} catch (Exception e) {
			throw new Exception(e.getMessage());

		}
	}

	public void login(String role) throws Exception {
		try {
			switch (role) {
			case "analyst1":
				triggerLogin(prop.getProperty("analyst1"));
				break;
			case "analyst2":
				triggerLogin(prop.getProperty("analyst2"));
				break;
			case "hod":
				triggerLogin(prop.getProperty("hod"));
				break;
			case "tl":
				triggerLogin(prop.getProperty("tl"));
				break;
			case "qa":
				triggerLogin(prop.getProperty("qa"));
				break;
			default:
				System.out.println("**invalid username**");
				driver.quit();
				break;

			}
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	public void logout() {
		landingPage.clickUserIcon();
		landingPage.clickLogoutButton();
	}

	public void logout2() {
		try {
			landingPage.clickUserIcon();
			landingPage.clickLogoutButton();
		} catch (Exception e) {
			driver.get(driverFactory.prop.getProperty("url"));
			landingPage.clickUserIcon();
			landingPage.clickLogoutButton();
		}
	}

//	@DataProvider(name = "Users")
//	public Object[][] newUsersData() throws IOException {
//
//		String sheetName = "LoginData";
//		Object[][] data = excelUtil.getData(AppConstants.ADD_MULTIPLE_USER, sheetName);
//		return data;
//	}

	public String getTodaysDate() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();

	}

	public String getTodayDateNum() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("d");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();

	}

	public static String getTodaysDateTime() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH:mm:ss");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();
	}

	public String dateFormatter(String date1) {

		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		try {
			LocalDate date = LocalDate.parse(date1, inputFormatter);
			String formattedDate = date.format(outputFormatter);
			return formattedDate;

		} catch (DateTimeParseException e) {
			e.printStackTrace();
			return date1;
		}

	}

	public void navigationToArdTeamPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickAtrMenu();
			landingPage.clickArdTeamOptn();
			boolean pageResult = ardTeamPage.isUrlContains("ardteam");
			if (!pageResult) {
				throw new Exception("Navigation to the ARD Team page failed");
			}
		} catch (Exception e) {
			System.out.println("Navigation to ARD Team page failed ");
		}
	}

	public void navigationToTestTechniquesPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickConfigurationMenu();
			landingPage.clickTestTechniquesOpt();
			Boolean result = testTechniquesPage.isUrlContains("testTechniqueMaster");
			if (!result) {
				throw new Exception("navigation to test techniques page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToClosedProjectsPage() throws Exception {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickProjectMenu();
			landingPage.clickClosedProjectsOptn();
			Boolean result = testTechniquesPage.isUrlContains("closedProject");
			if (!result) {
				throw new Exception("navigation to test techniques page failed");
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());

		}
	}

	public void navigationToTestConfigurationPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickConfigurationMenu();
			landingPage.clickTestConfigurationOpt();
			Boolean result = testConfigurationPage.isUrlContains("testConfiguration");
			if (!result) {
				throw new Exception("navigation to test configuration page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToTestGroupPage() throws Exception {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickConfigurationMenu();
			landingPage.clickTestGroupsOpt();
			Boolean result = landingPage.isUrlContains("testGroups");
			if (!result) {
				throw new Exception("navigation to test group page failed");
			}
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	public void navigationToAtrAttributesPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickConfigurationMenu();
			landingPage.clickAtrAttributesOpt();
			Boolean result = atrAttributesPage.isUrlContains("atrAttributes");
			if (!result) {
				throw new Exception("navigation to atr attributes page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToFormTypesPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickConfigurationMenu();
			landingPage.clickFormTypesOpt();
			Boolean result = atrAttributesPage.isUrlContains("formType");
			if (!result) {
				throw new Exception("navigation to form type page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToMyAtrPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickAtrFormMenu();
			landingPage.clickMyAtrOpt();
			Boolean result = myAtrPage.isUrlContains("myAtr");
			if (!result) {
				throw new Exception("navigation to my atr page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToPendingClarificationPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickAtrFormMenu();
			landingPage.clickPendingClarificationOptn();
			Boolean result = landingPage.isUrlContains("pendingClarification");
			if (!result) {
				throw new Exception("navigation to pending clarification page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
	
	public void navigationToClarificationRequestsPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickAtrFormMenu();
			landingPage.clickClarificationRequestsOptn();
			Boolean result = landingPage.isUrlContains("clarificationRequest");
			if (!result) {
				throw new Exception("navigation to clarification request page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToTemplateDataItemPage() {
		try {
			landingPage.clickHomeIcon();
			// Thread.sleep(1000);
			landingPage.clickHamIcon();
			landingPage.clickAdExperimentMenu();
			landingPage.clickTemplateDataItemsOpt();
			Boolean result = landingPage.isUrlContains("dataitems");
			if (!result) {
				throw new Exception("navigation to template data item page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToExperimentTemplateSectionsPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickAdExperimentMenu();
			landingPage.clickExperimentTemplateSectionsOpt();
			Boolean result = landingPage.isUrlContains("templatesection");
			if (!result) {
				throw new Exception("navigation to experiment template section page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToExperimentTemplatePage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickAdExperimentMenu();
			landingPage.clickExperimentTemplateOpt();
			Boolean result = landingPage.isUrlContains("experimentTemplate");
			if (!result) {
				throw new Exception("navigation to experiment template page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToTemplatePendingApprovalPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickAdExperimentMenu();
			landingPage.clickTemplatePendingApprovalOpt();
			Boolean result = landingPage.isUrlContains("pendingTemplateApproval");
			if (!result) {
				throw new Exception("navigation to template pending approval page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void navigationToAnalyticalSettingsPage() {
		try {
			landingPage.clickHomeIcon();
			landingPage.clickHamIcon();
			landingPage.clickConfigurationMenu();
			landingPage.clickAnalyticalSettingsOptn();
			Boolean result = landingPage.isUrlContains("ardSetting");
			if (!result) {
				throw new Exception("navigation to analytical settings page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void setPhDetailsInExperiment() throws Exception {
		try {
			experimentEditorPage.clickPhDetailsAddIcon();
			experimentEditorPage.clickPhEnterManuallyOptn();
			experimentEditorPage.setPhParticulars("PhParticulars");
			experimentEditorPage.setPhValue("34");
			experimentEditorPage.setPhTemperature("34");
			experimentEditorPage.setPhInstrument("Instrument" + Keys.ENTER);
			experimentEditorPage.setPhRemarks("No Remarks");
			experimentEditorPage.clickPhSaveBtn();
			landingPage.clickConfirmationClose();
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	public void setWeighingDetailsInExperiment() throws Exception {
		try {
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

		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	public void setStatisticalManuallyWeighingDetailsInExperiment() throws Exception {
		try {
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

		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	public void setEquipmentDetails() throws Exception {
		try {
			experimentEditorPage.clickEqDetailsAddIcon();
			experimentEditorPage.clickEqManualEntryCheckbox();
			experimentEditorPage.setEqEquipmentName(key);
			experimentEditorPage.setEqEquipmentType(key);
			experimentEditorPage.setEqEquipmentCode(key);
			experimentEditorPage.setEqStartDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.clickEqRefresh();
			experimentEditorPage.setEqEndDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setEqRemarks("Equipment Remarks");
			experimentEditorPage.clickEqSave();
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	public void setColumnDetailsInExperiment() throws Exception {
		try {
			experimentEditorPage.clickClDetailsAddIcon();
			experimentEditorPage.clickClAddOptn();
			experimentEditorPage.setClColumnNum();
			experimentEditorPage.setClNumOfInjections("1");
			experimentEditorPage.setClInternalSampleNum("1");
			experimentEditorPage.setClBackPressure("1");
			experimentEditorPage.setClTheoriticalPlates("1");
			experimentEditorPage.setClTrailingFactor("1");
			experimentEditorPage.setClInstrumentType();
			experimentEditorPage.setClInstrumentCode();
			experimentEditorPage.setClStartDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setClEndDate(Integer.parseInt(getTodayDateNum()));
			experimentEditorPage.setClRemarks("No Remarks");
			experimentEditorPage.clickClSaveBtn();
			landingPage.clickConfirmationClose();

		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	public void setMaterialDetailsInExperiment() throws Exception {
		try {
			experimentEditorPage.clickMtDetailsAddIcon();
			experimentEditorPage.clickMtDetailsAddOptn();
			experimentEditorPage.setMtBatchNo();
			experimentEditorPage.setMtQuantityRequired("1");
			experimentEditorPage.setMtUom("gm");
		}catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

}
