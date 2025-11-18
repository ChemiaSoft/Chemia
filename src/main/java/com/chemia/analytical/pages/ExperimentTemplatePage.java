package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class ExperimentTemplatePage extends BasePage{

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public ExperimentTemplatePage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	//Main Page
	public void setHeaderTemplateName(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='selectTemplateName']"), 5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='selectTemplateName_list']"), 5),text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='selectTemplateName_0']"), 5));
	}
	public void clickDisplayAllVersions() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='showSelectedTemplateData_btn']/parent::td/preceding::td[1]//input"), 5);
		elUtil.doClick(element);
		
	}
	public void clickGo() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='showSelectedTemplateData_btn']"), 5);
		elUtil.doClick(element);
	}
	
	@FindBy(xpath="//table[@id='templateDataSourceTable']/tbody/tr")
	private List <WebElement> templatesCount;
	public int getTemplatesCount() throws InterruptedException {
		Thread.sleep(1000);
		return templatesCount.size();
	}
	public void setFilterTemplateName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='filterTemplateNamehInput']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public String getFilterTemplateFirstResultText() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='templateDataSourceTable']/tbody/tr[1]/td[2]//a"), 5);
		return elUtil.doGetElementText(element);
	}
	public void clickTemplateFirstResultCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='templateDataSourceTable']/tbody/tr[1]/td[1]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickFirstResultLink() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='templateDataSourceTable']/tbody/tr[1]/td[2]//a"), 5);
		elUtil.doClick(element);
	}
	
	public void clickRemove() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='removeButtonsId_']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickRemoveConfirmYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Yes']"), 5);
		elUtil.doClick(element);
	}
	public void clickRemoveConfirmNo() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='No']"), 5);
		elUtil.doClick(element);
	}
	
	
	public void clickAddTemplateBtn() {
		By xPath = By.xpath("//button[@id='addButtonsId_navigateToCreateExperimentTemplate']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setTemplateName(String text) {
		By xPath = By.xpath("//table[@id='templatesummaryTable']/tr[1]/td/input");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	
	public void setTemplateDesc(String text) {
		By xPath = By.xpath("//textarea[@id='templateDescriptionTextArea']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickAddSectionBtn() {
		By xPath = By.xpath("//button[@id='addButtonsId']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	public void setFirstSection(int index) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//table[@id='manufacturingFormula']/tbody/tr["+index+"]/td[3]//p-select[@id='projectCodeIdsectionName']"), 5));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='projectCodeIdsectionName_1']"), 5));
	}
	
	public void setSection(String sectionName,int index) {
		By xPath1 = By.xpath("//table[@id='manufacturingFormula']/tbody/tr["+index+"]/td[3]//p-select[@id='projectCodeIdsectionName']");
		WebElement element1 = elUtil.waitForElementPresence(xPath1, 5);
		elUtil.doClick(element1);
		
		By xPath2 = By.xpath("//input[@aria-owns='projectCodeIdsectionName_list']");
		WebElement element2 = elUtil.waitForElementPresence(xPath2, 5);
		elUtil.doSendKeys(element2, sectionName);
		
		By xPath3 = By.xpath("//li[@id='projectCodeIdsectionName_0']");
		WebElement element3 = elUtil.waitForElementPresence(xPath3, 5);
		elUtil.doClick(element3);
		
	}
	
	public void clickSave() {
		By xPath = By.xpath("//button[@id='persistExperimentTemplateId']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	public void clickSubmit() {
		By xPath = By.xpath("//button[@id='confirmSubmitTemplate']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	public void clickBack() {
		By xPath = By.xpath("//button[@id='saveidTemplateBean']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	//confirmation pop up
	public void clickConfirmationYes() {
		By xPath = By.xpath("//button[@id='submitForApproval_btn']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	//clone template
	public void clickCloneTemplate() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveidcloneDialog']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setCloneTemplateName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='clonedTemplateNameInput']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setCloneTemplateDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='clonedTemplateDesc']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickClone() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_cloneTemplate']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public String getPopupMessage() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-dialog-content')]//h4[1]"), 5);
		return elUtil.doGetElementText(element);
	}
	public void clickNavigateToTemplateYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='navigateToClonedTemplate']"), 5);
		elUtil.doClick(element);
	}
	public void clickNavigateToTemplateNo() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='confirmFlag_Id']"), 5);
		elUtil.doClick(element);
	}
	
	//New Version
	
	public void clickNewVersion() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='newVersionId_']"), 5);
		elUtil.doClick(element);
	}
	
	@FindBy(xpath="//table[@id='manufacturingFormula']/tbody/tr")
	private List <WebElement> sections;
	public int getSectionsCount() {
		return sections.size();
	}
	
	public void clickSectionCheckbox(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='manufacturingFormula']/tbody/tr["+index+"]/td[1]//input"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickIncudeInCloningCheckbox(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='manufacturingFormula']/tbody/tr["+index+"]/td[6]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickSectionEdit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='editButtonsId']"), 5);
		elUtil.doClick(element);
	}
	public void clickSectionSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveEditedSection']"), 5);
		elUtil.doClick(element);
	}
	public void clickNewVersionSave() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveNewVersionTemplate']"), 5);
		elUtil.doClick(element);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	

}
