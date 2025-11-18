package com.chemia.analytical.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class ClarificationRequestsPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public ClarificationRequestsPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);
	}

//	public void setSearchFormNum(String text) {
//		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[normalize-space()='Form Number']//input"), 15);
//		jsUtil.scrollIntoView(element);
//		elUtil.doSendKeys(element, text);
//	}
	
	public void setSearchFormNum(String text) {
		WebElement element = elUtil.waitForElementPresence(By.xpath("//th[normalize-space()='Form Number']//input"), 15);
		jsUtil.scrollIntoView(element);
		elUtil.doSendKeys(element, text);
	}
	@FindBy(xpath="//table[@id='clarificationrequestsTable']/tbody/tr")
	private List <WebElement> getTestCount;
	public int getTestCount() {
		return getTestCount.size();
	}

	
}
