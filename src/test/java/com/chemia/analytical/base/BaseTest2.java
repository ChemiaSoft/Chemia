package com.chemia.analytical.base;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Properties;

//import org.apache.logging.log4j.Logger;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.chemia.analytical.factory.DriverFactory;
import com.chemia.analytical.pages.AddNewProjectPage;
import com.chemia.analytical.pages.ArdTeamPage;
import com.chemia.analytical.pages.AtrAttributesPage;
import com.chemia.analytical.pages.DashboardPage;
import com.chemia.analytical.pages.FormTypesPage;
import com.chemia.analytical.pages.LandingDashboardPage;
import com.chemia.analytical.pages.LoginPage;
import com.chemia.analytical.pages.MyAtrPage;
import com.chemia.analytical.pages.ProjectEditorPage;
import com.chemia.analytical.pages.TestConfigurationPage;
import com.chemia.analytical.pages.TestTechniquesPage;
import com.chemia.analytical.utils.ExcelUtils;

public class BaseTest2 {

	public WebDriver driver;
	public DriverFactory driverFactory;
	public LoginPage loginPage;
	public DashboardPage dashboardPage;
	public LandingDashboardPage landingPage;
	public AddNewProjectPage newProjectPage;
	public ProjectEditorPage projectEditorPage;
	public TestTechniquesPage testTechniquesPage;
	public TestConfigurationPage testConfigurationPage;
	public AtrAttributesPage atrAttributesPage;
	public FormTypesPage formTypesPage;
	public ArdTeamPage ardTeamPage;
	public MyAtrPage myAtrPage;
	public Properties prop;
	public ExcelUtils excelUtil;
	public ArrayList<String> userIds;

	@BeforeClass
	public void driverSetupAndLaunchAppication() throws Exception {
		driverFactory = new DriverFactory();
		driver = driverFactory.getDriver();
		loginPage = new LoginPage(driver);
		dashboardPage = new DashboardPage(driver);
		landingPage = new LandingDashboardPage(driver);
		newProjectPage = new AddNewProjectPage(driver);
		projectEditorPage = new ProjectEditorPage(driver);
		testTechniquesPage = new TestTechniquesPage(driver);
		testConfigurationPage = new TestConfigurationPage(driver);
		atrAttributesPage = new AtrAttributesPage(driver);
		formTypesPage = new FormTypesPage(driver);
		myAtrPage = new MyAtrPage(driver);
		ardTeamPage = new ArdTeamPage(driver);
		prop = driverFactory.prop;
		excelUtil = new ExcelUtils();
		driver.get(driverFactory.prop.getProperty("url"));
		// DriverFactory.directoryCleanup();
	}

	@AfterClass
	public void closeApplicationAndTearDown() {
//		landingPage.clickUserIcon();
//		landingPage.clickLogoutButton();
		driver.quit();
	}

//	@DataProvider(name = "UserCreationData")
//	public Object[][] userCreationData() throws IOException {
//		String sheetName = "AddUser";
//		Object[][] data = excelUtil.getData(AppConstants.ADD_MULTIPLE_USER, sheetName);
//		return data;
//	}



	public String getTodaysDate() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy");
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
			Thread.sleep(1000);
			landingPage.clickHomeIcon();
			Thread.sleep(2000);
			landingPage.clickHamIcon();
			landingPage.clickAtrMenu();
			landingPage.clickArdTeamOptn();
			boolean pageResult = ardTeamPage.isUrlContains("ardteam");
			if (!pageResult) {
				throw new Exception("Navigation to the ARD Team page failed");
			}
		} catch (Exception e) {
			System.out.println("Navigation to ARD Team page failed ");
			e.printStackTrace();
		}
	}

	public void navigationToTestTechniquesPage() {
		try {
			Thread.sleep(1000);
			landingPage.clickHomeIcon();
			Thread.sleep(1000);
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

	public void navigationToTestConfigurationPage() {
		try {
			Thread.sleep(1000);
			landingPage.clickHomeIcon();
			Thread.sleep(1000);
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

	public void navigationToAtrAttributesPage() {
		try {
			Thread.sleep(1000);
			landingPage.clickHomeIcon();
			Thread.sleep(1000);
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
			Thread.sleep(1000);
			landingPage.clickHomeIcon();
			Thread.sleep(1000);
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
			Thread.sleep(1000);
			landingPage.clickHomeIcon();
			Thread.sleep(1000);
			landingPage.clickHamIcon();
			landingPage.clickAtrFormMenu();
			landingPage.clickMyAtrOpt();
			Boolean result = myAtrPage.isUrlContains("myAtr");
			if (!result) {
				throw new Exception("navigation to form type page failed");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

}
