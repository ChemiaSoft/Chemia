package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class MyAtrPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public MyAtrPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	// form type popup

	@FindBy(xpath = "//div[contains(@class,'p-dialog-header')]/span[normalize-space()='Form Type']")
	private WebElement formTypePopupTitle;

	// atr form pop up
	
	@FindBy(xpath = "//input[@id='summaryDataProduct_productName']")
	private WebElement productNameInput;
	
	@FindBy(xpath = "//th[@id='formtypeId']/following-sibling::td[1]/mat-label")
	private WebElement atrPopupFormTypeLabel;

	// attribute
	@FindBy(xpath = "//table[@id='formAttributeTable']/tbody/tr")
	private List <WebElement> attrCount;

	// new attribute add pop up
	
	@FindBy(xpath = "//input[@id='attributeNameInputId']")
	private WebElement newAttributeNameInput;

	@FindBy(xpath = "//p-select[@id='formTypeId_selectedType']")
	private WebElement newAttributeTypeDropdownContainer;

	@FindBy(xpath = "//input[@aria-owns='formTypeId_selectedType_list']")
	private WebElement newAttributeTypeInput;

	@FindBy(xpath = "//li[@id='formTypeId_selectedType_0']")
	private WebElement firstResultNewAttributeType;

	@FindBy(xpath = "//input[@id='selectedTypeInput']")
	private WebElement newAttributeValue;


	@FindBy(xpath = "//button[@id='cancelbtn']")
	private WebElement newAttributeCancelButton;
	
	
	
	@FindBy(xpath = "//table[@id='sampleDatasourceTable_']/tbody/tr[1]/td[1]/mat-checkbox")
	private WebElement sampleDetailsCheckbox;
	

	// sample details popup
	
	@FindBy(xpath="//span[contains(@class,'p-dialog-title') and  normalize-space()='Add Sample']")
	private WebElement addSampleDetailsPopupTitle;
	
	// confirm attachment remove pop up
	
	//private By attachmentRemoveTitle= By.xpath("//span[normalize-space()='Confirm Attachment Remove']");
	

	// atr form footer
	@FindBy(xpath = "//button[@id='saveATRForm_btn']")
	private WebElement atrFormSaveButton;

	@FindBy(xpath = "//button[@id='validateAtrForm_btn']")
	private WebElement atrFormSubmitButton;

	// submit form pop up
	@FindBy(xpath = "//div[contains(@class,'p-dialog-header')]/span[normalize-space()='Submit Form']")
	private WebElement submitFormPopupTitle;

	@FindBy(xpath = "//div[@id='verList_teamLeadList']")
	private WebElement selectTeamDropdownContainer;

	@FindBy(xpath = "//input[@aria-owns='verList_teamLeadList_list']")
	private WebElement selectTeamDropdownInput;

	@FindBy(xpath = "//li[@id='verList_teamLeadList_0']")
	private WebElement firstResultTeam;

	@FindBy(xpath = "//input[@id='testdetailServicepassword']")
	private WebElement submitFormPasswordInput;

	@FindBy(xpath = "//button[@id='save_submitForm']")
	private WebElement submitFormSubmitButton;

	@FindBy(xpath = "//button[@id='cancel_cancelSubmit']")
	private WebElement submitFormCancelButton;


	public void clickPopupCancel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[contains(@class,'p-dialog-close-button')]"), 5);
		elUtil.doClick(element);
	}
	
	public void clickPopupCancel(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'"+text+"')]/following::button[contains(@class,'p-dialog-close-button')]"), 5);
		elUtil.doClick(element);
	}

	public String getConfirmationMessageD() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-toast-detail')]"), 15);
		return elUtil.doGetElementText(element);
	}
	public String getConfirmationMessageS() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-toast-summary')]"), 15);
		return elUtil.doGetElementText(element);
	}
	public void clickConfirmationClose() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@aria-label='Close']"), 3);
		elUtil.doClick(element);
	}

	public boolean isUrlContains(String name) {
		boolean result = elUtil.waitForUrlContains(name, 3);
		return result;
	}
	//Atr form Page
	public void setSearchAtrFormInput(String text) throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='filterATRFormNoSearchInput']"),5);
		elUtil.doSendKeys(element, text);
	}
	public String getFirstResultAtrStatus() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='standaloneATRTable']/tbody/tr[1]/td[8]/mat-label"), 5);
		return elUtil.doGetElementText(element);
	}
	public void clickFirstResultAtrLink(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='standaloneATRTable']/tbody/tr[1]/td[2]/a[contains(text(),'"+text+"')]"), 15);
		elUtil.doClick(element);
	}
	public void clickResultAtrLink() {
		By xPath = By.xpath("//a[@id='loadATRFormID']");
		WebElement element = elUtil.waitForElementPresence(xPath,15);
		elUtil.doClick(element);	
	}
	public void clickFirstResultAtrCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='standaloneATRTable']/tbody/tr[1]/td[1]//input"), 15);
		elUtil.doClick(element);
	}
	public void clickWithdrawBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateWithdrawForm_btn']"), 3);
		elUtil.doClick(element);
	}
	public void setWithdrawRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='remarksTextarea']"), 3);
		elUtil.doSendKeys(element,text);
	}
	public void setRemarksPassowrd(String pwd) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='passwordInput']"), 3);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element,pwd);
	}
	public void clickRemarkSubmitBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='withdrawATRForm_btn']"), 3);
		elUtil.doClick(element);
	}
	public void clickNewAtr() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='newAtrPopup_btn']"), 3);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	//Atr form type popup
	public void setFormType(String text) {
		By xpath =  By.xpath("//p-select[@id='formTypeId_Dropdown']");
		WebElement element = elUtil.waitForElementPresence(xpath, 3);
		elUtil.doClick(element);

		By xPath1 = By.xpath("//input[@aria-owns='formTypeId_Dropdown_list']");
		WebElement element1 = elUtil.waitForElementPresence(xPath1, 3);
		elUtil.doSendKeys(element1, text);
		
		By xPath2 = By.xpath("//li[@id='formTypeId_Dropdown_0']");
		WebElement element2 = elUtil.waitForElementPresence(xPath2, 2);
		elUtil.doClick(element2);
	}

	public String getFormDropdownLabel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='formTypeId_Dropdown']/span"), 3);
		return elUtil.doGetElementText(element);
		
	}
	public void clickFormTypeSubmit() throws InterruptedException {
		WebElement element = elUtil.waitForElementClickable(By.xpath("//button[@id='add-button']"), 3);
		elUtil.doClick(element);
	}

	// atr form popup
	//summary
	public String getAtrFormNumber(String text) throws InterruptedException {
		By xPath = By.xpath("//table[@id='summaryTable_id']//th[contains(text(),'"+text+"')]/following::td[1]/mat-label");
		WebElement element = elUtil.waitForElementPresence(xPath,10);
		jsUtil.scrollIntoView(element);
		return elUtil.doGetElementText(element);
	}
	
	public void setProjectCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='projectCodeId']//input"), 3);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text+Keys.ENTER);
	}
	
	public String getProjectCode() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='projectCodeId']//input"), 3);
		return jsUtil.doGetText(element);
	}
	
	public void setProductName(String text) {
		WebElement element = elUtil.waitForElementVisible(productNameInput, 3);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	
	public String getProductName() {
		WebElement element = elUtil.waitForElementVisible(productNameInput, 3);
		return jsUtil.doGetText(element);
	}

	public void setReportType(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='formTypeId']"), 3);
		elUtil.doClick(element);
		
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='formTypeId_list']"), 3);
		elUtil.doSendKeys(element1, text);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='formTypeId_0']"), 3);
		elUtil.doClick(element2);
	}
	
	public void clickMandateCertificationEditIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='editMandCertiId']"), 5);
		elUtil.doClick(element);
	}
	public void clickMandateCertificationCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[@id='certiId']/following::td[1]//input"), 5);
		elUtil.doClick(element);
	}
	public void clickMandateCertificationSaveIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='saveMandCerti']"), 5);
		elUtil.doClick(element);
	}
	
	
	public String getNewAtrPopupFormTypeLabel() {
		WebElement element = elUtil.waitForElementVisible(atrPopupFormTypeLabel, 3);
		jsUtil.scrollIntoView(element);
		return elUtil.doGetElementText(element);
	}

	public void setFormRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[@id='remarksId']/parent::tr//textarea[@id='deptDescId_']"), 3);
		elUtil.doSendKeys(element, text);
	}
	public String getFormStatus() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[normalize-space()='Status' and @id='reqNameId']/following::td[1]/mat-label"), 3);
		jsUtil.scrollIntoView(element);
		return elUtil.doGetElementText(element);
	}
	
	public String getFormRemarks() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[@id='remarksId']/parent::tr//textarea[@id='deptDescId_']"), 3);
		return jsUtil.doGetText(element);
	}
	public void setObjectives(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[@id='objectiveId']//..//textarea"), 3);
		elUtil.doSendKeys(element, text);
	}
	public String getObjectives() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[@id='objectiveId']//..//textarea"), 3);
		return jsUtil.doGetText(element);
	}
	
	//form attribute
	public void clickAttributeAddIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='addAttributesId']"), 3);
		elUtil.doClick(element);
	}
	public void setAttributeDate(String date) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='inputtext_attributeValueID']"), 3);
		elUtil.doSendKeys(element, date);
	}
	public void setAttributeValue(String type,String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formAttributeTable']/tbody//mat-label[normalize-space()='"+type+"']/following::td[1]//input"), 3);
		elUtil.doSendKeys(element, text);	
	}
	public String getAttributeValue(String type) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formAttributeTable']/tbody//mat-label[normalize-space()='"+type+"']/following::td[1]//input"), 3);
		return jsUtil.doGetText(element);
	}
	public String getAttributeDate() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='inputtext_attributeValueID']"), 3);
		return jsUtil.doGetText(element);
	}
	public void setAttributeNumber(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formAttributeTable']/tbody/tr[2]/td[3]//input"), 3);
		elUtil.doSendKeys(element, text);
	}
	public String getAttributeNumber() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formAttributeTable']/tbody/tr[2]/td[3]//input"), 3);
		return jsUtil.doGetText(element);
	}
	public void setAttributeText(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formAttributeTable']/tbody/tr[1]/td[3]//input"), 3);
		elUtil.doSendKeys(element, text);
	}
	public String getAttributeText() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formAttributeTable']/tbody/tr[1]/td[3]//input"), 3);
		return jsUtil.doGetText(element);
	}
	
	public int getAttrCount() {
		return attrCount.size();
	}
	//new form attribute pop up
	public void setNewAttributeName(String text) {
		WebElement element = elUtil.waitForElementVisible(newAttributeNameInput, 3);
		elUtil.doSendKeys(element, text);
	}
	public void setNewAttributeFormType(String text) {
		WebElement element1 = elUtil.waitForElementVisible(newAttributeTypeDropdownContainer, 3);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementVisible(newAttributeTypeInput, 3);
		elUtil.doSendKeys(element2, text);
		
		WebElement element3 = elUtil.waitForElementVisible(firstResultNewAttributeType, 3);
		elUtil.doClick(element3);
	}
	public void setNewAttributeValue(String text) {
		WebElement element = elUtil.waitForElementVisible(newAttributeValue, 3);
		elUtil.doSendKeys(element, text);
	}
	public void clickNewAttributeSubmit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveAttribute_btn']"), 3);
		elUtil.doClick(element);
	}
	public void clickAttributeDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='formAttributeTable']//mat-icon[@id='removeAttributeId']"), 3);
		elUtil.doClick(element);
	}
	
	//sample details
	public void clickSampleDetailsCheckbox() {
		WebElement element = elUtil.waitForElementVisible(sampleDetailsCheckbox, 3);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickSampleAddIcon(){
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//div[@id='sampledetails_experiment']//mat-icon"), 5);
		jsUtil.scrollIntoView(element1);
		jsUtil.doJsClick(element1);
	}
	public void clickSampleDetailsCloseIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='cancelSampleId_CancelSample']"), 3);
		elUtil.doClick(element);
	}
	
	public void clickSampleDetailsEditIcon() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//div[@id='sampledetails_experiment']/mat-icon[@id='editSample_ID']"), 2);
		elUtil.doClick(element1);
	}
	
	public void clickSampleDetailsDeleteIcon() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//div[@id='sampledetails_experiment']/mat-icon[normalize-space()='delete']"), 2);
		elUtil.doClick(element1);
	}
	
	public void clickSampleDetailsCancelIcon() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//div[@id='sampledetails_experiment']/mat-icon[@id='cancelSampleId_CancelSample']"), 2);
		elUtil.doClick(element1);
	}
	
	//sample details edit popup
	
	@FindBy(xpath = "//table[@id='sampleDatasourceTable_']/tbody/tr")
	private List <WebElement> sampleDetailsCount;
	public int getSampleDetailsCount() {
		return sampleDetailsCount.size();
	}
	
	//sample details popup
	
	public boolean isAddSamplePopupDisplayed() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='inputtext_sampleCode']"), 3);
		return elUtil.isElementDisplayed(element);
	}
	
	public void setSampleCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='inputtext_sampleCode']"), 3);
		elUtil.doSendKeys(element, text);
	}

	public void setSampleType(String text) throws InterruptedException {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='sampleTypeId_List']//chevrondownicon"), 3);
		elUtil.doClick(element1);
		Thread.sleep(500);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='sampleTypeId_List_list']"), 3);
		elUtil.doSendKeys(element2, text);
		Thread.sleep(500);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='sampleTypeId_List_0']"), 3);
		elUtil.doClick(element3);

	}

	public void setSampleBatchNumber(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='inputtext_batchNoId']"), 3);
		elUtil.doClick(element);
		elUtil.doSendKeys(element, text);
	}

	public void setSampleQuantity(String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='inputtext_quantity']"), 3);
		elUtil.doSendKeys(element, text);
		Thread.sleep(1000);
	}

	public void setSampleQuantityUom(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='formControlNameDropdown_uomList']"), 3);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@aria-label='"+text+"']"), 3);
		jsUtil.scrollIntoView(element2);
		elUtil.doClick(element2);
	}
	
	public void clickSampleSave() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='savesample_btn']"), 3);
		elUtil.doClick(element1); 
	 }
	
	public void setSampleDesc(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='inputtext_sampledescription']"), 3);
		elUtil.doSendKeys(element, text);
	}
	
	// add test details
	//private By testDetailsAddTestGroupIcon = By.xpath("//table[@id='sampleDatasourceTable_']//mat-icon[@id='loadTestGroupList_icon']");

	public void clickAddTestIcon() {
		By xPath = By.xpath("//table[@id='sampleDatasourceTable_']//mat-icon[@id='addTest_icon']");
		WebElement element1 = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element1);
	}
	
	public void setTestDetailsTestType(int index, String text) {
		By xPath1 = By.xpath("//table[@id='atrtestTable_Id']/tbody/tr["+index+"]/td[2]//p-select[@id='loadTestSubTypeId']");
		WebElement element1 = elUtil.waitForElementPresence(xPath1, 5);
		jsUtil.scrollIntoView(element1);
		elUtil.doClick(element1);
		
		By xPath2 = By.xpath("//input[@aria-owns='loadTestSubTypeId_list']");
		WebElement element2 = elUtil.waitForElementPresence(xPath2, 5);
		elUtil.doSendKeys(element2, text);
		
		By xPath3 = By.xpath("//li[@id='loadTestSubTypeId_0']");
		WebElement element3 = elUtil.waitForElementPresence(xPath3, 5);
		elUtil.doClick(element3);
		
	}
	public void setTestDetailsTestSubType(int index, String text) {
		By xPath1 = By.xpath("//table[@id='atrtestTable_Id']/tbody/tr["+index+"]/td[3]//p-select[@id='getATRTestDataType_Id']");
		WebElement element1 = elUtil.waitForElementPresence(xPath1, 5);
		elUtil.doClick(element1);
		
		By xPath2 = By.xpath("//input[@aria-owns='getATRTestDataType_Id_list']");
		WebElement element2 = elUtil.waitForElementPresence(xPath2, 5);
		elUtil.doSendKeys(element2, text);
		
		By xPath3 = By.xpath("//li[@id='getATRTestDataType_Id_0']");
		WebElement element3 = elUtil.waitForElementPresence(xPath3, 5);
		elUtil.doClick(element3);
		
	}
	
	public void setTestDetailsQuantity(int index,String text) {
		By xPath = By.xpath("//table[@id='atrtestTable_Id']/tbody/tr["+index+"]/td[4]//input");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void setTestDetailsPriority(int index,String text) {
		By xPath = By.xpath("//table[@id='atrtestTable_Id']/tbody/tr["+index+"]/td[5]//p-select[@id='priorityId_priId']");
		WebElement element1 = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element1);
		
		By xPath1 = By.xpath("//ul[@id='priorityId_priId_list']//li/span[contains(text(),'"+text+"')]");
		WebElement element2 = elUtil.waitForElementPresence(xPath1, 5);
		elUtil.doClick(element2);
		
	}
	public void setTestRemarks(int index,String text) {
		WebElement element1 = elUtil.waitForElementPresence( By.xpath("//table[@id='atrtestTable_Id']/tbody/tr["+index+"]/td[7]/input"), 5);
		elUtil.doSendKeys(element1, text);
	}
	
	
	public void setTeamName(int index,String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//table[@id='atrtestTable_Id']/tbody/tr["+index+"]/td[8]//p-select[@id='sampleQtyUomId_atrTlId']"), 5);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='sampleQtyUomId_atrTlId_list']"), 5);
		elUtil.doSendKeys(element2, text);
		
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='sampleQtyUomId_atrTlId_0']"),5);
		elUtil.doClick(element3);
	}
	
	public void clickSaveTestIcon() {
		By xPath = By.xpath("//table[@id='sampleDatasourceTable_']//mat-icon[@id='saveTestId_']");
		WebElement element1 = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element1); 
	}
	
	public void clickFirstTestCheckBox() {
		By xPath = By.xpath("//input[@id='testSelect_onRowClick-input']");
		WebElement element1 = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element1); 
	}
	
	public void clickDeleteTestIcon() {
		By xPath = By.xpath("//table[@id='sampleDatasourceTable_']//mat-icon[@id='deleteTest_']");
		WebElement element1 = elUtil.waitForElementPresence(xPath, 15);
		elUtil.doClick(element1); 
	}
	
	//Test Process
	public void clickTestProcessActionIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='atrtestTable_Id']/tbody/tr[1]//mat-icon[@id='arrowDropDownCcircleId_']"), 20);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickTestProcessActionIcon2() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='atrtestTable_Id']/tbody/tr[3]//mat-icon[@id='arrowDropDownCcircleId_']"), 20);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickTestProcessAcceptOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='loadReportActionId_b']"), 20);
		elUtil.doClick(element);
	}
	public void clickTestProcessEnhanReqOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='loadReportActionId_']"), 20);
		elUtil.doClick(element);
	}
	public void clickViewTestReportOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='viewreportId_e']"), 20);
		elUtil.doClick(element);
	}
	
	public void clickTestProcessEnhanReqBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_testReportAction' and normalize-space()='Request Enhancement']"), 15);
		elUtil.doClick(element);
	}
	public void clickTestProcessUnsatisfactoryOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='loadReportActionId_C']"), 20);
		elUtil.doClick(element);
	}
	public void clickTestProcessUnsatisfactoryOkBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_testReportAction']"), 20);
		elUtil.doClick(element);
	}
	public void setTestProcessRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='deptDescId_actionRemarks']"), 20);
		elUtil.doSendKeys(element, text);
	}
	public void clickTestProcessAcceptBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_testReportAction']"), 20);
		elUtil.doClick(element);
	}
	//Status
	public String getTestStatus() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='atrtestTable_Id']/tbody/tr[1]/td[6]/span"), 15);
		return elUtil.doGetElementText(element);
	}
	
	// document upload methods
	public void clickUploadIcon(){
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='upload']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);	
	}
	
	@FindBy(xpath="//table[@id='attachmentId']/tbody/tr")
	List<WebElement> attachmentTableCount;
	public int getAttachmentTableCount() throws InterruptedException {
		Thread.sleep(500);
		return 	attachmentTableCount.size();
	}
