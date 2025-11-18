package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class LandingDashboardPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public LandingDashboardPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	
	
	//Header Links
	@FindBy(xpath = "//a/mat-icon[@id='changPswIconId' or @title='Change Password']")
	private WebElement changePasswordIcon;

	@FindBy(xpath = "//a/em[@id='aboutIconId']")
	private WebElement aboutIcon;

	@FindBy(xpath = "//a/mat-icon[normalize-space()='menu']")
	private WebElement mainIcon;

	// ATR Menu

	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Test Pending Verification']")
	private WebElement testPendingVerificationOpt;

	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Enhancement Req.']")
	private WebElement enhancementRequestOpt;

	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Re-assign Forms']")
	private WebElement reAssignFormsOpt;

	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Form Pending Approval']")
	private WebElement formPendingApprovalOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Re-assign Tests']")
	private WebElement reAssignTestsOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Batch Number Summary']")
	private WebElement batchNumberSummaryOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Unsatisfactory Test']")
	private WebElement unsatisfactoryTestOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Queued ATR']")
	private WebElement queuedAtrOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='My ATR']")
	private WebElement myAtrOpt;
	
	// Configurations

	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Test Groups']")
	private WebElement testGroupsOpt;
	
	//AD Experiment
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Review Requests']")
	private WebElement reviewRequestsOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='On-Going Experiments']")
	private WebElement onGoingExperimentsOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Unlocked Experiments']")
	private WebElement unlockedExperimentsOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Review Comments']")
	private WebElement reviewCommentsOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Pending For Review']")
	private WebElement pendingForReviewOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Unlock Requests']")
	private WebElement unlockRequestsOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Re-Assign Reviewer/Approver']")
	private WebElement reAssingReviewerApproverOpt;
	
	@FindBy(xpath = "//a[@id='subMenuId']//span[normalize-space()='Template Pending Approval']")
	private WebElement submittedExperimentssOpt;
	
	
	public void waitForMilliSecond() throws InterruptedException {
		Thread.sleep(200);
	}
	
	public void waitForHalfSecond() throws InterruptedException {
		Thread.sleep(500);
	}
	public void waitForOneSecond() throws InterruptedException {
		Thread.sleep(1000);
	}
	public void waitForTwoSeconds() throws InterruptedException {
		Thread.sleep(2000);
	}
	public void waitForThreeSeconds() throws InterruptedException {
		Thread.sleep(3000);
	}
	public void waitForFourSeconds() throws InterruptedException {
		Thread.sleep(4000);
	}
	public void waitForFiveSeconds() throws InterruptedException {
		Thread.sleep(5000);
	}
	
	@FindBy(xpath="//div[contains(@class,'p-toast-detail')]")
	WebElement successMessageEl;
	public String getConfirmationMessage() throws InterruptedException {
		WebElement element = elUtil.waitForElementVisible(successMessageEl, 20);
		return elUtil.doGetElementText(element);
	}

//	public void clickConfirmationClose() throws InterruptedException {
//		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@aria-label='Close']"), 15);
//		elUtil.doClick(element);
//	}
	
	public void clickConfirmationClose() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@aria-label='Close']"), 15);
		jsUtil.doJsClick(element);
	}
	
	
