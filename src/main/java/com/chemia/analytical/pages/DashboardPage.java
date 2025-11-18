package com.chemia.analytical.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;

public class DashboardPage extends BasePage {
	
	private ElementUtils elUtil;
	public DashboardPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
	}
	
	//Locators
	@FindBy(xpath="//h5[normalize-space()='Analytical R&D']")
	private WebElement analyticalRDLink;
	
	@FindBy(xpath="//h5[normalize-space()='Lab Inventory and Equipment']")
	private WebElement labInventoryLink;
	
	@FindBy(xpath="//h5[normalize-space()='Stability']")
	private WebElement stabilityLink;
	
	@FindBy(xpath="//h5[normalize-space()='Reports']")
	private WebElement reportsLink;
	
	@FindBy(xpath = "//img[@alt='homepage']")
	private WebElement companyLogoImg;
	
	
	//supporting methods
	
	public void clickReports() {
		WebElement element = elUtil.waitForElementVisible(reportsLink,15);
		elUtil.doClick(element);
	}
	
	public void clickAnalyticalRD() throws InterruptedException {
		WebElement element = elUtil.waitForElementVisible(analyticalRDLink,15);
		elUtil.doClick(element);
	}
	
	public void clickLabInventory() {
		WebElement element = elUtil.waitForElementVisible(labInventoryLink,15);
		elUtil.doClick(element);
	}
	
	public void clickStability() {
		WebElement element = elUtil.waitForElementVisible(stabilityLink,15);
		elUtil.doClick(element);
	}
	
	public boolean isLogoDisplayed() {
		WebElement element = elUtil.waitForElementVisible(companyLogoImg, 20);
		return elUtil.isElementDisplayed(element);
	}
	
}
