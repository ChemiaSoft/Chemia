package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class ProjectEditorPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public ProjectEditorPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

	public boolean isUrlContains(String name) {
		boolean result = elUtil.waitForUrlContains(name, 3);
		return result;
	}
	
	public String getConfirmationMessage() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-toast-detail')]"),5);
		return elUtil.doGetElementText(element);
	}
	public void clickConfirmationClose() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@aria-label='Close']"), 5);
		elUtil.doClick(element);
	}
	
	//Breadcrumb
	public void clickProjectBreadCrumb(String text) throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[normalize-space()='"+text+"' and @class ='mat-bread-crumb-list-item ng-star-inserted']"), 5);
		elUtil.doClick(element);
	}

	//Notebooks
	public boolean isNotebookDisplayed(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@class='product-item-content']//span[normalize-space()='"+text+"']"), 5);
		return elUtil.isElementDisplayed(element);
	}
	
	//Summary
	public void clickSummaryIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='projectSummaryId']"), 5));
	}
	public void clickYesbtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Yes']"), 5);
		elUtil.doClick(element);
	}
	public void clickDeactivateBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='deactivateProject_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickCloseBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='confirmCloseProject_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setClosingComments(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-dialog-content')]//textarea[@inputid='textarea']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickCloseSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='closeProject_btn']"), 5);
		elUtil.doClick(element);	
	}
	public void clickReopenBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='confirmReOpenProject_btn']"), 5);
		elUtil.doClick(element);
	}
	public void setReopenComments(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='reopenCommentsTextarea']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickReopenSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='reopenProject_btn']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickSummaryEditBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='editSummary_btn']"), 5);
		elUtil.doClick(element);
	}
	public String getSummaryDescription() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='textarea']"), 5);
		return elUtil.doGetElementText(element);
	}
	public void setSummaryDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='textarea']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickSummarySaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveSummary_btn']"), 5);
		elUtil.doClick(element);
	}
	
	@FindBy(xpath="//table[@id='dataSourceTable']/tbody/tr")
	private List <WebElement> projectAttributeCount;
	public int getProjectAttrCount() {
		return projectAttributeCount.size();
	}
	
	
	//project Attributes
	public void clickAttrAddIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='addAttrButton']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void setAttributeName(int index,String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[1]/input[@id='attributeNameInputtext']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void setAttributeType(int index,String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[2]//p-select[@id='changeAttributeValueTable']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		Thread.sleep(500);
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='changeAttributeValueTable_list']"), 5),text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='changeAttributeValueTable_0']"), 5));
	}

	public void setAttributeValue(int index,String text) {
		By xPath = By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[3]/input");
		WebElement element = elUtil.waitForElementPresence(xPath, 2);
		elUtil.doSendKeys(element, text);
	}

	public void clickAttributeSaveChangesIcon(int index) {
		By xPath = By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[6]//button[@id='SaveAttr_btn']");
		WebElement element = elUtil.waitForElementPresence(xPath, 2);
		jsUtil.doJsClick(element);
	}

	public void clickAttributeCancelChangesIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[6]//button[@id='Cancel_btn']"), 2);
		elUtil.doClick(element);
	}
	public boolean isAttributeCancelIconDisplayed(int index) throws InterruptedException {
		Thread.sleep(500);
		return elUtil.isElementDisplayed(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[6]//button[@id='Cancel_btn']"));
	}
	public void clickAttributeDeleteIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[6]//button[@id='confirmRemoveAttribute_btn']"), 2);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setAttributeDeleteRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='removeAttrCommentsTextarea']"), 2);
		elUtil.doSendKeys(element, text);
	}
	public void clickAttributeDeletePopupYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='removeAttrId']"), 2);
		elUtil.doClick(element);
	}
	

	public void clickProjectUserIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='person']"), 5);
		elUtil.doClick(element);
	}
	public void setProjectUser(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='searchInput_a']"), 2);
		elUtil.doSendKeys(element, text);	
	}
	public void clickProjectRemoveUserIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='removeUser_btn']"), 5);
		elUtil.doClick(element);
	}
	public void clickProjectNotifyUserIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='notifyUser_btn']"), 5);
		elUtil.doClick(element);
	}
	public int getProjectUserCount() {
		List <WebElement> element = elUtil.waitForElementAllPresence(By.xpath("//table[@id='dataSourceTableID']/tbody/tr"), 5);
		return element.size();
	}
	
	public void clickMethodDevelopmentIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'Method Development')]//..//img"), 15);
		jsUtil.doJsClick(element);
	}
	public void clickRequiredNotebookIcon(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'"+text+"')]//..//img"), 15);
		jsUtil.doJsClick(element);
		//elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'"+text+"')]//..//img"), 5));
	}

	// Project Level Attachment
	public void clickAttachmentIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='attachment']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickUploadFileBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='openUploadFileDialogId']"), 5);
		elUtil.doClick(element);
	}

	public void setPassword(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@type='password']"), 5);
		elUtil.doSendKeys(element, text);
	}

	public void clickSubmit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button/span[normalize-space()='Submit']"), 5);
		elUtil.doClick(element);
	}

	public void clickFileAddBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='formFileLg']/button"), 5);
		elUtil.doClick(element);
	}
	
	public void setProjectAttachmentFilePath(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='formFileLg']/button//input"), 5);
		elUtil.doSendFilePath(element,text);
	}

	public void uploadFile(String filePath) throws Exception {
		elUtil.Uploadfile(filePath);
	}

	public void setAttachmentName(String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='attachNameinputtext']"), 10);
		elUtil.doSendKeys(element, text);
	}

	public void setAttachmentDesc(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='descriptionId']"), 10);
		elUtil.doSendKeys(element, text);
	}
	
	@FindBy(xpath="//table[@id='dataSourceTable']/tbody/tr")
	private List <WebElement> AttachmentCount;
	
	public int getAttachmentCount() {
		return AttachmentCount.size();
	}
	
	public void isAttachmentViewerDisplayed() {
		elUtil.waitForElementPresence(By.xpath("//span[normalize-space()='Attachment Viewer']"), 3);
	}
	
	public void clickAttachmentViewIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]//mat-icon[@id='showMaximizableDialogid']"), 10);
		elUtil.doClick(element);
	}
	public void clickAttachmentDeleteIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]//mat-icon[@id='removeAttachId']"), 10);
		elUtil.doClick(element);
	}
	public void clickAttachmentEditIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]//mat-icon[@id='editUploadFileDialogId']"), 10);
		elUtil.doClick(element);
	}
	public void clickAttachmentDownloadIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]//mat-icon[@id='downloadId']"), 5);
		elUtil.doClick(element);
	}
	public String getAttachmentDesc(int index) throws InterruptedException {
		Thread.sleep(500);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataSourceTable']/tbody/tr["+index+"]/td[2]"), 5);
		return elUtil.doGetElementText(element);
	}
	//Edit attachment pop up 
	public void setEditAttachmentDesc(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='deptDescId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickEditAttachmentSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Save']"), 5);
		elUtil.doClick(element);
	}

	// Notebook
	public void clickNotebookIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='library_books']"), 5);
		elUtil.doClick(element);
	}
	public void clickNotebookAddBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addNewNotebook_btn']"), 5);
		elUtil.doClick(element);
	}
	public void clickNotebookReopenBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='reopenNotebook_btn']"), 5);
		elUtil.doClick(element);
	}
	public void setNotebookReopenComments(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='nbReopenCommentsTextarea']"), 5);
		elUtil.doSendKeys(element,text);
	}
	public String getNotebookStatus(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='notebookDataSource_Table']/tbody//td[contains(text(),'"+text+"')]/following-sibling::td[3]"), 5);
		return elUtil.doGetElementText(element);
	}
	public void clickReqNotebookCheckbox(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='notebookDataSource_Table']/tbody//td[contains(text(),'"+text+"')]/preceding-sibling::td[2]"), 5);
		elUtil.doClick(element);
	}
	
	//AddNewNotebookPage
	public void setNotebookName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='notebookNameId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setNotebookType(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='addOtherTypeNbId']"), 5);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='addOtherTypeNbId_list']"), 5);
		elUtil.doSendKeys(element2, text);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='addOtherTypeNbId_0']"), 5);
		elUtil.doClick(element3);
	}
	public void setNotebookOthersType(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='otherTypeNbFlagId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickNewNotebookSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addNewNotebookId' and normalize-space()='Save']"), 5);
		elUtil.doClick(element);
	}

	// Adding users to project
	public void clickAddUserBtn() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addUserPop_btn']"), 5);
		jsUtil.doJsClick(element);
	}
	public void setUserRoleDropdown(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='loadUserList_Id']"), 5);
		elUtil.doClick(element);
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='loadUserList_Id_list']"), 5);
		elUtil.doSendKeys(element1, text);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='loadUserList_Id_0']"), 5);
		elUtil.doClick(element2);
	}

	public void setUserSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='onSearchid']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}

	public void checkFirstUserResult() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='usr']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void checkAllNotebooks() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='selectAllNb']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button/span[normalize-space()='Save']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickCancel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button/span[normalize-space()='Cancel']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	//Audit trail tab
	public void clickAuditTrailIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='projectEventsId']"), 5);
		elUtil.doClick(element);
	}
	public void setEventTypeAll() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='selectedEventId']"), 5));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='selectedEventId_0']"), 5));
	}
	public void setAuditTrailFromDate(String index) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("(//button[@aria-label='Choose Date'])[1]"), 5));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//td[@aria-label='"+index+"']/span[not(contains(@class,'p-disabled'))]"), 5));
	}
	public void setAuditTrailToDate(String index) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("(//button[@aria-label='Choose Date'])[2]"), 5));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//td[@aria-label='"+index+"']/span[not(contains(@class,'p-disabled'))]"), 5));
	}
	public void clickAuditTrailSearch() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='filterAuditId']"), 5);
		elUtil.doClick(element);	
	}
	public int getAuditTrailCount() throws InterruptedException {
		Thread.sleep(500);
		List<WebElement> element = elUtil.waitForElementAllPresence(By.xpath("//table[@id='ExampleMaterialTable']/tbody/tr"), 5);
		return element.size();
	}
	
	//Specification
	public void clickSpecificationIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='projectSpecificationsId']"), 5);
		elUtil.doClick(element);
	}
	
	
	
	

}
