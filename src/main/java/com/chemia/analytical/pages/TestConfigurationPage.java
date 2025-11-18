package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class TestConfigurationPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public TestConfigurationPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

	@FindBy(xpath="//table[@id='configurationService_Table']/tbody/tr[1]/td[3]/mat-label")
	private WebElement firstResultTestSubType;
	
	@FindBy(xpath = "//button[@id='addButtonsId']")
	private WebElement addButton;
	
	//Add New Test

	@FindBy(xpath = "//input[@id='analysisTechniqueCodeId']")
	private WebElement analysisTechnicalCodeInput;

	@FindBy(xpath = "//input[@id='atrtestTypeId']")
	private WebElement testTypeInput;

	@FindBy(xpath = "//input[@id='atrtestSubtypeId']")
	private WebElement testSubTypeInput;

	@FindBy(xpath = "//p-select[@id='techniqueIdList1']")
	private WebElement testTechniquesListContainer;

	@FindBy(xpath = "//input[@aria-owns='techniqueIdList1_list']")
	private WebElement testTechniquesSearchInput;

	@FindBy(xpath = "//li[@id='techniqueIdList1_0']")
	private WebElement testTechniquesFirstResult;

	@FindBy(xpath = "//div[@id='atrResultTypeId']")
	private WebElement resultTypeContainer;

	@FindBy(xpath = "//li[@aria-label='TEXT']")
	private WebElement resultTypeText;

	@FindBy(xpath = "//li[@aria-label='NUMBER']")
	private WebElement resultTypeNumber;

	@FindBy(xpath = "//div[@id='atrTestUOMId']")
	private WebElement numberUomContainer;

	@FindBy(xpath = "//li[@aria-label='gm']")
	private WebElement gmUom;
	
	//Add Test Results
	
	@FindBy(xpath = "//input[@id='inputtext']")
	private WebElement parameterName;
	
	
	
	
	
	@FindBy(xpath = "//button[@id='saveResultParam']")
	private WebElement resultParameterSaveButton;
	
	@FindBy(xpath = "//button[@id='resetResultValue']")
	private WebElement resultParameterCancelButton;
	
	

	@FindBy(xpath = "//button[@id='saveDataitemId']")
	private WebElement saveButton;

	@FindBy(xpath = "//button[@id='CancelDataitemId']")
	private WebElement cancelButton;

	@FindBy(xpath = "//div[contains(@class,'p-toast-detail')]")
	private WebElement confirmationMessage;
	
	@FindBy(xpath="//button[@aria-label='Close']")
	private WebElement confirmationCloseButton;

	// Supporting methods

	public String getConfirmationMessage() {
		WebElement element = elUtil.waitForElementVisible(confirmationMessage, 3);
		return elUtil.doGetElementText(element);
	}
	
	public void clickConfirmationClose() {
		WebElement element = elUtil.waitForElementVisible(confirmationCloseButton, 3);
		elUtil.doClick(element);
	}

	public boolean isUrlContains(String name) {
		boolean result = elUtil.waitForUrlContains(name, 5);
		return result;
	}

	public void setTestSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='searchInput_a']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	
	public String getFirstResultTestSubType() {
		WebElement element = elUtil.waitForElementVisible(firstResultTestSubType, 5);
		return elUtil.doGetElementText(element);
	}
	
	public void clickActionsIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='configurationService_Table']/tbody/tr[1]/td[6]//mat-icon"), 5);
		elUtil.doClick(element);
	}
	
	public void clickDisable() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='disableEnable']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickEnable() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='disableEnable_Id']"), 5);
		elUtil.doClick(element);
	}
	
	
	public void clickFirstResultEditOptn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//a[@id='editTestDialog_Table']"), 5);
		elUtil.doClick(element);
	}
	
	public boolean isEditIconDisplayed() {
		return elUtil.isElementDisplayed(By.xpath("//a[@id='editTestDialog_Table']"));
	}
	
	public void clickAdd() {
		WebElement element = elUtil.waitForElementVisible(addButton, 5);
		jsUtil.scrollPageDown();
		elUtil.doClick(element);
	}

	public void setTechnicalCode(String text) {
		WebElement element = elUtil.waitForElementVisible(analysisTechnicalCodeInput, 5);
		elUtil.doSendKeys(element, text);
	}

	public void setTestType(String text) {
		WebElement element = elUtil.waitForElementVisible(testTypeInput, 5);
		elUtil.doSendKeys(element, text);
	}

	public void setTestSubType(String text) {
		WebElement element = elUtil.waitForElementVisible(testSubTypeInput, 5);
		elUtil.doSendKeys(element, text);
	}

	public void setTestTechnique(String text) {
		WebElement element1 = elUtil.waitForElementVisible(testTechniquesListContainer, 5);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementVisible(testTechniquesSearchInput, 5);
		elUtil.doSendKeys(element2, text);

		WebElement element3 = elUtil.waitForElementVisible(testTechniquesFirstResult, 2);
		elUtil.doClick(element3);
	}

	public void setResultTypeText() {
		WebElement element1 = elUtil.waitForElementVisible(resultTypeContainer, 5);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementVisible(resultTypeText, 5);
		elUtil.doClick(element2);
	}

	public void setResultTypeNumber() {
		WebElement element1 = elUtil.waitForElementVisible(resultTypeContainer, 5);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementVisible(resultTypeNumber, 5);
		elUtil.doClick(element2);
	}

	public void setUom() {
		WebElement element1 = elUtil.waitForElementVisible(numberUomContainer, 5);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementVisible(gmUom, 5);
		elUtil.doClick(element2);
	}
	
	public void clickResultParamAddIcon() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//mat-icon[normalize-space()='add_circle']"), 5);
		elUtil.doClick(element1);
	}
	
	//Add Test Result Methods

	public void setParameterName(String text) {
		WebElement element2 = elUtil.waitForElementVisible(parameterName, 5);
		elUtil.doSendKeys(element2, text);
	}
	public void setParameterResultType(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='changeType_Id']"), 5);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@aria-label='"+text+"']"), 5);
		elUtil.doClick(element2);
	}
	
	public void setParameterTextResultType() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='changeType_Id']"), 5);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='changeType_Id_1' and @aria-label='TEXT']"), 5);
		elUtil.doClick(element2);
	}
	
	public void setParameterNumberResultType() {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='changeType_Id']"), 5);
		elUtil.doClick(element1);
		
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@id='changeType_Id_2' and @aria-label='NUMBER']"), 5);
		elUtil.doClick(element2);
	}
	
	public void setParameterUom(String text) {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='resultUom_id']"), 5);
		elUtil.doClick(element1);
		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//li[@aria-label='"+text+"']"), 5);
		elUtil.doClick(element2);
	}
	
	public void clickResultParamSave() {
		WebElement element = elUtil.waitForElementVisible(resultParameterSaveButton, 5);
		elUtil.doClick(element);
		
	}
	
	public void clickResultParamCancel() {
		WebElement element = elUtil.waitForElementVisible(resultParameterCancelButton, 5);
		elUtil.doClick(element);
		
	}
	
	public void setDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='descriptionId']"), 5);
		elUtil.doSendKeys(element, text);

	}
	
	
	public String getFirstResultDescription() throws InterruptedException {
		Thread.sleep(500);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='configurationService_Table']/tbody/tr[1]/td[5]/mat-label"), 5);
		return elUtil.doGetElementText(element);

	}

	public void clickSave() {
		WebElement element = elUtil.waitForElementVisible(saveButton, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickCancel() {
		WebElement element = elUtil.waitForElementVisible(cancelButton, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}


}
