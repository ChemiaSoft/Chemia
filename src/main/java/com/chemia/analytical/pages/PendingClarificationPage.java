package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class PendingClarificationPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public PendingClarificationPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

	public void setAtrFormNumSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='filterATRFormNo_Id']"), 15);
		elUtil.doSendKeys(element, text);
	}
	public String getRequestRemarks() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='pendingclarification_Table']/tbody/tr[1]/td[10]"), 5);
		return elUtil.doGetElementText(element);
	}
	public void clickClarifyTestFirstResultCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='pendingclarification_Table']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);	
	}
	public void clickClarifyBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Clarify']"), 5);
		elUtil.doClick(element);
	}
	public void setObjectives(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[@id='objectiveId']//..//textarea"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	//popup
	public void clickDocumentDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='attachmentId']/tbody/tr[1]//mat-icon[normalize-space()='delete']"), 25);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickDocumentRemoveYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_removeAttachment']"), 5);
		elUtil.doClick(element);
	}
	public void clickUploadIcon(){
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='upload']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	public void setAttachmentName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//strong[contains(text(),'Attachment Name :')]//..//following-sibling::td//input"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setAttachmentType() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//table[@id='attachmentId']//following-sibling::p-dialog//p-select[@id='formTypeId']//chevrondownicon"), 5);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'Supporting Doc')]"), 5);
		elUtil.doClick(element2);
	}
	public void setDocumentDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='deptDescId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void uploadDocument(String filepath) throws Exception {
		elUtil.Uploadfile(filepath);
	}
	public void clickUploadBtn() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='upload_btn']"), 3);
		elUtil.doClick(element1);
	}
	
	public void setAtrDocument(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='upload_btn']//input"), 3);
		elUtil.doSendFilePath(element1, text);
	}
	public void clickDocumentSave() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='saveAttachment_btn']"), 5);
		elUtil.doClick(element1);
		Thread.sleep(1000);
	}
	
	public void clickPopupClarifyBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='loadClarifyPopup_btn']"), 5);
		elUtil.doClick(element);
	}
	public void setClarificationRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='requestRemarks_Id']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickClarifySubmitBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='formClarify']"), 5);
		elUtil.doClick(element);
	}
	

	
}
