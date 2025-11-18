package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class SpecificationTab extends BasePage{

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public SpecificationTab(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	public void clickAddSpecificationIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@mattooltip='Add Specifications']"), 10));
	}
	public void setSpecificationName(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Specification Name :')]/following::input[1]"), 10),text);
	}
	public void setShortCode(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Short Code :')]/following::input[1]"), 10),text);
	}
	public void setSpecificationType(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='specificationTypes_Id']"), 10));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[normalize-space()='"+text+"']"), 10));
	}
	
	public void setSpecificationDescrition(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//th[contains(text(),'Description')]/following::textarea[1]"), 10),text);
	}
	
	public void clickAddTestIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='specificationTypes_Id']"), 10));
	}
	
	@FindBy(xpath="//table[@id='specificationTable_Table']/tbody/tr")
	private List <WebElement> testParameterCount;
	
	public int getTestParameterCount() {
		return testParameterCount.size();
	}
	
	public void setTestType(String text) throws InterruptedException {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='testTypeChangedId']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='testTypeChangedId_list']"), 10),text);
		Thread.sleep(500);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='testTypeChangedId_0']"),10));
	}
	
	public void setTestSubType(String text) throws InterruptedException {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='testSubTypeChangedId']"), 10));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='testSubTypeChangedId_list']"), 10),text);
		Thread.sleep(500);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='testSubTypeChangedId_0']"),10));
	}
	
	public void setParameterName(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//table[@id='specificationTable_Table']/tbody/tr[1]/td[2]//input"), 10),text);
	}
	
	public void setParameterDetail(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//table[@id='specificationTable_Table']/tbody/tr[1]/td[3]//input"), 10),text);
	}
	
	public void setDataType(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//table[@id='specificationTable_Table']/tbody/tr[1]/td[4]//p-select"),10));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[normalize-space()='"+text+"']"), 10));	
	}
	
	public void setSpecificationForTextType(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//table[@id='specificationTable_Table']/tbody/tr[1]/td[6]//input"), 10),text);
	}
	
	public void clickTestSaveBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='saveAllTestParametersId']"), 10));	
	}
	
	public void clickSpecificationSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='saveNewSpecifications_btn']"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}

		
	
}
