package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class AtrAttributesPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public AtrAttributesPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

	@FindBy(xpath = "//Input[@id='searchInput_a']")
	private WebElement atrSearchInput;
	
	@FindBy(xpath = "//table[@id='atrAttributesTable']/tbody/tr/td[1]/mat-label")
	private WebElement firstResultAtrAttributeName;
	
	@FindBy(xpath = "//table[@id='atrAttributesTable']/tbody/tr/td[3]/mat-label")
	private WebElement firstResultAtrMaxLength;

	@FindBy(xpath = "//mat-icon[@id='attriicon1']")
	private WebElement firstResultEditIcon;




	@FindBy(xpath = "//p-select[@id='atrAttributeTypeId']")
	private WebElement atrAttributeTypeContainer;

	@FindBy(xpath = "//input[@aria-owns='atrAttributeTypeId_list']")
	private WebElement atrAttributeTypeInput;

	@FindBy(xpath = "//li[@id='atrAttributeTypeId_1']")
	private WebElement atrAttributeTypeText;

	@FindBy(xpath = "//li[@id='atrAttributeTypeId_2']")
	private WebElement atrAttributeTypeNumber;

	@FindBy(xpath = "//li[@id='atrAttributeTypeId_3']")
	private WebElement atrAttributeTypeDate;

	@FindBy(xpath = "//input[@id='locale-indian']")
	private WebElement maxLengthInput;

	@FindBy(xpath = "//button[@id='saveAttriId']")
	private WebElement saveButton;

	@FindBy(xpath = "//button[@id='cancelAttriId']")
	private WebElement cancelButton;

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

	public void setAtrAttributeSearch(String text) {
		WebElement element = elUtil.waitForElementVisible(atrSearchInput, 10);
		jsUtil.scrollPageUp();
		elUtil.doSendKeys(element, text);
	}
	
	public String getFirstResultAtrAttribute() {
		WebElement element = elUtil.waitForElementVisible(firstResultAtrAttributeName, 5);
		return elUtil.doGetElementText(element);
	}
	
	public String getFirstResultAtrMaxLength() {
		WebElement element = elUtil.waitForElementVisible(firstResultAtrMaxLength, 5);
		return elUtil.doGetElementText(element);
	}

	public void clickFirstResultEdit() {
		WebElement element = elUtil.waitForElementVisible(firstResultEditIcon, 5);
		elUtil.doClick(element);
	}

	public boolean isEditIconDisplayed() {
		return elUtil.isElementDisplayed(firstResultEditIcon);
	}
	
	public void clickFirstResultDisable() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='attrTgl1-button']"), 5);
		elUtil.doClick(element);
	}

	public void clickFirstResultEnable() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='attriTglId1-button']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickAtrAdd() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='addButtonsId']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setAtrAttributeName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='atrAttributeNameId']"), 5);
		elUtil.doSendKeys(element, text);
	}

	public void setAtrTypeText() {

		WebElement element1 = elUtil.waitForElementVisible(atrAttributeTypeContainer, 5);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementVisible(atrAttributeTypeText, 5);
		elUtil.doClick(element2);
	}

	public void setAtrTypeNumber() {

		WebElement element1 = elUtil.waitForElementVisible(atrAttributeTypeContainer, 5);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementVisible(atrAttributeTypeNumber, 5);
		elUtil.doClick(element2);
	}
	
	public void setAtrTypeDate() {

		WebElement element1 = elUtil.waitForElementVisible(atrAttributeTypeContainer, 5);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementVisible(atrAttributeTypeDate, 5);
		elUtil.doClick(element2);
	}

	public void setMaxLength(String text) {
		WebElement element = elUtil.waitForElementVisible(maxLengthInput, 5);
		elUtil.doSendKeys(element, text);
	}

	public void clickSave() {
		WebElement element = elUtil.waitForElementVisible(saveButton, 5);
		elUtil.doClick(element);
	}

	public void clickCancel() {
		WebElement element = elUtil.waitForElementVisible(cancelButton, 5);
		elUtil.doClick(element);
	}

}
