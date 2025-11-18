package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class ArdTeamPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public ArdTeamPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

	public boolean isUrlContains(String name) {
		boolean result = elUtil.waitForUrlContains(name, 3);
		return result;
	}

	public void setTeamNameSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='searchTextId']"), 3);
		elUtil.doSendKeys(element, text);
	}

	public void clickSearchBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='searchTeam_btn']"), 2);
		elUtil.doClick(element);
	}
	
	public int getResultCount() throws InterruptedException {
		Thread.sleep(500);
		List<WebElement> el = elUtil.waitForElementAllPresence(By.xpath("//table[@id='projectdatatable']/tbody/tr"),2); 
		return el.size();
	}

	public void clickAddTeamIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='addTeamDialogId']"), 2);
		elUtil.doClick(element);
	}

	@FindBy(xpath = "//table[@id='projectdatatable']/tbody/tr/td[1]")
	private WebElement teamNameText;
	public String getTeamName() {
		WebElement element = elUtil.waitForElementVisible(teamNameText, 2);
		return elUtil.doGetElementText(element);
	}

	public void clickEditTeamIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='editTeamDialogIcon']"), 2);
		elUtil.doClick(element);
	}

	public void clickShowTeamIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='showGroupDialog_Id']"), 2);
		elUtil.doClick(element);	
	}
	public boolean isShowTeamPopupDisplayed() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[contains(@class,'p-dialog-title') and contains(normalize-space(),'Team')]"), 1);
		return elUtil.isElementDisplayed(element);
		
	}

	public boolean isEditIconDisplayed() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='editTeamDialogIcon']"), 2);
		return elUtil.isElementDisplayed(element);
	}

	public void clickDisableTeamIcon() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='enableTeam_Id']"), 2);
		elUtil.doClick(element);
	}

	public boolean isDisableIconDisplayed() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//mat-icon[@id='enableTeam_Id']"), 2);
		return elUtil.isElementDisplayed(element);
	}

	public void setArdTeamLead(String text) {	
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//div[@id='tlList']"), 2);
		elUtil.doClick(element1);

		WebElement element2 = elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='tlList_list']"), 2);
		elUtil.doSendKeys(element2, text);

		WebElement element3 = elUtil.waitForElementPresence(By.xpath("//li[@id='tlList_0']"), 2);
		elUtil.doClick(element3);
	}

	public void setArdHod(String text) {	
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//div[@id='hodList']"), 2));
		elUtil.doSendKeys(elUtil.waitForElementPresence(By.xpath("//input[@aria-owns='hodList_list']"), 2), text);
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//li[@id='hodList_0']"), 2));
	}
	
	public void setTeamName(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='inputTeamNametext']"), 2);
		elUtil.doSendKeys(element, text);
	}

	public void setDescription(String text) {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='description_Id_ifr']"), 2);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//body[@id='tinymce']/p"), 2);
		elUtil.doSendKeys(element, text);
		elUtil.doSwitchToDefaultContent();
	}

	public void clickSave() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='saveTeamId_btn']"), 2);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickCancel() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='closeDialog_btn']"), 2);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickDisable() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='disableTeam_btn']"), 2);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}

	public void clickYes() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[normalize-space()='Yes']"), 2);
		elUtil.doClick(element);
	}

	public void clickNo() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[normalize-space()='No']"), 2);
		elUtil.doClick(element);
	}

}
