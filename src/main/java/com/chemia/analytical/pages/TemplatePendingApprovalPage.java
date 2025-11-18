package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class TemplatePendingApprovalPage extends BasePage{

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public TemplatePendingApprovalPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}
	
	public void clickTemplateLink(String text) {
		By xPath = By.xpath("//a[contains(text(),'"+text+"')]");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setPagination(String text) {
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//mat-form-field[contains(@class,'mat-mdc-paginator-page-size-select')]"), 5));
		elUtil.doClick(elUtil.waitForElementPresence(By.xpath("//span[@class='mdc-list-item__primary-text' and normalize-space()='"+text+"']"), 5));
	}
	
	public void clickApprove() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='approveDialog']"), 5);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	//confirmation pop up
	public void setPassword(String text) {
		By xPath = By.xpath("//input[@id='passwordInput']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doSendKeys(element, text);
	}
	public void setRemarks(String text) {
		By xPath = By.xpath("//textarea[@id='remarkId']");
		WebElement element = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doSendKeys(element, text);
	}
	
	public void clickPopupApprove() throws InterruptedException {
		By xPath = By.xpath("//button[@id='validateBeforeApproveId']");
		WebElement element3 = elUtil.waitForElementPresence(xPath, 5);
		elUtil.doClick(element3);
		Thread.sleep(1000);
	}
	
	
	
	

	
	
	

}
