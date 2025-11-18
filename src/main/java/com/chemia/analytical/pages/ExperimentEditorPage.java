package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class ExperimentEditorPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public ExperimentEditorPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

	// restore experiment pop
	public boolean isRestoreDisplayed() {
		try {
			WebElement element = elUtil.waitForElementPresence(By.xpath(
					"//span[contains(@class,'p-dialog-title') and normalize-space()='Restore experiment information']"),
					5);
			return elUtil.isElementDisplayed(element);
		} catch (Exception e) {
			return false;
		}
	}

	public void clickNoBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='No']"),15);
		elUtil.doClick(element);
	}

	public void clickYesBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Yes']"),15);
		elUtil.doClick(element);
	}
	
	public void waitforScrollComponent() {
		elUtil.waitForElementPresence(By.xpath("//*[@id='scrollToComponentId']"), 15);
	}

	// common buttons
	public void clickSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Save']"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickReportBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Report']"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickUploadOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[normalize-space()='Upload']"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

//	@FindBy(xpath="//button[@id='submitForApprovaId']")
//	private WebElement confirmBtn;
//	public void clickConfirmBtn() throws InterruptedException {
//		WebElement element = elUtil.waitForElementVisible(confirmBtn, 20);
//		jsUtil.scrollIntoView(element);
//		elUtil.doClick(element);
//	}

	public void clickConfirmBtn() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='submitForApprovaId']"), 20);
		jsUtil.scrollIntoView(element);
		jsUtil.doJsClick(element);
	}
