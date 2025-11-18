package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class ExperimentViewerPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public ExperimentViewerPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);	
	}
	
	
	//Comments
	public void clickComments(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(text(),'"+text+"')]/mat-icon[@mattooltip='Add Comment']"), 15);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	public void setComments(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//strong[contains(text(),'omments')]/..//following::iframe[1]"), 15);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void commentsPopupAddBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='ADD']"), 15);
		elUtil.doClick(element);
	}
	public void commentsPopupCancelBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='dynamicSectionCancel']"), 15);
		elUtil.doClick(element);
	}
	public void waitforScrollComponent() {
		elUtil.waitForElementPresence(By.xpath("//*[@id='scrollToComponentId']"), 15);
	}
	

	
	//common buttons
	public void clickSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Save']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickReportBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Report']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickUploadOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Upload']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
//	@FindBy(xpath="//button[normalize-space()='Confirm']")
//	private WebElement confirmBtn;
//	public void clickConfirmBtn() throws InterruptedException {
//		WebElement element = elUtil.waitForElementVisible(confirmBtn, 20);
//		jsUtil.scrollIntoView(element);
//		elUtil.doClick(element);
//	}
	

	public void clickConfirmBtn() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Confirm']"), 20);
		jsUtil.scrollIntoView(element);
		jsUtil.doJsClick(element);
	}
	
	
	//ATR
	public void clickAtrEditIcon() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='dispSubmissionPopupId']"), 15);
		jsUtil.scrollIntoViewCenter(element);
		Thread.sleep(1000);
		jsUtil.doJsClick(element);	
	}
	public void clickTestConfirmBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='acceptTest_btn']"), 5);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	public void setAtrApprovalComments(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='comment_editorId_ifr']"), 15);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void clickAtrDoneBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Done']"), 5);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	

	
	

	
	//select verifier and rework popup
	public void setVerifier(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//div[@id='verList']"), 5);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='verList_list']"), 5);
		elUtil.doSendKeys(element2, text);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='verList_0']"), 5);
		elUtil.doClick(element3);
	}
	public void setVerifyComments(String text) {
		By xPath  = By.xpath("//editor[@id='approveCommentsId']//iframe");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath, 15);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		jsUtil.scrollIntoView(element2);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void setReworkComments(String text) {
		By xPath  = By.xpath("//editor[@id='reworkCommentsId']//iframe");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath, 5);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		jsUtil.scrollIntoView(element2);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}

	
	//footer
	public void clickReturnBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='beforeSuggestImprovement_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickReworkBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateVerificationRework_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickApproveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='approve_btn']"), 15);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}
	public void clickVerifyButton() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateBeforeVerify_btn']"), 5);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	//Request for unlock
	public void clickRequestForUnlockButton() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='beforeRequestForUnlock_btn']"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	public void setUnlockComments(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='unlockReqId_ifr']"), 5);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 5);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void clickUnlockConfirmBtn() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='sendForReworkId']"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		Thread.sleep(2000);
	}
	//Clone
	public void clickClone() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='showCloneExpDlg_btn']"), 5);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	public void clickCloneConfirm() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='showCloneExpDlg_btn']"), 5));
	}
	
	//popup
	public void setAimAchieved() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='aimListId']"), 15);
		elUtil.doClick(element);
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='aimListId_0']"), 10);
		elUtil.doClick(element1);
	}
	public void setApprovalComments(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='approveCommentsId_ifr']"), 15);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}
	public void setPassword(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@type='password']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);	
	}
	public void clickSubmitBtn() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Submit']"), 5);
		jsUtil.scrollIntoView(element);
		jsUtil.doJsClick(element);
	}
	
}
