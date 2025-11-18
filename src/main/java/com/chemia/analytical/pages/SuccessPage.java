package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;

public class SuccessPage extends BasePage {
	
	private ElementUtils elUtil;
	public SuccessPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		
	}
	
	public String getSuccessMessage() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//h1[normalize-space()='SUCCESS MESSAGE']/following::h2[1]"),20);
		return elUtil.doGetElementText(element);
	}
	
	public void clickViewExperimentLink() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//span[@id='navigatetoExperimentViewerId']"),5);
		elUtil.doClick(element);
	}
	
	public void clickEditLink() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//h2[contains(text(),'edit')]/span"),7);
		elUtil.doClick(element);
	}

}
