package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class RegisterTrfFormPage extends BasePage{

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public RegisterTrfFormPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	public void clickRegisterFormAddIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='raiseQcTrfFormId']"), 10));
	}
	
	public void setProjectName(String text) throws InterruptedException {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Project Name :')]/following::p-select[1]"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='changeProjectNameId_list']"), 10),text);
		Thread.sleep(500);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='changeProjectNameId_0']"),10));
	}
	public void setSampleCode(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sample Code :')]/following::input[1]"), 10),text);
	}
	public void setBatchNumber(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Batch Number :')]/following::input[1]"), 10),text);
	}
	public void setSampleQuantity(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sample Qty. :')]/following::input"), 10),text);
	}
	public void setSampleQuantityUom(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sample Qty. :')]/following::*[@id='uomListId']"), 10));
		WebElement element =elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='"+text+"']"), 10);
		jsUtil.doJsClick(element);
	}
	public void setSampleType(String text) throws InterruptedException {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sample Type :')]/following::*[@id='sampleTypeListId']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='sampleTypeListId_list']"), 10),text);
		Thread.sleep(500);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='sampleTypeListId_0']"),10));
		
	}
	
	public void setMfgDate(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Mfg Date :')]/following::input[1]"), 10),text);
	}
	
	public void setExpDate(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Exp. Date :')]/following::input[1]"), 10),text);
	}
	
	public void setStorageCondition(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Storage Condition :')]/following::input[1]"), 10),text);	
	}
	public void setSampleDescription(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sample Description :')]/following::input[1]"), 10),text);	
	}
	public void setTotalContainers(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Total Containers :')]/following::input[1]"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element,text);
	}
	public void setSampleContainers(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sampled Containers :')]/following::input[1]"), 10),text);
	}
	public void setPreparedBy(String text) throws InterruptedException {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Prepared by (On). :')]/following::*[@id='qcTrfFormDataId']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='qcTrfFormDataId_list']"), 10),text);
		Thread.sleep(500);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='qcTrfFormDataId_0']"),10));
	}
	
	public void setPreparedByDate(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Prepared by (On). :')]/following::input[1]"), 10),text);
	}
	public void setSampleContent(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sample Content :')]/following::input[1]"), 10),text);
	}
	
	public void setSampledBy(String text) throws InterruptedException {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sampled by (On). :')]/following::*[@id='userListId']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='userListId_list']"), 10),text);
		Thread.sleep(500);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='userListId_0']"),10));
	}
	public void setSampledByDate(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Sampled by (On). :')]/following::input[1]"), 10),text);
	}
	
	public void setAddInfoStorageCondition(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//td/span[contains(text(),'Storage Condition')]//following::input[1]"), 10),text);
	}
	public void setAddInfoMarketPlace(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//td/span[contains(text(),'Label Claim')]//following::input[1]"), 10),text);
	}
	public void setAddInfoLabelClaim(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//td/span[contains(text(),'Label Claim')]//following::input[1]"), 10),text);
	}
	public void clickLoadSpecification() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='loadProjectSpecificationsDiv']"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		
	}
	public void setSelectSpecification(String text) throws InterruptedException {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[contains(text(),'Select Specifications :')]//following::p-select"), 10));
		Thread.sleep(500);
		WebElement element =elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='"+text+"']"),10);
		jsUtil.doJsClick(element);
	}
	
	public void clickAddSpecificationBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='saveFormSpecifications']"), 10));	
	}
	public void clickRegisterBtn() {
		WebElement element =elUtil.waitForElementPresence(By.xpath("//button[@id='registerTrfFormsId']"), 10);
		elUtil.doClick(element);	
	}
	
	
	
	
	
	//Changes required for the below element
//	public void setProjectCode(String text) throws InterruptedException {
//		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Project Code :')]/following::p-select[1]"), 10));
//		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='testTypeChangedId_list']"), 10),text);
//		Thread.sleep(500);
//		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='testTypeChangedId_0']"),10));
//	}
	
	
	public void clickSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='saveNewSpecifications_btn']"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	

		
	
}
