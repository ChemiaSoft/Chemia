package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class AnalystQualificationPage extends BasePage{

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public AnalystQualificationPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	public void clickAddQualificationIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='addanalystId']"), 5));
	}
	
	public void setUsername(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='analystdropId']"), 5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='analystdropId_list']"), 3),text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='analystdropId_0']"),3));
	}
	
	public void setTestTechnique(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='testTechniqueList']"), 5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='testTechniqueList_list']"), 3),text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='testTechniqueList_0']"),3));
	}
	public void clickSearchBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='filterAnalystList_btn']"),5));	
	}
	
	public void clickResetBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='resetTestTechnique_btn']"),5));	
	}
	
	//popup
	public void setPopupAnalystName(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='userList']"), 5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='userList_list']"), 3),text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='userList_1']"),3));
	}
	
	public void setPopupTestTechnique(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='techniqueList']"), 5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='techniqueList_list']"), 3),text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='techniqueList_0']"),3));
	}
	
//	public void setPopupTestTechnique(String text) {
//		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='techniqueList']"), 5));
//		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='techniqueList_list']"), 3),text);
//		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='techniqueList_0']"),3));
//	}
	
	public void setRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='descriptionId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element,text);	
	}
	
	public void clickUploadBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[normalize-space()='Upload']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	public void clickSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveAnalystQualification']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickCancelBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='CancelDataitemId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickremarksIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='withdrawSample']/tbody/tr["+index+"]/td[5]"), 5);
		elUtil.doClick(element);	
	}
	
	public void clickViewIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='withdrawSample']/tbody/tr["+index+"]/td[8]/i"), 5);
		elUtil.doClick(element);	
	}
	public void clickEditIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='withdrawSample']/tbody/tr["+index+"]/td[8]/mat-icon"), 5);
		elUtil.doClick(element);
	}
	
	
	
}