//	public void clickEnterManuallyOptn() {
//		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[normalize-space()='Enter Manually']"),10);
//		elUtil.doClick(element);	
//	}

	// summary
	public String getExperimentCode() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("(//th[normalize-space()='Experiment Code:']/following-sibling::td/mat-label)[1]"), 15);
		return elUtil.doGetElementText(element);
	}

	// Sample Details
	
	public void clickAtrAddIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(text(), 'Sample Details')] //mat-icon[@id='addMultipleSample_Id']"), 15);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}
	
	@FindBy(xpath = "//div[@id='sampledetails_Id']/following::table[1]/tbody/tr")
	private List<WebElement> sampleDetailsRowCount;
	public int getSampleDetailsRowCount() throws InterruptedException {
		return sampleDetailsRowCount.size()-1;
	}
	
	public void clickSampleDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(text(), 'Sample Details')] //mat-icon[@mattooltip='Delete']"), 10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}
	
	

	// AddAtr Popup
	public void setAtrFormSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='mat-input-0']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void clickAtrFirstResultCheckbox() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath(
				"//span[normalize-space()='Add ATR Test' and contains(@class,'p-dialog-title')]/following::table[1][@id='experimentsampleTable']/tbody/tr[1]/td[1]/mat-checkbox"),
				10));
	}

	public void clickAtrPopupSave() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='saveMultipleSample_Id']"),10));
	}

	// ATR Test
	public void clickTestCheckbox(int index) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath(
				"//div[@id='sampledetails_Id']/following::table[1][@id='experimentsampleTable']/tbody/tr["+index+"]/td[1]/mat-checkbox"),
				5));
	}

	public String getTestStatus(int index) {
		return elUtil.doGetElementText(elUtil.waitForElementPresence(By.xpath(
				"//div[@id='sampledetails_Id']/following::table[1][@id='experimentsampleTable']/tbody/tr["+index+"]/td[11]/mat-label"),
				5));
	}

	// ATR Test Edit Popup
	public void clickAtrEditIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath(
				"//div[@id='sampledetails_Id']/following-sibling::table[@id='experimentsampleTable']/tbody/tr[1]/td[12]//mat-icon[@mattooltip='Edit']"),
				5);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void clickSubmitForVerificationCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath(
				"//div[@id='sampledetails_Id']/following-sibling::table[@id='experimentsampleTable']/thead//th[13]//input"),
				15);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void setAtrTestResult(String text) {
		By xPath = By.xpath("//*[text()=' Test Results ']//..//iframe");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath,10);

		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		elUtil.doSendKeys(element2, text);

		elUtil.doSwitchToDefaultContent();
	}

	public void clickResultParameterEditIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Test Results')]/following::table[1]/tbody/tr[1]/td[6]//mat-icon[1]"),
				5);
		elUtil.doClick(element);
	}
	
	public void clickAtrComplies(int index) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Test Results')]/following::table[1]/tbody/tr[1]/td[5]//p-radiobutton["+index+"]"),
				6);
		elUtil.doClick(element);
		
	}
	
	public void setResultParameterSpecificationValue(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='textSpecificationInputId']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setResultParameterEditValue(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='paramValue']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void clickResultParamterSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveToTestParamList_Id']"),10);
		elUtil.doClick(element);
	}

	public void setAtrResultRemarks(String text) {
		By xPath = By.xpath("//*[contains(text(),'Result Remarks')]//..//iframe");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath,10);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}

	public void setAdRemarks(String text) {
		By xPath = By.xpath("//th[contains(text(),'AD Remarks')]/following::iframe[1]");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath,10);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}

	public void clickAddChromatographyIcon() {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//div[contains(text(),'Chromatographic Section')]//mat-icon"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void setChromatographyFile(String file) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Chromatographic Section')]//mat-icon//input"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doSendFilePath(element, file);
	}

	public void clickChromatographyDeleteIcon() {
		elUtil.doClick(elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Chromatographic Section')]//mat-icon[@mattooltip='Remove']"), 20));
	}

	public void clickFinalReportUploadOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='uploadFinalReport_Id']"),10);
		elUtil.doClick(element);
	}

	public void clickFinalReportUploadBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='finalreport_id']"),10);
		elUtil.doClick(element);
	}

	public void setAtrFinalReport(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='finalreport_id']//input"),10);
		elUtil.doSendFilePath(element, text);
	}

	public void uploadFile(String filePath) throws Exception {
		elUtil.Uploadfile(filePath);
	}

	public void clickFinalReportSave() throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='add_button_Id']"),10);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}

	// Weighing Details
	public void clickWdFirstCheckbox() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[@id='weighingdetailsDiv']/following::table[1]/tbody/tr[1]/td[1]//input"), 10);
		elUtil.doClick(element);
	}

	@FindBy(xpath = "//div[@id='weighingdetailsDiv']/following::table[1]/tbody/tr")
	private List<WebElement> wdRowCount;

	public int getWdRowCount() throws InterruptedException {
		Thread.sleep(1000);
		return wdRowCount.size();
	}

	public void clickWdDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(), 'Weighing Details')] //mat-icon[@mattooltip='Delete']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void clickWdEditIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(), 'Weighing Details')] //mat-icon[@mattooltip='Edit']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void setWdDeleteRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='remarksTextarea']"), 10);
		elUtil.doSendKeys(element, text);
	}

	public void clickDeleteSaveBtn() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='submitBtn']"), 20));
	}

	// Weighing Details Add
	public void clickWdAddIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(), 'Weighing Details')] //mat-icon[@mattooltip='Add']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void clickWdEnterManuallyOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='showAddManuallyPopup_id']"),10);
		elUtil.doClick(element);
	}

	public void setWdParticulars(String text) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//table[@id='showAddPopupTable_Id']/tr[1]/td/input"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setWdTareWeight(String text) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//table[@id='showAddPopupTable_Id']/tr[2]/td/input"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setWdUom() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='uomList_Id']"), 10);
		elUtil.doClick(element);
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='uomList_Id_3']"),10);
		elUtil.doClick(element1);
	}

	public void setWdGrossWeight(String text) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//table[@id='showAddPopupTable_Id']/tr[3]/td//input"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setWdInstrumentId(String text) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//table[@id='showAddPopupTable_Id']/tr[4]/td//input"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setWdRemarks(String text) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//table[@id='showAddPopupTable_Id']/tr[5]/td//input"),10);
		jsUtil.doJsClick(element);
		elUtil.doSendKeys(element, text);
	}

	public void clickWdSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveWeighingValues_Id']"),10);
		jsUtil.doJsClick(element);
	}

	public void clickWdCancelBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='hideAddWtPopup_Id']"),10);
		elUtil.doClick(element);
	}

	// Statistically Manually Weighing details
	public void clickWdStatManuallyOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='showManualStatisticalDialog_id']"),10);
		elUtil.doClick(element);
	}

	public void setWdStatManuallyTareWeight(int text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='onTareWt_Id']"),10);
		elUtil.doSendKeys(element, String.valueOf(text));
	}

	public void setWdStatManuallyUom() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='disableDropdown_Id']"),10);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@aria-label='mg']"),10);
		elUtil.doClick(element2);
	}

	public void setWdStatManuallyParticulars(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath(
				"//table[@id='showStsManual_TableId']//th[contains(text(),' Particulars')]/following::td[1]//input"),
				5);
		elUtil.doSendKeys(element, text);
	}

	public void clickWdStatManuallyAddRecordIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='addManualStsMultipleRecord_Id']"),
				5);
		elUtil.doClick(element);
	}

	public void setWdStatManuallyAddNewRecord(int index, int text) {
		elUtil.doSendKeys(
				elUtil.waitForElementPresence(
						By.xpath("//table[@id='allowMultipleRecords_Table']/tbody/tr[" + index + "]/td[2]/input"),10),
				String.valueOf(text));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//table[@id='allowMultipleRecords_Table']/tbody/tr["
				+ index + "]/td[5]//button[@id='saveManualRow_Id']"),10));
	}

	public void clickWdStatManuallyDeleteRecord(int index) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//table[@id='allowMultipleRecords_Table']/tbody/tr["
				+ index + "]/td[5]//button[@mattooltip='Remove']"), 10));
	}

	public void setWdStatManuallyEquipmentId(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//p-select[@id='equipCodeList_Id']/input"), 10),
				text);
	}

	public void setWdStatManuallyRemarks(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@id='remarks_Id']"),10), text);
	}

	public void clickWdStatManuallySave() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='saveManualStatistical_ID']"),10));
	}

	// Standard Preparation
	// (//input[@id='userNameId'])[3]
	// (//div[contains(text(),'Standard
	// Preparation')]/following-sibling::app-rich-text-section-editor//span[@class='tox-icon
	// tox-tbtn__icon-wrap'])[last()]

	// Ph details
	public void clickPhFirstCheckbox() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'PH Details')]/following::table[1]/tbody/tr[1]/td[1]//input"), 10);
		elUtil.doClick(element);
	}

	@FindBy(xpath = "//div[contains(text(),'PH Details')]/following::table[1]/tbody/tr")
	private List<WebElement> phRowCount;

	public int getPhRowCount() throws InterruptedException {
		Thread.sleep(1000);
		return phRowCount.size();
	}

	public void clickPhDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'PH Details')]//mat-icon[@mattooltip='Delete']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void setPhDeleteRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='textareaRemarks']"), 10);
		elUtil.doSendKeys(element, text);
	}

	public void clickPhEditIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'PH Details')]//mat-icon[@mattooltip='Edit']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	// Add PH Details
	public void clickPhDetailsAddIcon() {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//div[contains(text(),'PH Details')]/figure/mat-icon"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void clickPhEnterManuallyOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='showAddManuallyPopup_Id']"),10);
		jsUtil.doJsClick(element);
	}

	public void setPhParticulars(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='pName_Id']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setPhValue(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='phId']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setPhTemperature(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='tempId']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setPhInstrument(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='equipCodeListId']/input"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setPhRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='remarksInputId']"),10);
		jsUtil.doJsClick(element);
		elUtil.doSendKeys(element, text);
	}

	public void clickPhSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='panelPhDetails_Btn']"),10);
		jsUtil.doJsClick(element);
	}

	// Equipment Details
	public void clickEqDetailsAddIcon() {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//div[contains(text(),' Equipment Details')]//mat-icon"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void clickEqDeleteIcon() {

	}

	public void clickEqManualEntryCheckbox() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='checkBoxChanged_Id-input']"),10);
		elUtil.doClick(element);
	}

	public void setEqEquipmentType(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='manualEntryFlag_Id']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setEqEquipmentName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='equipmentName_Id']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setEqEquipmentCode(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='equipmentCode_Id']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void clickEqRefresh() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@title='Refresh']"),10));
	}

	public void setEqStartDate(int date) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[@id='starttimeId']/following::td[1]//button"),
				5);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//span[not(contains(@class,'p-disabled')) and normalize-space()='" + date + "']"),10);
		elUtil.doClick(element1);
		Thread.sleep(1000);
	}

	public void setEqEndDate(int date) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("(//p-calendar//button)[2]"),10);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//span[not(contains(@class,'p-disabled')) and normalize-space()='" + date + "']"),10);
		elUtil.doClick(element1);
	}

	public void setEqRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='remarks_Id']"),10);
		elUtil.doSendKeys(element, text);
	}

	public void clickEqSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveEquipment_Id']"),10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickEqCancel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='cancleAddEquipment_Id']"),10);
		elUtil.doClick(element);
	}

	public void clickEqEditIcon(int index) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//div[@id='equipmentdetailsDiv']/following::table[1]/tr[" + index
						+ "]/td[10]//mat-icon   [@mattooltip='Edit']"), 10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void clickEqDeleteIcon(int index) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//div[@id='equipmentdetailsDiv']/following::table[1]/tr[" + index
						+ "]/td[10]//mat-icon   [@mattooltip='Delete']"), 10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void setEqDeleteRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='remarks_Textarea']"), 10);
		elUtil.doSendKeys(element, text);
	}

	public void clickEqDeleteSaveBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='submitBtn']"), 10);
		elUtil.doClick(element);

	}

	@FindBy(xpath = "//div[@id='equipmentdetailsDiv']/following::table[1]/tr")
	private List<WebElement> eqRowCount;

	public int getEqRowCount() {
		return eqRowCount.size();
	}

	// Column Details
	public void clickClDetailsAddIcon() throws InterruptedException {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//div[contains(text(),' Column Details')]//mat-icon"), 10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
		Thread.sleep(500);
	}

	public void clickClAddOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='addNewColumn_btn']"), 10);
		jsUtil.doJsClick(element);
	}

	public void setClColumnNum() {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//p-select[@id='checkInUseColumnFlag_Id']//chevrondownicon"), 10);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='checkInUseColumnFlag_Id_1']"),10);
		elUtil.doClick(element1);
	}

	public void setClNumOfInjections(String text) {
		WebElement element1 = elUtil
				.waitForElementPresence(By.xpath("//th[@id='noOfInjects']/following-sibling::td/input"), 10);
		elUtil.doSendKeys(element1, text);
	}

	public void setClInternalSampleNum(String text) {
		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//th[@id='sampleNum']/following-sibling::td/input[@id='sampleNum_Id']"), 10);
		elUtil.doSendKeys(element1, text);
	}

	public void setClBackPressure(String text) {
		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//th[@id='sampleNum']/following-sibling::td/input[@id='backPressure_Id']"), 10);
		elUtil.doSendKeys(element1, text);
	}

	public void setClTheoriticalPlates(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//input[@id='theoreticalPlates_Id']"), 10);
		elUtil.doSendKeys(element1, text);
	}

	public void setClTrailingFactor(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//input[@id='traillingFactor_Id']"), 10);
		elUtil.doSendKeys(element1, text);
	}

	public void setClInstrumentType() {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//p-select[@id='equipInstrTypeId']//chevrondownicon"),10);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='equipInstrTypeId_1']"), 10);
		elUtil.doClick(element1);
	}

	public void setClInstrumentCode() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//p-select[@id='equipInstrId']//chevrondownicon"),
				5);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='equipInstrId_1']"), 10);
		elUtil.doClick(element1);
	}

	public void setClStartDate(int date) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='equipStartTime_ID']"), 10);
		elUtil.doClick(element);
		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//span[not(contains(@class,'p-disabled')) and normalize-space()='" + date + "']"), 10);
		elUtil.doClick(element1);
		Thread.sleep(1000);
	}

	public void setClEndDate(int date) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='equipEndTime_Id']"), 10);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//span[not(contains(@class,'p-disabled')) and normalize-space()='" + date + "']"), 10);
		elUtil.doClick(element1);
	}

	public void setClRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='remarks_ID']"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
		elUtil.doSendKeys(element, text);
	}

	public void clickClSaveBtn() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='saveNewColumn_btn']"), 10);
		elUtil.doClick(element1);
	}

	@FindBy(xpath = "//div[contains(text(),' Column Details')]/following::table[1]/tbody/tr")
	private List<WebElement> clRowCount;

	public int getClRowCount() {
		return clRowCount.size();
	}

	public void clickClEditIcon(int index) {
		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),' Column Details')]/following::table[1]/tbody/tr[" + index
						+ "]/td[10]//mat-icon[@mattooltip='Edit']"),
				10);
		elUtil.doClick(element1);
	}

	public void clickClDeleteIcon(int index) {
		WebElement element1 = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),' Column Details')]/following::table[1]/tbody/tr[" + index
						+ "]/td[10]//mat-icon[@mattooltip='Delete']"),
				10);
		elUtil.doClick(element1);
	}

	public void setClDeleteRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@inputid='remarksTextarea']"), 10);
		elUtil.doSendKeys(element, text);
	}

	public void clickClDeleteSaveBtn() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='submitBtn']"), 10);
		elUtil.doClick(element1);
	}

	// Material Details
	public void clickMtDetailsAddIcon() {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//div[contains(text(),' Material Details')]//mat-icon"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void clickMtDetailsAddOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[text()='Add from MasterData']"),10);
		elUtil.doClick(element);
	}

	public void setMtBatchNo() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='batchId']//chevrondownicon"),10);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='batchId_0']"),10);
		elUtil.doClick(element1);
	}

	public void setMtQuantityRequired(String text) {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//th[@id='qtyrequriedId']/following-sibling::td/input"),10);
		elUtil.doSendKeys(element, text);
	}

	public void setMtUom(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='uomId']"),10);
		elUtil.doClick(element);

		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li/span[text()='" + text + "']"),10);
		elUtil.doClick(element1);
	}

	public void setMtRemarks(String text) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//th[@id='remarksId']/following-sibling::td/textarea[@id='lookupDescId']"),10);
		jsUtil.doJsClick(element);
		elUtil.doSendKeys(element, text);

	}

	public void clickMtSaveBtn() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//button[@id='saveLookpButtonId']"),10);
		elUtil.doClick(element1);
	}

	// Reference Experiment
	public void clickReferenceExperimentAddIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Reference Experiment')]//mat-icon[@mattooltip='Add']"), 10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void setReferenceExperimentSelectExperiment() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//*[@id='explistdropdownId']"), 10));
		jsUtil.doJsClick(elUtil.waitForElementPresence(By.xpath("//li[@id='explistdropdownId_1']"), 10));
	}

	public void clickReferenceExperimentConfirmBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='saveCloneId']"), 10);
		elUtil.doClick(element);
	}

	public void clickReferenceExperimentDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//*[@id='delete_Table']//mat-icon[1]"), 10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	// Custom fields

	// Richtext
	public void setRichText(String text) {
		By xPath = By.xpath("//div[contains(text(),'" + text + "')]/following::iframe[1]");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath,10);

		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		jsUtil.scrollIntoView(element2);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();

	}

	public void setStandardPreparation(String text) {
		By xPath = By
				.xpath("//div[contains(text(),'" + text + "')]/following::app-rich-text-section-editor[1]//iframe");
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(xPath,10);

		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		jsUtil.scrollIntoView(element2);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}
	
	//Experiment Attachment
	public void clickExpAttachmentUploadIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Attachment')]//mat-icon[@mattooltip='Upload']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}
	
	public void setExpAttachmentPath(String path) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//button[@id='fileUpload_Id']//input"),10);
		elUtil.doSendFilePath(element, path);
	}
	public void setExpAttachmentName(String text) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//input[@id='attachNameInputtext']"),10);
		elUtil.doSendKeys(element,text);
		
	}
	public void setExpAttachmentDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//textarea[@id='TextareaDescriptionId']"),10);
		elUtil.doSendKeys(element,text);
	}
	public void clickExpAttachmentSave() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveAttachment_Id']"), 10);
		elUtil.doClick(element);
		Thread.sleep(1000);
	}
	
	@FindBy(xpath="//div[@id='attachments_Div']/following::table[1]/tbody/tr")
	private List<WebElement> attachmentRowCount;
	public int getAttachmentRowCount() {
		return attachmentRowCount.size();
	}
	
	
	public void clickExpAttachmentDeleteIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='attachments_Div']/following::table[1]/tbody/tr["+index+"]/td[6]//mat-icon[@id='removeAttach_Id']"), 10);
		elUtil.doClick(element);
	}
	

	// ExperimentParamterValues
	public void scrollToExperimentParamter() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[@id='quantitativeresults_Id']"),10);
		jsUtil.scrollIntoViewCenter(element);
	}

	public void clickParamterEditIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/mat-icon[@id='editResult-id']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void clickExpParamAddIcon() throws InterruptedException {
		WebElement element = elUtil
				.waitForElementPresence(By.xpath("//*[@id='quantitativeresults_Id']//mat-icon[@id='AddNewRow_Id']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
		Thread.sleep(500);
	}
	
	@FindBy(xpath="//div[@id='quantitativeresults_Id']/following::table[1]/tbody/tr")
	private List<WebElement> paramRowCount;
	
	public int getParamCount() {
		return paramRowCount.size();
	}

	public void clickParamterCheckbox(int index) {
		// table[@id='experimentResultsTable']/tbody/tr[1]/td[1]//input
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[1]//input"),
				5);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}

	public void setParameterCode(int index, String text) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[2]//input"),
				5);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doSendKeys(element, text);
	}

	public void setParameterName(int index, String text) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[3]//input"),
				5);
		elUtil.doSendKeys(element, text);
	}

	public void setParamInputOutput(int index, String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath(
				"//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index + "]/td[4]"),
				5);
		elUtil.doClick(element);
		Thread.sleep(500);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='" + text + "']"),10);
		elUtil.doClick(element2);

	}

	public void setParamUserEnteredFormula(int index, String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath(
				"//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index + "]/td[5]"),
				5);
		elUtil.doClick(element);
		Thread.sleep(500);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='" + text + "']"),10);
		elUtil.doClick(element2);

	}

	public void setParamFormula(int index, String text) throws InterruptedException {
		Thread.sleep(1000);
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[5]/input"),
				5);
		elUtil.doSendKeys(element, text);
	}

	public void setParamterType(int index) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[6]//div"),
				5);
		elUtil.doClick(element);
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li[@id='setParamValue_Id_0']"),10);
		elUtil.doClick(element1);

	}

	public void setParamterType2(int index, String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[6]//div"),
				5);
		elUtil.doClick(element);
		Thread.sleep(500);
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='" + text + "']"),10);
		elUtil.doClick(element1);

	}

	public void setParamterValue(String text, int index) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[7]//input"),
				5);
		jsUtil.scrollIntoViewCenter(element);
		text = String.valueOf(Integer.valueOf(text) + index);
		elUtil.doSendKeys(element, text);
	}

	// Remove this
	public void setParamterValue2(int index, String text) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index
						+ "]/td[7]//input"),
				5);
		elUtil.doSendKeys(element, text);
	}

	public void setParamUom(int index, String text) throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath(
				"//div[contains(text(),'Experiment Parameters')]/following::table[1]/tbody/tr[" + index + "]/td[8]"),
				5);
		elUtil.doClick(element);
		Thread.sleep(500);
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='" + text + "']"),10);
		jsUtil.scrollIntoView(element1);
		elUtil.doClick(element1);
	}

	public void clickParamterSaveIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/mat-icon[@id='saveResult_Id']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}
	
	public void clickExpParamDeleteIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Experiment Parameters')]/mat-icon[@id='removeResult_Id']"),10);
		jsUtil.scrollIntoViewCenter(element);
		jsUtil.doJsClick(element);
	}
	
	

	// select verifier popup
	public void setVerifier(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='verList']"), 15);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='verList_list']"),10);
		elUtil.doSendKeys(element2, text);
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='verList_0']"),10);
		elUtil.doClick(element3);
	}

	public void setComments(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//div[@id='saveCommentsId']//iframe"),10);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		jsUtil.scrollIntoView(element2);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}

	public void setPassword(String text) {
		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//input[@type='password']"),10);
		jsUtil.scrollIntoView(element3);
		elUtil.doSendKeys(element3, text);
	}
	public void clickAuthenticateSubmit() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validatePasswordSave_btn']"),10);
		elUtil.doClick(element);
		
	}

	public void clickVerifyConfirm() throws InterruptedException {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='submitForVerification']"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	// conclusion
	public void setConclusion(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//app-conclusion-editor//iframe"),10);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}

	// Further Actions
	public void clickFurtherActionsAddIcon() {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath("//div[contains(text(),'Further Actions')]//*[@id='addFurtherAction_Id']"), 10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void clickFurtherActionsEditIcon(int index) {
		WebElement element = elUtil.waitForElementPresence(
				By.xpath(
						"//div[contains(text(),'Further Actions')]/following::table/tr[" + index + "]/td[5]//mat-icon"),
				5);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void setFurtherActions(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='ckFurtherId_ifr']"),10);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}

	public void clickFurtherActionsSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveFurtherId']"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	@FindBy(xpath = "//table[@id='expFurtherId']/tr")
	private List<WebElement> furtherActionsCount;

	public int getFurtherActionsCount() {
		return furtherActionsCount.size();
	}

	// footer
	public void clickSubmitForReviewBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateVerificationReq_btn']"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void clickSubmitForApprovalBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='validateApproveReq_btn']"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void clickSaveExperimentBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='showRemarksPopupId']"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

	public void setSaveRemarks(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//editor[@id='saveComments']//iframe"),10);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']"),10);
		elUtil.doSendKeys(element2, text);
		elUtil.doSwitchToDefaultContent();
	}

	public void clickSaveRemarks() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveRemarksExp']"),10);
		jsUtil.scrollIntoViewCenter(element);
		elUtil.doClick(element);
	}

}
