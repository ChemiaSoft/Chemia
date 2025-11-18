package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class TestTechniquesPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public TestTechniquesPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	@FindBy(xpath = "//mat-icon[@id='addTestTechId']")
	private WebElement addIcon;
	
	@FindBy(xpath="//table[@id='testTechnique_Table']/tbody/tr[1]/td[1]/mat-label")
	private WebElement firstResultTechniqueName;
	
	
	@FindBy(xpath="//mat-icon[@id='techeditId1']")
	private WebElement firstResultEditIcon;
	
	@FindBy(xpath="//input[@id='atrtestTypeId']")
	private WebElement techniqueNameInput;
	
	@FindBy(xpath="//button[@id='CancelDataitemId']")
	private WebElement cancelButton;
	
	
	@FindBy(xpath = "//div[contains(@class,'p-toast-detail')]")
	private WebElement confirmationMessage;

	public boolean isUrlContains(String name) {
		boolean result = elUtil.waitForUrlContains(name, 5);
		return result;
	}
	
	public void clickTestTechAdd() {
		WebElement element = elUtil.waitForElementVisible(addIcon, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setSearchTechnique(String text) {
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@id='searchTextId']"), 5), text);
	}
	public void clickSearch() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//button[@id='searchTechnique_btn']"), 5));
	}
	
	public String getFirstResultTechniqueName() {
		WebElement element = elUtil.waitForElementVisible(firstResultTechniqueName, 5);
		return elUtil.doGetElementText(element);
	}
	
	public String getFirstResultDescription() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='testTechnique_Table']/tbody/tr[1]/td[2]/mat-label"), 5);
		return elUtil.doGetElementText(element);	
	}
	
	public void clickFirstResultEdit() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//table[@id='testTechnique_Table']/tbody/tr[1]//mat-icon[@id='techeditId1']"), 5));
		WebElement element = elUtil.waitForElementVisible(firstResultEditIcon, 5);
		elUtil.doClick(element);
	}
	
	@FindBy(xpath="//table[@id='testTechnique_Table']/tbody/tr[1]//mat-icon[@id='techeditId1']")
	private WebElement editIcon;
	public boolean isEditIconDisplayed() {
		return elUtil.isElementDisplayed(editIcon);
	}
	
	public void clickEnable() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//table[@id='testTechnique_Table']/tbody/tr[1]//mat-slide-toggle[@id='techenableId1']//button"), 5));
	}
	
	public void clickDisable() {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//table[@id='testTechnique_Table']/tbody/tr[1]//mat-slide-toggle[@id='techdisableId1']//button"), 5));
	}
	
	public void setTechniqueName(String text) {
		WebElement element = elUtil.waitForElementVisible(techniqueNameInput, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void setTechniqueDescription(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//textarea[@id='descriptionId']"), 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveDataitemId']"), 5);
		elUtil.doClick(element);
	}
	
	public void clickCancel() {
		WebElement element = elUtil.waitForElementVisible(cancelButton, 5);
		elUtil.doClick(element);
	}
	
		

}