//	public int isAttachmentDisplayed() throws InterruptedException {
//		Thread.sleep(500);
//		//return elUtil.isElementDisplayed(By.xpath("//table[@id='attachmentId']/tbody/tr"),2);
//		
//	}
	public String getDocumentAttachName() {
		By xPath= By.xpath("//table[@id='attachmentId']/tbody/tr/td[1]");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
	    return elUtil.doGetElementText(element);
	}
	public String getDocumentAttachDesc() {
		By xPath = By.xpath("//table[@id='attachmentId']/tbody/tr/td[2]");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
	    return elUtil.doGetElementText(element);
	}
	public void clickDocumentViewIcon() {
		By xPath = By.xpath("//table[@id='attachmentId']/tbody/tr//mat-icon[normalize-space()='visibility']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	public boolean isViewPopupTitleDisplayed() {
		By xPath = By.xpath("//div[contains(@class,'p-dialog-header')]/span[normalize-space()='File']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		return elUtil.isElementDisplayed(element);
	}
	public void clickDownloadIcon() {
		By xPath = By.xpath("//table[@id='attachmentId']/tbody/tr//mat-icon[normalize-space()='download']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	public void clickDocumentEditIcon() {
		By xPath = By.xpath("//table[@id='attachmentId']/tbody/tr//mat-icon[normalize-space()='edit']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	
	//Attachment popup
	public boolean isEditPopupTitleDisplayed() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-dialog-header')]/span[normalize-space()='Editor']"), 5);
		return elUtil.isElementDisplayed(element);
	}
	public void setEditAttachmentName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='attachNameTableId']//input[@id='attachName_Id']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setEditAttachmentDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='attachNameTableId']//textarea[@id='deptDescId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void clickEditAttachmentSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveEdit_btn']"), 5);
		elUtil.doClick(element);
	}
	public void clickDocumentDeleteIcon() {
		By xPath = By.xpath("//table[@id='attachmentId']/tbody/tr//mat-icon[normalize-space()='delete']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element);
	}
	public void clickDocumentRemoveYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_removeAttachment']"), 5);
		elUtil.doClick(element);
	}
	
	//document pop up
	
	public void setAttachmentName(String text) throws InterruptedException {
		Thread.sleep(2000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//strong[contains(text(),'Attachment Name :')]//..//following-sibling::td//input"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}

	public void setAttachmentType() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='attachmentId']//following-sibling::p-dialog//p-select[@id='formTypeId']//chevrondownicon"), 5);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//span[contains(text(),'Supporting Doc')]"), 5);
		elUtil.doClick(element1);
	}

	public void setDocumentDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='deptDescId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void setAtrDocument(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='upload_btn']//input"), 5);
		elUtil.doSendFilePath(element, text);
	}
	
//	public void clickUploadButton() {
//		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='upload_btn']"), 10);
//		elUtil.doClick(element1);
//	}
	

	public void uploadDocument(String filepath) throws Exception {
		elUtil.Uploadfile(filepath);
	}

	public void clickDocumentSave() throws InterruptedException {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='saveAttachment_btn']"), 5);
		elUtil.doClick(element1);
		Thread.sleep(1500);
	}

	public void clickDocumentCancel() {
		By xPath = By.xpath("//button[@id='closeAttachment_btn']");
		WebElement element1 = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element1);
	}
	//footer
	public void waitForFormWithdrawBtn() {
		elUtil.waitForElementPresence(By.xpath("//button[@id='withdrawBtn']"), 10);
	}
	public void clickAtrFormSubmit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateAtrForm_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickAtrFormSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveATRForm_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickAtrFormLabel() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='generateLabel_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void clickAtrFormClone() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='cloneAtr_btn']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void setCloneProjectCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-autocomplete[@id='selectedProjectCode_Id']"), 5);
		elUtil.doSendKeys(element, text);
	}
	public void setCloneReportType(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//div[@id='reportTypeId_reportTypeList']"), 5));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='reportTypeId_reportTypeList_list']"), 5), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='reportTypeId_reportTypeList_0']"), 5));
	}
	public void clickPopupClone() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='saveprocessCloneATR']"), 5));
	}
	//Withdraw
	public void clickAtrFormWithdraw() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='withdrawBtn']"), 5));	
	}
	
	//submit form popup
	public void setPopupTeamName(String text) {
		By xPath1 = By.xpath("//p-select[@id='verList_teamLeadList']");
		WebElement element1 = elUtil.waitForElementPresence(xPath1, 15);
		elUtil.doClick(element1);
		
		By xPath2 = By.xpath("//input[@aria-owns='verList_teamLeadList_list']");
		WebElement element2 = elUtil.waitForElementPresence(xPath2, 5);
		elUtil.doSendKeys(element2, text);
		
		By xPath3 = By.xpath("//li[@id='verList_teamLeadList_0']");
		WebElement element3 = elUtil.waitForElementPresence(xPath3, 5);
		elUtil.doClick(element3);
		
	}
	
	public void setPassword(String pwd) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='testdetailServicepassword']"), 5);
		elUtil.doSendKeys(element, pwd);
	}
	
	public void clickAtrPopupSubmit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='save_submitForm']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickAtrPopupCancel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='cancel_cancelSubmit']"), 5);
		elUtil.doClick(element);
	}
	
	
	
	
	

}