//	public String getConfirmationMessage() throws InterruptedException {
//		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-toast-detail')]"), 15);
//		return elUtil.doGetElementText(element);
//	}
//	public void clickConfirmationClose() throws InterruptedException {
//		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@aria-label='Close']"), 15);
//		elUtil.doClick(element);
//	}
	//Pagination
	public void setPagination(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-form-field[contains(@class,'mat-mdc-paginator-page-size-select')]"), 5));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//span[@class='mdc-list-item__primary-text' and normalize-space()='"+text+"']"), 5));
	}
	//Pop up cancel
	public void clickPopupCancel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[contains(@class,'p-dialog-close-button')]"), 5);
		elUtil.doClick(element);
	}
	
	public void clickPopupCancel2() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[contains(@class,'p-dialog-close-button')]"), 1);
		elUtil.doClick(element);
	}
	
	
	
	public void clickPopupCancel(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'"+text+"')]/following::button[contains(@class,'p-dialog-close-button')]"), 10);
		elUtil.doClick(element);
	}
	
	//DocumentViewerDailogBox
	public boolean isPdfViewDisplayed() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='viewer' and @class ='pdfViewer']"), 5);
		return elUtil.isElementDisplayed(element);	
	}
	
	//checkurl
	public boolean isUrlContains(String name) {
		return elUtil.waitForUrlContains(name, 5);
	}
	//Header
	public void doPageRefresh() {
		jsUtil.pageRefreshWithJS();
	}
	@FindBy(xpath = "//img[@id='companyLogoImgId']")
	private WebElement companyLogoImg;
	public boolean isLogoDisplayed() {
		WebElement element = elUtil.waitForElementVisible(companyLogoImg, 20);
		return elUtil.isElementDisplayed(element);
	}
	public void clickHomeIcon() throws InterruptedException{
		Thread.sleep(1000);
		//jsUtil.setBrowerSize(110);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='home']"), 20));
		Thread.sleep(1000);
	}
	
	public void clickSearchIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='search']"), 5));
	}
	
	public void clickAddProjectIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-icon[text()='add']"), 5));
	}
	
	public void clickUserIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//em[@id='userIconId']/parent::button"), 5);
		jsUtil.doJsClick(element);
	}
	public void clickLogoutButton() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='loggoutButtonId']//span"), 5);
		jsUtil.doJsClick(element);
	}
	
	public void setProject(String text) {
		By xPath1 = By.xpath("//p-select[@id='projectListId']");
		WebElement element = elUtil.waitForElementPresence(xPath1, 15);
		elUtil.doClick(element);
		By xPath2 = By.xpath("//input[@aria-owns='projectListId_list']");
		WebElement element1 = elUtil.waitForElementPresence(xPath2, 5);
		elUtil.doSendKeys(element1, text);
		By xPath3 = By.xpath("//li[@id='projectListId_0']");
		WebElement element2 = elUtil.waitForElementPresence(xPath3, 5);
		elUtil.doClick(element2);
	}
	
	public void clickGo() {
		By xPath = By.xpath("//button[@id='go_btn']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	//SideBar
	public void clickHamIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//a[@id='sidebar-toggle']"), 10));
	}
	
	//Project
	public void clickProjectMenu() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//img[@id='menuImgId']/following-sibling::span[normalize-space()='Project']"), 15));
	}
	public void clickClosedProjectsOptn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Closed Projects']"), 15));
	}
	//ATR Menu
	public void clickAtrMenu() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//img[@id='menuImgId']/following-sibling::span[normalize-space()='ATR Menu']"), 15));
	}
	public void clickArdTeamOptn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='ARD Team']"), 15));
	}
	//Ad Experiment Menu
	public void clickAdExperimentMenu() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@id='menuImgId']/following-sibling::span[normalize-space()='AD Experiments']"), 15);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickTemplateDataItemsOpt() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Template Data items']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickExperimentTemplateSectionsOpt() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Experiment Template Sections']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickExperimentTemplateOpt() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Experiment Template']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickTemplatePendingApprovalOpt() {
		By xPath = By.xpath("//a[@id='subMenuId']//span[normalize-space()='Template Pending Approval']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickConfigurationMenu() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@id='menuImgId']/following-sibling::span[normalize-space()='Configurations']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickAnalyticalSettingsOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Analytical Settings']"), 5);
		elUtil.doClick(element);	
	}
	public void clickTestTechniquesOpt() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Test Techniques']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickTestConfigurationOpt() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Test Configuration']"), 5));
	}
	public void clickAtrAttributesOpt() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='ATR Attributes']"), 5));
	}
	public void clickTestGroupsOpt() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Test Groups']"), 5));
	}
	public void clickFormTypesOpt() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Form Types']"), 5));
	}
	
	public void clickAtrFormMenu() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@id='menuImgId']/following-sibling::span[normalize-space()='ATR Forms']"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	public void clickClarificationRequestsOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Clarification Requests']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	public void clickPendingClarificationOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='Pending Clarification']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickMyAtrOpt() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='subMenuId']//span[normalize-space()='My ATRs']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	
	//WorkArea
	public String getWorkAreaTabTitle() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@class = 'panelTitle']"), 5);
		return elUtil.doGetElementText(element);
	}
	public String getWorkAreaTabTitle2() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'panelTitle')]"), 5);
		return elUtil.doGetElementText(element);
	}
	
	
	//Team Queue
	public void clickTeamQueueIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='Team Queue']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
