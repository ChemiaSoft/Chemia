package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class TestGroupPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public TestGroupPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

	@FindBy(xpath = "//button[@id='addButtonsId']")
	private WebElement addAtrButton;
	
	@FindBy(xpath = "//table[@id='configurationService_Table']/tbody/tr[1]//mat-icon")
	private WebElement firstResultAccordionIcon;
	
	@FindBy(xpath="//table[@id='configurationService_Table']/tbody/tr[2]//mat-icon[@id='showTestDialogId']")
	private WebElement testDetailsAddIcon;

	
	public void setTestGroupSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//Input[@id='searchInput_a']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickAddTestGroupIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='addTestGroupId']"), 5);
		elUtil.doClick(element);
	}
	public void clickTestGroupSaveIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='saveTestGroupId']"), 5);
		elUtil.doClick(element);
	}
	public void clickDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='deleteTestGroupId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	
	public void clickFirstResultCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='configurationService_Table']/tbody/tr[1]//input[@type='checkbox']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickFirstResultAccordian() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='configurationService_Table']/tbody/tr[1]//mat-icon"), 5);
		elUtil.doClick(element);
	}
	
	public void setTestGroupName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='groupNameId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	public void setTestGroupDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='groupDescId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	
	



}
