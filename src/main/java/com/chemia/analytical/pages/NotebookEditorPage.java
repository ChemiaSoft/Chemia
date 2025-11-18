package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class NotebookEditorPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public NotebookEditorPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);	
	}
	
	public void clickAddBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Add']"), 5);
		elUtil.doClick(element);
	}
	public void clickYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Yes']"), 5);
		elUtil.doClick(element);
	}
	public void clickSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Save']"), 5);
		elUtil.doClick(element);
	}
	
	
	//Summary
	public void clickSummaryIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='notebookSummaryId']"), 10);
		elUtil.doClick(element);
	}
	public String getNotebookSummaryFormDetails(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//form[@id='SummaryIdForm']//th[normalize-space()='"+text+"']/following::th[1]/mat-label"), 5);
		return elUtil.doGetElementText(element);
		
	}
	public void clickSummaryEditBtn() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='editNoteBookDetails_btn']"), 5);
		elUtil.doClick(element);
	}
	public boolean isIncludeVerificationCheckboxSelected() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='editNotebookSummaryCheckBox-input']"), 5);
		return elUtil.doCheckIsSelected(element);
	}
	public void clickIncludeVerificationFlowCheckbox() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='editNotebookSummaryCheckBox-input']"), 5);
		elUtil.doClick(element);
	}
	public void clickSummarySaveBtn() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveNbDetails_btn']"), 5);
		elUtil.doClick(element);
	}
	public void clickNotebookCloseBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='confirmCloseNoteBook_btn']"), 5);
		elUtil.doClick(element);
	}
	public void setNotebookCloseComments(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='nbCloseCommentsTextarea']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickDeactivateBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='deactivateNoteBook_btn']"), 5));
	}
	
	//Specification
	public void clickSpecificationIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='projectSpecificationsId']"), 10);
		elUtil.doClick(element);
	}
	
	//Notebook User
	public void clickNotebookUserIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[contains(text(),'person')]/parent::span"), 5);
		jsUtil.doJsClick(element);
	}
	public void clickUserEditIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSource_Table']/tbody/tr["+index+"]/td[10]/button[@id='editUserPrev_btn']"), 5);
		jsUtil.doJsClick(element);
	}
	public void clickUserPrivilegeSaveIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSource_Table']/tbody/tr["+index+"]/td[10]/button[@id='saveUser_btn']"), 5);
		jsUtil.doJsClick(element);
	}
	public void clickUserPrivilegeCancelIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSource_Table']/tbody/tr["+index+"]/td[10]/button[@id='cancelSave_btn']"), 5);
		jsUtil.doJsClick(element);
	}
	public void clickCreatePrivilege(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSource_Table']/tbody/tr["+index+"]/td[3]/input"), 5);
		jsUtil.doJsClick(element);
	}
	
	//Experiment
	public void clickExperimentIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='notebookExpId']"), 10);
		elUtil.doClick(element);
	}
	public void setExperimentCodeSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='filterExpIdInput']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickFirstResultExpCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='experimentCompone']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickExperimentViewBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='viewExperiment_btn']"), 5);
		elUtil.doClick(element);
	}
	//History
	public void clickHistoryBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='viewExperimentHistory_btn']"), 5);
		elUtil.doClick(element);	
	}
	//Highlight
	public void clickHighlightBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addHighlightExp_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setHighlightComments(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//p-dialog[@id='highlightDialog']//iframe"), 5);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void clickHighlightSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveHighlightExp_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickHighlightCancelBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='cancelHighlightExp_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public String getHighlightedColor() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='experimentCompone']/tbody/tr[1]"), 5);
		return elUtil.doGetColor(element);
	}
	public void clickHighlightDeleteBtn() throws InterruptedException {
		Thread.sleep(500);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='deleteHighlightExp_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickHighlightDeleteYesBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Yes']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickAddExperimentBtn() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Add Experiment']"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	//
	public String getFirstResultExperimentCode() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='experimentCompone']/tbody/tr[1]/td[3]"), 5);
		return elUtil.doGetElementText(element);	
	}
	
	//Add Experiment popup
	public void setTemplateType() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-dropdown[@placeholder='Select Template Type']/div"), 10));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='Select']"), 5));	
	}
	public void setTemplate(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='updateValuesId']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='updateValuesId_list']"), 5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='updateValuesId_0']"), 5));	
	}
	public void setTestType(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='loadTestSubTypeId']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='loadTestSubTypeId_list']"), 5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='loadTestSubTypeId_0']"), 5));
	}
	public void setTestSubType(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='testSubTypeList_btn']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='testSubTypeList_btn_list']"), 5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='testSubTypeList_btn_0']"), 5));	
	}
	public void setAim(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[contains(@id,'tiny-angular')]"), 5);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		elUtil.doSendKeys(element2, text);
		
		elUtil.doSwitchToDefaultContent();
		
	}
	public void clickAddExperimentSave() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='createExperiment_btn']"), 5));	
	}
	public void clickSaveBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Save']"), 5));	
	}
	public void clickEditExperimentBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='editExperiment_btn']"), 5));
	}
	//Experiment Parameter
	public void clickExParamterIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='projectParamsUsrId']"), 10));
	}
	public void setParameterCode(String text, int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr[" + index + "]/td[1]/input"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setParameterName(String text, int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr[" + index + "]/td[2]/input"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setInputOutput(String text, int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr[" + index + "]/td[3]//p-select[@id='ResultsId']"), 5);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath(" //li/span[normalize-space()='" + text + "']"),5);
		elUtil.doClick(element1);
	}
	public void setUserEnteredFormula(String text, int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr[" + index + "]/td[4]//p-select[@id='inputFormulaId']"), 5);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='" + text + "']"),5);
		elUtil.doClick(element1);
	}
	public void setParamType(String text, int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[5]//p-select[@formcontrolname='resultType']"), 5);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='" + text + "']"),5);
		elUtil.doClick(element1);
	}
	public void setFormula(String text,int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[6]/input"), 5);
		elUtil.doSendKeys(element, text);	
	}
	public void setParamUom(String text, int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[7]//p-select[@id='resultParameterUnitId']"), 5);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='" + text + "']"),5);
		elUtil.doClick(element1);	
	}
	public void clickParamSave(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[9]//button[@id='SaveResultId']"), 5);
		jsUtil.doJsClick(element);	
	}

}
