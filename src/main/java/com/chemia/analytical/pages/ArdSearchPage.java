package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;

public class ArdSearchPage extends BasePage {

	private ElementUtils elUtil;
	//private JavascriptUtils jsUtil;
	public ArdSearchPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		//jsUtil = new JavascriptUtils(driver);
	}
	
	public void clickSearchType(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-radio-group[@role='radiogroup']//label[normalize-space()='"+text+"']"),10));
	}
	//Project Search
	public void setProjectCode(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='selectedProjectIdID']"),5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='selectedProjectIdID_list']"),5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='selectedProjectIdID_0']"),5));
	}
	public void setProductCode(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='productNameListId']"),5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='productNameListId_list']"),5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='productNameListId_0']"),5));
	}
	public void setProjectStatus(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='projectStatusId']"),5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='projectStatusId_list']"),5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='projectStatusId_0']"),5));
	}
	public void setCreatedBy(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='createdByListId']"),5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='createdByListId_list']"),5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='createdByListId_0']"),5));
	}
	public void clickSearch() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='searchProject']"),5));
	}
	public void getTitleCount() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//div[@class='panelTitle']/p"),5));	
	}
	
	@FindBy(xpath="//table[@id='ExampleMaterialTable']/tbody/tr")
	private List <WebElement> projectSearchTableResultCount;
	public int getProjectSearchTableResultCount() throws InterruptedException {
		Thread.sleep(500);
		return projectSearchTableResultCount.size();
	}
	
	//General Search
	public void setGeneralSearchInput() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//input[@id='inputTextValueId']"),5));
	}
	public void clickGeneralSearchBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='generalSearchId']"),5));
	}
	public void clickGeneralSearchProjectDetailsAccordian(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-panel-title[contains(text(),'Project Details')]"),5));
	}
	@FindBy(xpath="//table[@id='ExampleMaterialTable']/tbody/tr")
	private List <WebElement> genSearchProjectDetailsTableResCount;
	public int getGenSearchProjectDetailsTableResultCount() throws InterruptedException {
		Thread.sleep(500);
		return genSearchProjectDetailsTableResCount.size();
	}
	
	public void clickGeneralSearchNotebookDetailsAccordian(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-panel-title[contains(text(),'Notebook Details')]"),5));
	}
	@FindBy(xpath="//table[@id='notebooktListDataSourceTable']/tbody/tr")
	private List <WebElement> genSearchNbDetailsTableResCount;
	public int getGenSearchNotebookDetailsTableResultCount() throws InterruptedException {
		Thread.sleep(500);
		return genSearchNbDetailsTableResCount.size();
	}
	
	public void clickGeneralSearchExperimentDetailsAccordian(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-panel-title[contains(text(),'Experiment Details')]"),5));
	}
	/*
	@FindBy(xpath="//table[@id='notebooktListDataSourceTable']/tbody/tr")
	private List <WebElement> genSearchExDetailsTableResCount;
	public int getGenSearchExperimentDetailsTableResultCount() throws InterruptedException {
		Thread.sleep(500);
		return genSearchNbDetailsTableResCount.size();
	}
	*/
	
	
	//Form Search
	@FindBy(xpath="//table[@id='expdatatable']/tbody/tr")
	private List <WebElement> formSearchTableResultCount;
	public int getFormSearchTableResultCount() throws InterruptedException {
		Thread.sleep(500);
		return formSearchTableResultCount.size();
	}

	
	
	
}
