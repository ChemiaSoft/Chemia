package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class TemplateSectionsPage extends BasePage {

	
	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public TemplateSectionsPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);	
	}
	//Header
	
	public void setSearchSection(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='filterSectionNameSearchInput']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	public void clickFirstResultCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='sectiondataSourceTable_']/tbody/tr[1]/td[1]/mat-checkbox"), 5);
		elUtil.doClick(element);
	}
	public void clickSectionRemove() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='removeButtonsId_removeTemplateSection']"), 5);
		elUtil.doClick(element);
	}
	public void clickYes() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Yes']"), 5));	
	}
	
	@FindBy(xpath="//table[@id='sectiondataSourceTable_']/tbody/tr")
	List<WebElement> sectionSearchResultCount;
	
	public int getSearchResultCount() {
		return sectionSearchResultCount.size();
	}
	
	
	public void clickNewSectionAdd() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addButtonsId_ addNewSection']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	//New Section Header
	public void setSectionName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='newSectionDataTable_']/thead/tr[1]/th[2]/input"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void setUniqueIdentifier(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='newSectionDataTable_']/thead/tr[1]/th[4]/input"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void setSectionType(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='sectionTypeDropDown']"), 5);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='sectionTypeDropDown_list']"), 5);
		elUtil.doSendKeys(element2, text);
		
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='sectionTypeDropDown_0']"), 5);
		elUtil.doClick(element3);		
	}
	
	public void setSectionDesc(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='sectionDescId_01']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	//richText
	public void setSectionHeight(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='updateHeight_']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	//combined param
	public void clickCombinedParamAdd() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addButtonsId_id']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickCombinedParamDataItemDropdown() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-autocomplete[@id='filterDataitemId']//button"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setCombinedParamDataItemResult(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//li[contains(@id,'filterDataitemId_')]//div[text()='"+text+"']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickCombinedParamSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveNewItemId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	//combined datatable
	private By combinedDataTableName = By.xpath("//table[@id='datatableTable_Id']/thead/tr/th[2]/input");
	private By combinedDataTableDesc = By.xpath("//table[@id='datatableTable_Id']/thead/tr/th[4]/textarea");
	private By combinedDataTableDropdownBtn = By.xpath("//p-autocomplete[@id='filterDataitemId_']//button");
	private By combinedDataTableAddBtn = By.xpath("//button[@id='addButtonsId_']");
	private By combinedDataTableSaveBtn = By.xpath("//button[@id='saveNewItem']");
	private By combinedDataTableRelativeWidth = By.xpath("//input[@type='number']");
	private By combinedDataTableMandatoryCheckbox = By.xpath("//table[@id='dataitemid']/tbody/tr[1]/td[6]//input");
	
	public void setCombinedDatatableName(String text) {
		WebElement element = elUtil.waitForElementPresence(combinedDataTableName, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	
	public void setCombinedDatatableDesc(String text) {
		WebElement element = elUtil.waitForElementPresence(combinedDataTableDesc, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickCombinedDataTableAddBtn() {
		WebElement element = elUtil.waitForElementPresence(combinedDataTableAddBtn, 5);
		elUtil.doClick(element);
	}
	
	public void clickCombinedDataTableSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(combinedDataTableSaveBtn, 5);
		elUtil.doClick(element);
	}
	
	public void clickCombinedDatatableDataItemDropdown() {
		WebElement element = elUtil.waitForElementPresence(combinedDataTableDropdownBtn, 5);
		elUtil.doClick(element);
	}
	
	public void setCombinedDataTableDataItemResult(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//li[contains(@id,'filterDataitemId_')]//div[text()='"+text+"']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setCombinedDatatableRelativeWidth(String text) {
		WebElement element = elUtil.waitForElementPresence(combinedDataTableRelativeWidth, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickCombinedDatatableMandatory() {
		WebElement element = elUtil.waitForElementPresence(combinedDataTableMandatoryCheckbox, 5);
		elUtil.doClick(element);
	}
	
	//standpreparation
	public void setStandardPreparationHeight(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='sectionDescription_id']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	
	//dataTable
	public void setDatatableName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='sectionDataInput_']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	
	public void setDatatableDesc(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='dataTableDescTextArea']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickDatatableDataItemAdd() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addButtonsId']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickDatatableDataItemDropdownBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-autocomplete[@id='dataItemNameId_filterDataitem']//button"), 5);
		elUtil.doClick(element);
	}
	
	public void clickDatatableDataItemDropdownResult(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//li[contains(@id,'dataItemNameId_filterDataitem')]//div[text()='"+text+"']"), 5);
		elUtil.doClick(element);
	}
	
	public void setDatatableRelativeWidth() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='addDataItem_number']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickDatatableMandatory() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataiemid']/tbody/tr/td[6]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickDatatableSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveNewItemId']"), 5);
		elUtil.doClick(element);
	}
	//params
	public void clickParamAddBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addButtonsId_']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickParamDataItemDropdown() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dataiemid']/tbody/tr[1]//p-autocomplete//button"), 5);
		elUtil.doClick(element);
	}
	public void clickParamDataItemDropdownResult(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//li[@aria-label='"+text+"']"), 5);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	public void clickParamSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveid_']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickNewParamAdd() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addItemPopup']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setParamNewDataItemName(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@id='dataitemnameId']"), 5),text);
	}
	public void setParamNewDataItemType(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//p-select[@id='dataTypeId']"), 2));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='"+text+"']"), 5));
	}
	public void clickParamNewDataItemSubmit() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='saveDataitemId']"), 2));
	}
	
	//embedded excel
	public void clickEmbeddedAddIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='formFileLgExcelId']/mat-icon"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setEmbeddedFile(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='formFileLgExcelId']/mat-icon//input"), 5);
		elUtil.doSendFilePath(element, text);
	}
	
	public void uploadEmbeddedExcel(String filePath) throws Exception {
		elUtil.Uploadfile(filePath);
	}
	
	//footer
	public void clickNewSectionSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateSectionDataSaveId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickNewSectionBack() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='editSectionDataBack_Id']"),20);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickNewSectionCancel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='cancel_btn_']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	
	

}
