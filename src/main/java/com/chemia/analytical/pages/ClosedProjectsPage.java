package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;

public class ClosedProjectsPage extends BasePage {
	
	private ElementUtils elUtil;
	//private JavascriptUtils jsUtil;
	public ClosedProjectsPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		//jsUtil = new JavascriptUtils(driver);
	}
	
	public void setProjectSearch(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//input[@id='searchInput_a']"), 3);
		elUtil.doSendKeys(element, text);
	}
	
	@FindBy(xpath="//table[@id='experimentTable']/tbody/tr")
	private List <WebElement> resultCount;
	
	public int getResultCount() {
		return resultCount.size();
	}
	
	public void clickFirstResultProjectCodeLink() {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//table[@id='experimentTable']/tbody/tr[1]/td[2]//a"),2);
		elUtil.doClick(element);
	}
}
