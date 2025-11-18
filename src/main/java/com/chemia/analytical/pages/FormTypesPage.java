package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class FormTypesPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public FormTypesPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	//add form type pop up
	
	@FindBy(xpath = "//input[@id='analysisTechniqueCodeId']")
	private WebElement formTypeNameInput;
	
	@FindBy(xpath = "//textarea[@id='descriptionId']")
	private WebElement descriptionTextarea;

	@FindBy(xpath="//table[@id='addFormTypeFlagTable']/tr[3]/td[1]/mat-checkbox")
	private WebElement addMandateCertificateCheckbox;
	
	@FindBy(xpath="//table[@id='addFormTypeFlagTable']/tr[3]/td[2]/mat-checkbox")
	private WebElement addMandateBatchNumberCheckbox;
	
	@FindBy(xpath="//table[@id='addFormTypeFlagTable']/tr[4]/td[1]/mat-checkbox")
	private WebElement addMandateQaSubmissionCheckbox;
	
	@FindBy(xpath="//table[@id='addFormTypeFlagTable']/tr[4]/td[2]/mat-checkbox")
	private WebElement addMandateSampleQuantityCheckbox;
	
	@FindBy(xpath = "//button[@id='saveDataitemId']")
	private WebElement addFormTypeSaveButton;
	
	@FindBy(xpath = "//button[@id='CancelDataitemId']")
	private WebElement addFormTypeCancelButton;
	
	//form type configuration
	
	@FindBy(xpath = "//button[@id='cancelSaveId']")
	private WebElement ConfigCancelButton;
	
	
	
	
	//form attributes
	
	@FindBy(xpath = "//button[@id='editRoleId']")
	private WebElement formAttributeEditButton;
	
	@FindBy(xpath = "//button[@id='deactivateRoleId']")
	private WebElement formAttributeRemoveButton;
	
	//select attributes popup
	

	
	@FindBy(xpath = "//button[@id='saveAttributes_btn']")
	private WebElement selectAttributeSaveButton;
	
	@FindBy(xpath = "//button[@id='saveAttributes_btn']/following-sibling::button")
	private WebElement selectAttributeCancelButton;
	
	//test group
	@FindBy(xpath = "//p-select[@id='selectedTestGroup_Id']")
	private WebElement testGroupDropdownContainer;
	
	@FindBy(xpath = "//input[@aria-owns='selectedTestGroup_Id_list']")
	private WebElement testGroupSearchInput;
	
	@FindBy(xpath = "//li[@id='selectedTestGroup_Id_0']")
	private WebElement firstResultTestGroup;
	
	@FindBy(xpath = "//button[@id='addTestGroupid']")
	private WebElement testGroupAddButton;
	
	@FindBy(xpath = "//div[contains(@class,'p-toast-detail')]")
	private WebElement confirmationMessage;

	public String getConfirmationMessage() {
		WebElement element = elUtil.waitForElementVisible(confirmationMessage, 3);
		return elUtil.doGetElementText(element);
	}

	public boolean isUrlContains(String name) {
		boolean result = elUtil.waitForUrlContains(name, 5);
		return result;
	}

	public void clickNewFormTypeAdd() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addformtypeId']"), 5);
		elUtil.doClick(element);
	}
	
	public void setFormType(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='formTypeSelectedId']"), 5);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='formTypeSelectedId_list']"), 5);
		elUtil.doSendKeys(element2, text);
		
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='formTypeSelectedId_0']"), 5);
		elUtil.doClick(element3);
		
	}
	
	public void setFormTypeFirstResult() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='formTypeSelectedId']"), 5);
		elUtil.doClick(element);
		
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='formTypeSelectedId_1']"), 5);
		elUtil.doClick(element1);
		
	}
	
	public boolean isFormTypeDisplayed(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='formTypeSelectedId']"), 5);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='formTypeSelectedId_list']"), 5);
		elUtil.doSendKeys(element2, text);
		
		return elUtil.isElementDisplayed(By.xpath("//li[@id='formTypeSelectedId_0']"));
		
	}
	
	//Disable
	public void clickDisableEnable() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='disableenableid']"), 5);
		elUtil.doClick(element);
	}
	
	//Disable Enable Popup
	public void setDisableFormFilter(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='performSearch_input']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickFormDisableEnable() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='dashBoardExpTD']/tbody/tr[1]/td[2]//button"), 5);
		elUtil.doClick(element);	
	}
	public void closePopup() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[contains(@class,'p-dialog-close-button')]"), 5);
		elUtil.doClick(element);
	}
	
	
	
	//form creation popup
	public void setNewFormTypeName(String text) {
		WebElement element = elUtil.waitForElementVisible(formTypeNameInput, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void setNewFormTypeDescription(String text) {
		WebElement element = elUtil.waitForElementVisible(descriptionTextarea, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void checkMandateBatchNumber() {
		WebElement element = elUtil.waitForElementVisible(addMandateBatchNumberCheckbox, 5);
		elUtil.doClick(element);
	}
	
	public void clickNewFormTypeSave() {
		WebElement element = elUtil.waitForElementVisible(addFormTypeSaveButton, 5);
		elUtil.doClick(element);
	}
	
	public void clickNewFormTypeCancel() {
		WebElement element = elUtil.waitForElementVisible(addFormTypeCancelButton, 5);
		elUtil.doClick(element);
	}
	//form type configuration
	public void clickFormTypeConfigEdit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='editFormTypeId']"), 10);
		elUtil.doClick(element);
	}
	
	public void checkConfigMandateBatchNumber() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formtypeconfig_Table']/tr/td[3]/mat-checkbox"), 10);
		elUtil.doClick(element);
	}
	
	public void clickConfigSaveButton() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveFormTypeId']"), 10);
		elUtil.doClick(element);
	}
	
	//form attribute
	
	public void clickFormAttributeAdd() throws InterruptedException {
		Thread.sleep(500);
		By xPath = By.xpath("//button[@id='addRoleId']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	public void setSearchAttributePopup(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='applyFilterInput']"), 10);
		elUtil.doSendKeys(element, text);
	}
	
	@FindBy(xpath="//table[@id='addAttributeFlag_Table']/tbody/tr")
	private List <WebElement> attributeCount;
	public int getAttributeCount() throws InterruptedException {
		Thread.sleep(500);
		return attributeCount.size();
	}
	
	
	public void checkFirstResultAttribute() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='addAttributeFlag_Table']/tbody/tr[1]/td/mat-checkbox[1]"), 5);
		elUtil.doClick(element);
	}
	
	public void clickAttributePopupSave() {
		WebElement element = elUtil.waitForElementVisible(selectAttributeSaveButton, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		
	}
	
	public void clickAttributePopupCancel() {
		WebElement element = elUtil.waitForElementVisible(selectAttributeCancelButton, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		
	}
	
	//test group
	
	public void setTestGroup(String text) {
		WebElement element1 = elUtil.waitForElementVisible(testGroupDropdownContainer, 5);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementVisible(testGroupSearchInput, 5);
		elUtil.doSendKeys(element2, text);
		
		WebElement element3 = elUtil.waitForElementVisible(firstResultTestGroup, 5);
		elUtil.doClick(element3);
		
	}
	
	public void clickTestGroupAdd() {
		WebElement element = elUtil.waitForElementVisible(testGroupAddButton, 5);
		elUtil.doClick(element);
	}
	
	
	
	

}
