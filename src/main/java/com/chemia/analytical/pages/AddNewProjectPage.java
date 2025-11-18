package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;

public class AddNewProjectPage extends BasePage{

	private ElementUtils elUtil;
	//private JavascriptUtils jsUtil;
	public AddNewProjectPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		//jsUtil = new JavascriptUtils(driver);
	}
	
	@FindBy(xpath = "//input[@formcontrolname='productName']")
	private WebElement productName; 
	
	@FindBy(xpath = "//input[@formcontrolname='projectCode']")
	private WebElement productCode;
	
	@FindBy(xpath = "//input[@formcontrolname='customeorMarket']")
	private WebElement customerMarket;
	
	@FindBy(xpath = "//input[@formcontrolname='apiType']")
	private WebElement projectType; 
	
	@FindBy(xpath = "//textarea[@inputid='descriptionTextarea']")
	private WebElement description;
	
	@FindBy(xpath="//button[@id='setDefaultNBId']")
	private WebElement projectSave;
	
	@FindBy(xpath="//div[contains(@class,'p-toast-detail')]")
	WebElement confirmationMessage;
	
	public String getConfirmationMessage() {
		WebElement element = elUtil.waitForElementVisible(confirmationMessage,3);
		return elUtil.doGetElementText(element);
	
	}
	
	public boolean isUrlContains(String name) {
		boolean result = elUtil.waitForUrlContains(name, 5);
		return result;
	}
	
	public void setProductName(String value) {
		WebElement element = elUtil.waitForElementVisible(productName, 5);
		elUtil.doSendKeys(element, value);
	}
	
	public void setProductCode(String value) {
		WebElement element = elUtil.waitForElementVisible(productCode, 5);
		elUtil.doSendKeys(element, value);
	}
	
	public void setCustomerMarket(String value) {
		WebElement element = elUtil.waitForElementVisible(customerMarket, 5);
		elUtil.doSendKeys(element, value);
	}
	
	public void setProjectType(String value) {
		WebElement element = elUtil.waitForElementVisible(projectType, 5);
		elUtil.doSendKeys(element, value);
	}
	
	public void setDescription(String value) {
		WebElement element = elUtil.waitForElementVisible(description, 5);
		elUtil.doSendKeys(element, value);
	}
	
	public void clickProjectSave() {
		WebElement element = elUtil.waitForElementVisible(projectSave, 5);
		elUtil.doClick(element);
	}
	@FindBy(xpath = "//span[normalize-space()='Yes']")
	private WebElement defaultNotebookYes;
	public void clickDefaultNotebookYes() {
		WebElement element = elUtil.waitForElementVisible(defaultNotebookYes, 5);
		elUtil.doClick(element);
	}
	
	public void clickDefaultNotebookNo() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[normalize-space()='No']"), 5);
		elUtil.doClick(element);
	}
	
	

}
