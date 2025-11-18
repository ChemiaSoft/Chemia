package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class TestProcessPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public TestProcessPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	//Search Project and Experiment and add the reference
	public void clickNotebookReferenceSearchIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='testdetailServiceinputtext']/following::mat-icon[normalize-space()='search']"), 15);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setSearchProject(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='loadNoteBooks_Ids']"),10);
		elUtil.doClick(element);
		WebElement element1 =  elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='loadNoteBooks_Ids_list']"), 5);
		elUtil.doSendKeys(element1, text);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='loadNoteBooks_Ids_0']"), 5);
		elUtil.doClick(element2);
	}
	
	public void setSearchNotebook(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='notebooklistdropDownId']"),10);
		elUtil.doClick(element);
		WebElement element1 =  elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='notebooklistdropDownId_list']"), 5);
		elUtil.doSendKeys(element1, text);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='notebooklistdropDownId_0']"), 5);
		elUtil.doClick(element2);
	}
	
	public void setSearchExperiment(String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='expCodeDropDownId']"),10);
		elUtil.doClick(element);
		WebElement element1 =  elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='expCodeDropDownId_list']"), 5);
		elUtil.doSendKeys(element1, text);
		Thread.sleep(500);	
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='expCodeDropDownId_0']"), 5);
		elUtil.doClick(element2);
	}
	
	public void clickSearchExpPopupSavebtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveCloneId']"),10);
		elUtil.doClick(element);
	}
	
	public void clickGenerateBtn() throws InterruptedException {
		Thread.sleep(1000);
		By xPath = By.xpath("//button//span[normalize-space()='Generate']");
		WebElement element = elUtil.waitForElementPresence(xPath, 15);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public String getTestNum() {
		By xPath = By.xpath("//table[@id='summary']/tbody/tr[2]/td[2]/span");
		WebElement element = elUtil.waitForElementPresence(xPath, 10);
		return elUtil.doGetElementText(element);
	}
	
	public void setNotebookReference(String text) {
		By xPath = By.xpath("//input[@id='testdetailServiceinputtext']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickNotebookReferenceSaveIcon() {
		By xPath = By.xpath("//mat-icon[@mattooltip='Click here to save notebook reference.']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	public void getTestStatus() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='summary']/tbody//th[normalize-space()='Status']/following::td[1]/span"),5);
		jsUtil.scrollIntoView(element);
		elUtil.doGetElementText(element);	
	}
	
	public void clickAddNewExperimentIcon() {
		By xPath = By.xpath("//input[@id='testdetailServiceinputtext']/following-sibling::mat-icon[@mattooltip='Click here to add new experiment.']");
		WebElement element = elUtil.waitForElementPresence(xPath,5);
		elUtil.doClick(element);
	}
	public void setSelectProject(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='loadNoteBooks_Id']"),5);
		elUtil.doClick(element);
		WebElement element1 =  elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='loadNoteBooks_Id_list']"), 5);
		elUtil.doSendKeys(element1, text);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='loadNoteBooks_Id_0']"), 5);
		elUtil.doClick(element2);
	}
	public void setSelectNotebook(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='validateNbExpCount_Id']"),5);
		elUtil.doClick(element);
		WebElement element1 =  elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='validateNbExpCount_Id_list']"), 5);
		elUtil.doSendKeys(element1, text);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='validateNbExpCount_Id_0']"), 5);
		elUtil.doClick(element2);
	}
	public void setSelectTemplate(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='isSTPselected']"),5);
		elUtil.doClick(element);
		WebElement element1 =  elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='isSTPselected_list']"), 5);
		elUtil.doSendKeys(element1, text);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='isSTPselected_0']"), 5);
		elUtil.doClick(element2);
	}
	public void setSelectWorksheetTemplate(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='updateValuesId']"),5);
		elUtil.doClick(element);
		WebElement element1 =  elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='isSTPselected_list']"), 5);
		elUtil.doSendKeys(element1, text);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='isSTPselected_1']"), 5);
		elUtil.doClick(element2);
	}
	public void setAim(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//strong[normalize-space()='Aim :']//../following::iframe[1]"), 5);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void clickAddExperimentPopupSave() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveCloneId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		//Thread.sleep(3000);
		
	}
	
	public void clickTestResultEditIcon() {
		By xPath = By.xpath("//table[@id='atrtestTable']//mat-icon[normalize-space()='edit']");
		WebElement element = elUtil.waitForElementPresence(xPath, 15);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setResultSpecification(String text) {
		By xPath = By.xpath("//input[@id='selectedResTypeInputtext']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	//Numeric Result type Details popup
	
	public void setNumericSpecLowerLimit(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='numericLimitLower']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setNumericSpecUpperLimit(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='numericLimitUpperr']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setNumericSpecUom() {
		WebElement element1 = elUtil.waitForElementPresence( By.xpath("//table[@id='addedittestdetailsHeaderTable']//tr[4]//span"), 5);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence( By.xpath("//li[normalize-space()='gm']"), 5);
		jsUtil.scrollIntoView(element2);
		elUtil.doClick(element2);
	}
	public void setNumericSpecValue(String text) {
		WebElement element = elUtil.waitForElementPresence( By.xpath("//input[@id='paramValue']"), 5);
		elUtil.doSendKeys(element,text);
	}
	
	
	public void setResultValue(String text) {
		By xPath = By.xpath("//table[@id='addedittestdetailsHeaderTable']//iframe");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath, 5);
		
		By xPath1 = By.xpath("//body[@id='tinymce']");
		WebElement element = elUtil.waitForElementPresence(xPath1, 5);
		elUtil.doSendKeys(element, text);

		elUtil.doSwitchToDefaultContent();

	}
	
	public void clickEditTestDetailSaveBtn() {
		By xPath = By.xpath("//button[@id='save']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickComplies() throws InterruptedException {
		Thread.sleep(2000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-radiobutton[@name='testComplies' and @inputid='comp1']"), 15);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	public void setResultRemarks(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//div[text()='Result Remarks ']//following::iframe"), 5);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void setAdRemarks(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//div[text()='AD Remarks ']//following::iframe"), 5);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void clickReportBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Report']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickUploadOptn() {
		WebElement element = elUtil.waitForElementPresence( By.xpath("//button[@id='showDialog_Id']"), 5);
		elUtil.doClick(element);
	}
	
//	public void clickUploadBtn(String filePath) throws Exception {
//		By xPath = By.xpath("//button[@id='click_btn']");
//		WebElement element = elUtil.waitForElementPresence(xPath, 5);
//		elUtil.doClick(element);
//		elUtil.Uploadfile(filePath);
//	}
	public void setFinalReport(String filePath) throws Exception {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='click_btn']//span//input"), 5);
		elUtil.doSendFilePath(element, filePath);
	}
	
	public void clickReportSave() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveFinalReport_btn']"), 5);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	
	public void clickActions() throws InterruptedException {
		By xPath = By.xpath("//button[normalize-space()='Action']");
		WebElement element = elUtil.waitForElementPresence(xPath, 10);
		jsUtil.doJsClick(element);
	}
	
	public void clickPublishTentativeOtpn() {
		By xPath = By.xpath("//button[@id='validateSubmitId']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	public void clickSubmitOptn() {
		By xPath = By.xpath("//button[@id='validateSubmitId']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	//atr submission pop up
	public void setReviewer(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='analystdropId']"), 15);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='analystdropId_list']"), 15);
		elUtil.doSendKeys(element2, text);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='analystdropId_0']"), 5);
		elUtil.doClick(element3);
	}
	public void setRemarks(String text) {
		By xPath = By.xpath("//textarea[@id='remark']");
		WebElement element = elUtil.waitForElementPresence(xPath, 15);
		elUtil.doSendKeys(element, text);
	}
	public void setPassword(String text) {
		By xPath = By.xpath("//input[@name='password']");
		WebElement element = elUtil.waitForElementPresence(xPath, 15);
		elUtil.doSendKeys(element, text);
	}
	public void clickSubmitBtn() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Submit']"), 15);
		jsUtil.scrollIntoView(element);
		Thread.sleep(1000);
		elUtil.doClick(element);	
	}
	
	public void clickVerifyBtn() {
		By xPath = By.xpath("//button//span[normalize-space()='Verify']");
		WebElement element = elUtil.waitForElementPresence(xPath, 20);
		jsUtil.scrollIntoView(element);
		jsUtil.doJsClick(element);
	}
	
	public void clickReturnForRework() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='loadReworkDialog']"), 15);
		jsUtil.scrollIntoView(element);
		jsUtil.doJsClick(element);
	}
	//Rework Popup
	public void setReworkAnalyst(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='verList']"), 15);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='verList_list']"), 15);
		elUtil.doSendKeys(element2, text);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='verList_0']"), 5);
		elUtil.doClick(element3);
	}
	
	public void setReworkRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='remark']"), 15);
		elUtil.doSendKeys(element, text);
	}
	public void clickReworkSubmit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='reworkATR']"), 5);
		elUtil.doClick(element);	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
