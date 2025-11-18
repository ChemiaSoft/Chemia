package com.chemia.analytical.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class ExperimentVersionsPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;
	public ExperimentVersionsPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);	
	}
	
	public void setModifiedVersion(String text) throws InterruptedException {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='versionsNumberDropdown']"), 2);
		elUtil.doClick(element1);
		Thread.sleep(300);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='"+text+"']"), 2);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void setReferenceVersion(String text) throws InterruptedException {
		WebElement element1 = elUtil.waitForElementPresence(By.xpath("//p-select[@id='referenceVersion_Id']"), 2);
		elUtil.doClick(element1);
		Thread.sleep(300);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//li/span[normalize-space()='"+text+"']"), 2);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	
	public void clickCompareBtn() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//button[@id='navigateVersionComparision_Id']"), 2);
		jsUtil.scrollIntoView(element);
		elUtil.doClick(element);
	}
	public void scrollToSampleDetails1() {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='iFrame_a']"), 10);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='experimentsampleTable']/tbody"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doSwitchToDefaultContent();
	}
	public void scrollToSampleDetails2() {
		elUtil.waitForFrameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='iFrame_b']"), 10);
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='experimentsampleTable']/tbody"), 10);
		jsUtil.scrollIntoView(element);
		elUtil.doSwitchToDefaultContent();
	}

}
