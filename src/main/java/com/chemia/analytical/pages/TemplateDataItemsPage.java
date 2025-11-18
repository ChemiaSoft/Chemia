package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class TemplateDataItemsPage extends BasePage{

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public TemplateDataItemsPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	//new dataitem popup
	private By DataItemTypeContainer = By.xpath("//p-select[@id='dataTypeId']");
	private By DataItemTypeInt = By.xpath("//li[@id='dataTypeId_1']");
	private By DataItemTypeText = By.xpath("//li[@id='dataTypeId_2']");
	private By DataItemTextLengthContainer = By.xpath("//p-select[@id='lengthCateId']");
	private By DataItemTextLong = By.xpath("//li[@id='lengthCateId_3']");
	
	
	public void setDataItemSearchFilter(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='filterDataItemName_']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	public void clickFirstresultCheckbox() {	
		elUtil.doClick( elUtil.waitForElementPresence(By.xpath("//table[@id='dataitemTable01']/tbody/tr[1]/td[1]//input"), 5));
	}
	public void clickRemoveBtn() {
		elUtil.doClick( elUtil.waitForElementPresence(By.xpath("//button[@id='removeButtonsId']"), 5));
	}
	public void clickYesBtn() {
		elUtil.doClick( elUtil.waitForElementPresence(By.xpath("//button//span[normalize-space()='Yes']"), 5));
	}
	public void clickCancelIcon() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[contains(@class,'p-dialog-close-button')]"), 5);
		elUtil.doClick(element1);
	}
	public void clickNewDataAdd() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addButtonsId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickAddMoreDataItemsLink() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//a[@id='addMoreDataItemId_']"), 5);
		elUtil.doClick(element1);
	}
	public void setDataItemName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='dataitemnameId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setDataItemType(String text) {
		WebElement element1 = elUtil.waitForElementPresence(DataItemTypeContainer, 5);
		elUtil.doClick(element1);
		
		WebElement element2;
		if(text.contains("Integer")) {
			element2 = elUtil.waitForElementPresence(DataItemTypeInt, 5);
			elUtil.doClick(element2);
		}else {
			element2 = elUtil.waitForElementPresence(DataItemTypeText, 5);
			elUtil.doClick(element2);
			WebElement element3 = elUtil.waitForElementPresence(DataItemTextLengthContainer, 5);
			elUtil.doClick(element3);
			WebElement element4 = elUtil.waitForElementPresence(DataItemTextLong, 5);
			elUtil.doClick(element4);	
		}
	}
	
	public void setDataItemDesc(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='descDataitem']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickNewDataItemSave() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='addNewDataItem']"), 5);
		elUtil.doClick(element1);
	}
	
	public void clickNewDataItemCancel() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='CancelDataitemId']"), 5);
		elUtil.doClick(element1);
	}
	
	
	
	

}
