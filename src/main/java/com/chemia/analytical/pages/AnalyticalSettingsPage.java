package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class AnalyticalSettingsPage extends BasePage {
	
	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	
	public AnalyticalSettingsPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
		
	}
	
	public boolean isIncludeVerificationSelected() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-checkbox[@id='inclVerFlowPCheckBoxId']//input"),10);
		jsUtil.scrollIntoView(element);
		return elUtil.doCheckIsSelected(element);
	}
	public void clickIncludeVerificationCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-checkbox[@id='inclVerFlowPCheckBoxId']"),10);
		elUtil.doClick(element);
	}
	public void clickSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveConfirmation_btn']"),10);
		elUtil.doClick(element);
	}
	//confirmation popup
	public void clickConfirmationYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='removeBtn']"),10);
		elUtil.doClick(element);
	}
	public void setRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='remarksTextarea']"),10);
		elUtil.doSendKeys(element, text);
	}
	public void clickConfirmationSavebtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='submitBtn']"),10);
		elUtil.doClick(element);
	}
	
	public boolean isPublishWithoutVerificationSelected() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-checkbox[@id='publishTentawithoutVerPCheckBoxId']//input"),10);
		jsUtil.scrollIntoView(element);
		return elUtil.doCheckIsSelected(element);
	}
	
	public void ClickPublishWithoutVerificationCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-checkbox[@id='publishTentawithoutVerPCheckBoxId']//input"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	

	

}