//	public void setTeamQueueFormSearch(String text) {
//		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Form No.')]//input[@id='searchInput_a']"), 5);
//		elUtil.doSendKeys(element, text);
//	}
	public void setTeamQueueFormSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Form No.')]//input[@id='filterSampleCodeInput']"), 10);
		elUtil.doSendKeys(element, text);
	}
	public void clickTeamQueueFirstResultCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='teamqueueTestDatasourceId_Table']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);
	}
	
	public void clickTeamQueueAcceptBtn() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateTestAccept_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void setTeamQueuePassword(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='atrtestdetailspassword']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	public void clickTeamQueueSubmitBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='testAccept_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	
	//Hod Assigned Test
	public void clickHodAssignedIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='Delegated Test']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	//Hod In Progress Tab
	public void clickHodInProgressIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='In-progress-Test']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	
	
	//Unassigned
	public void clickUnassignedIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='Unassigned']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	
	public void setUnassignedFormNumSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[contains(text(),'Form No.')]//input[@id='filterSampleCodeInput']"), 10);
		elUtil.doSendKeys(element, text);	
	}
	public void setUnassignedTestSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='searchInput']"), 10);
		elUtil.doSendKeys(element, text);	
	}
	public void setTestTypeSubType(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//select[@id='comTestTypeTestSubType']"), 5);
		elUtil.doClick(element);
		
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//select[@id='comTestTypeTestSubType']/option[contains(text(),'"+text+"')]"), 5);
		elUtil.doClick(element1);
	}
	public void clickUnAssignedFirstResultCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='unassignedtestTestDatasource_Table']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickUnAssignedResultTypeCheckbox(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='unassignedtestTestDatasource_Table']/tbody/tr/td[13]/mat-label[contains(text(),'"+text+"')]//ancestor::tr/td[1]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickUnassignedFirstResultSampleCodeLink() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='unassignedtestTestDatasource_Table']/tbody/tr[1]/td[5]/a"), 5);
		elUtil.doClick(element);
	}
	//Request for clarification popup
	public void clickRequestForClarificationBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='loadReqPopup']"), 5);
		elUtil.doClick(element);
	}
	public void setReqClarificationRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='requestRemarks_Id']"), 15);
		elUtil.doSendKeys(element, text);
	}
	public void setClarifyPassword(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='passwordId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickReqClarificationSubmitBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveReqClarification']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	//Test assignment popup
	public void setArdChemist(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='verList_chemistList']"), 15);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence( By.xpath("//input[@aria-owns='verList_chemistList_list']"), 5);
		elUtil.doSendKeys(element2, text);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='verList_chemistList_0']"), 5);
		elUtil.doClick(element3);	
	}
	public void setArtTestAssignRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence( By.xpath("//textarea[@id='remarkId']"), 5);
		elUtil.doSendKeys(element,text);
	}
	public void setPassword(String pwd) {
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@id='atrtestdetailspassword']"), 5);
		elUtil.doSendKeys(element2, pwd);
	}
	public void clickAssignSubmitBtn() throws InterruptedException {
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//button[@id='save_validateTestAssign']"), 5);
		elUtil.doClick(element2);
	}
	public void clickAssignCancelBtn() {
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//button[@id='cancel_closePopup']"), 5);
		elUtil.doClick(element2);
	}
	
	//TL delegate to me
	public void clickDelegateToMeIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='Delegated Test']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void setDelegateToMeAtrFormNum(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='atrFormNoListForTSHDropeDown']"), 5);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'"+text+"')]"), 5);
		elUtil.doClick(element2);
	}
	public void clickDelegateToMeSearchBtn() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='search_b']"), 5);
		elUtil.doClick(element1);
	}
	public void clickDelegateToMeFirstResultCheckbox() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//table[@id='atrtestdetailsTestDatasource']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element1);
	}
	public void clickDelegateToMeAssignBtn() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='loadAssignuserList_btn']"), 5);
		elUtil.doClick(element1);
	}
	
	//Verification Request
	public void clickVerificationRequestIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='Verification Req.']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void setVerificationReqTestNum(String num) {
		By xPath = By.xpath("//input[@id='searchInput_d']");
		WebElement element = elUtil.waitForElementPresence(xPath, 15);
		elUtil.doSendKeys(element, num);
	}
	public void clickVerificationReqTestCheckbox() {
		By xPath = By.xpath("//table[@id='verificationAssignedto_Table']/tbody/tr[1]/td[1]//input");
		WebElement element = elUtil.waitForElementPresence(xPath, 15);
		elUtil.doClick(element);	
	}
	public void clickVerficationReqProcessBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='processTest_btn']"), 15);
		elUtil.doClick(element);
	}
	public void clickAssignBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='loadAssignuserList_btn']"), 5);
		elUtil.doClick(element);
	}
	
	//Queued ATR
	public void clickQueuedAtrIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='Queued ATR']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	
	//In progess
	public void clickInProgressIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='In-progress-Test']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
		
	}
	public void setInProgressSearchInput(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='applyFilter_SearchId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickInprogessFirstResultCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='atrtestdetailstestDatasourceId']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickInProgessProcessbtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='processTest_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	//Test Rework
	public void clickTestReworkIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Tests returned during verification by TL.']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	
	public void setTestReworkTestNum(String text){
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='searchInput_c']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickTestReworkFirstResultTestCheckbox() throws InterruptedException {
		Thread.sleep(500);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='atrtestdetailsTestDatasourceTable']/tbody/tr[1]/td[1]//input"),10);
		elUtil.doClick(element);
	}
	
	public void clickTestReworkProcessBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='processTest_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	
	
	//Assigned
	public void clickAssignedIcon() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@alt='Assigned Test']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void clickAssignedAssignedToMeTab() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'Assigned To Me')]"), 5);
		elUtil.doClick(element);
	}
	public void clickAssignedAssignedToOthersTab() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'Assigned To Others')]"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void setAssignedSearchFormNum(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='testDatasourceTableId']//th[contains(text(),'Form')]//following::input[@id='filterSampleCodeInput']"), 10);
		elUtil.doSendKeys(element, text);
	}
	public void clickAssignedFirstResultTestCheckbox() throws InterruptedException {
		Thread.sleep(500);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='testDatasourceTableId']/tbody/tr[1]/td[1]//input"),5);
		elUtil.doClick(element);
	}
	public void clickProcessBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button//span[normalize-space()='Process']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickAssignedDelegateBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='showDelegateDialogId']"), 5);
		elUtil.doClick(element);
	}
	//Delegate Dailog box
	public void setDelegateAdTeamLead(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='verList_teamLeadList']"), 15);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='verList_teamLeadList_list']"), 5);
		elUtil.doSendKeys(element2, text);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='verList_teamLeadList_0']"), 5);
		elUtil.doClick(element3);
	}
	public void setDelegateRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='remark_actionRemarks']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setDelegatePassword(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@name='password']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	public void clickDelegateSubmitBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateTestDelegateId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	//TakeOver
	public void clickAssignedTakeoverBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='showTakeOverPopupId']"), 5);
		elUtil.doClick(element);
	}
	public void setTakeoverRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='remark']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setTakeoverPassword(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='atrtestdetailspassword']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickTakeoverSubmitBtn() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_validateTestHandoverTakeover']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		Thread.sleep(500);//Remove if there is a confirmation message added
	}
	
	
	//Enhancement Request
	public void clickEnhanReqIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Test for which enhancement is required for the report. This does not require test to be done again.']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void setEnhanReqTestSearch(String text){
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='searchInput_filterARNumber']"), 5);
		elUtil.doSendKeys(element,text);
	}
	public void clickEnhanReqFirstResultTestCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='enhancementrequestsTableId']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickEnhanReqAssignBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='loadAssignuserList_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	//end
	
	public void inProgressTestSearch(String text) {
		By xPath = By.xpath("//input[@id='applyFilter_SearchId']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doSendKeys(element, text);	
	}
	
	//AD ongoing experiment
	public void clickSubmittedIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Experiment submitted for approval']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void clickOnGoingIcon() throws InterruptedException{
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Ongoing experiments which are not yet submitted']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);	
	}
	public void setOnGoingExpSearchCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@name='experimentDisplayId']"), 5);
		elUtil.doSendKeys(element, text);	
	}
	public void clickFirstResultOnGoingExperiment() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dashBoardExpTE']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);	
	}
	public void clickonGoingExperimentEditBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='editExpId_btn']"), 5);
		elUtil.doClick(element);
	}
	
	//AD Approval 
	public void clickApprovalIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Experiments pending approval by logged-in user.']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void setApprovalExpSearchCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//form[@id='dashBoardExpFormId']//input[@id='experimentDisplay_Id']"), 5);
		elUtil.doSendKeys(element, text);	
	}
	public void clickFirstResultApprovalExperiment() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dashBoardExpTA']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);	
	}
	public void clickInitiateApproval() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='initiateApprvlBtn_Id']"), 5);
		elUtil.doClick(element);
	}
	
	//AD Verification
	public void clickVerificationIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Experiments pending verification by logged-in user.']"), 5);
		jsUtil.doJsClick(element);
		Thread.sleep(500);
		
	}
	public void setVerificationExpSearchCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='experimentDisplay_Id']"), 5);
		elUtil.doSendKeys(element, text);	
	}
	public void clickFirstResultVerificationExperiment() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dashBoardExpTA']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);	
	}
	public void clickInitiateVerification() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='initiateVerifiBtn_Id']"), 5);
		elUtil.doClick(element);
	}
	
	//AD Rework
	public void clickReworkIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Experiments returned during  approval']"), 5);
		elUtil.doClick(element);
		Thread.sleep(500);
	}
	public void setReworkExpSearchCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@name='experimentDisplayId']"), 5);
		elUtil.doSendKeys(element, text);	
	}
	public void clickFirstResultReworkExperiment() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dashBoardExpTE']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);	
	}
	public void clickReworkEditBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='editExpId_btn']"), 5);
		elUtil.doClick(element);
	}
	public void clickReworkViewBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='viewExpId_btn']"), 5);
		elUtil.doClick(element);
	}
	//Unlocked 
	public void clickUnlockedIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Experiments that are unlocked']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	
	//Unlock
	public void clickUnlockIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//img[@title='Experiments requested for unlocking']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	public void setUnlockExpSearchCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@name='experimentDisplayId']"), 15);
		elUtil.doSendKeys(element, text);	
	}
	public void clickFirstResultUnlockExperiment() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dashBoardExpTA']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);	
	}
	public void clickUnlockProcessBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='unlockProcessId']"), 5);
		elUtil.doClick(element);	
	}
	public void clickUnlockRejectBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='unlockRejectId']"), 5);
		elUtil.doClick(element);
	}
	//unlock popup
	public void setUnlockProcessComments(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='procesUnlockReqComment_Id']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	public void setUnlockPassword(String pwd) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='passwordId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, pwd);
	}
	public void clickUnlockProcessSubmitBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='processExpUnlockReq_Save']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickUnlockRejectSubmitBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='rejectExpUnlockRequest_Id']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	

}
