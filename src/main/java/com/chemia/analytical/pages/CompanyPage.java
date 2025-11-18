package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;

public class CompanyPage extends BasePage {
	
	private ElementUtils elUtil;
	public CompanyPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		
	}
	
	public void setCompanyName(String companyName) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@type='text']"),5);
		elUtil.doSendKeys(element, companyName);
	}

	public String getCompanyName() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@type='text']"), 5);
		return elUtil.doGetElementText(element);
	}

	public void clickNextButton() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[contains(text(),'Next')]"),5);
		elUtil.doClick(element);
	}

	public boolean isCompanyLogoDisplayed() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span/img[@alt='Chemia Logo Not Found']"),20);
		return elUtil.isElementDisplayed(element);
	}
	
	public String getConfirmationMessage() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//div[contains(@class,'p-toast-summary') and @data-pc-section='summary']"),5);
		return elUtil.doGetElementText(element);
	}

}
