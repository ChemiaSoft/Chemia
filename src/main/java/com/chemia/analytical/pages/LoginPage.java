package com.chemia.analytical.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.analytical.utils.ElementUtils;
import com.chemia.analytical.utils.JavascriptUtils;

public class LoginPage extends BasePage {

	private ElementUtils elUtil;
	private JavascriptUtils jsUtil;

	public LoginPage(WebDriver driver) {
		super(driver);
		elUtil = new ElementUtils(driver);
		jsUtil = new JavascriptUtils(driver);

	}

	// Locators
	@FindBy(xpath = "//input[@name='username']")
	private WebElement usernameInput; // Username text field

	@FindBy(xpath = "//input[@name='password']")
	private WebElement passwordInput; // Password text field

	@FindBy(xpath = "//button[contains(text(),login)]")
	private WebElement loginButton;// Login button

	@FindBy(xpath = "//div[contains(@class,'p-toast-summary') and @data-pc-section='summary']")
	private WebElement confirmationMessage;

	@FindBy(xpath = "//p-dialog//span[text()='Multiple Login']")
	WebElement multipleLoginPopup; // multiple login popup

	@FindBy(xpath = "//p-dialog//span[contains(text(),'Yes')]")
	WebElement multipleLoginPopupYesButton; // multiple login popup yes button
	
	@FindBy(xpath = "//span[contains(text(),'No')]")
	WebElement multipleLoginPopupNoButton;	// multiple login popup no button

	// Supporting Methods
	public void setUsername(String username) {
		WebElement element = elUtil.waitForElementVisible(usernameInput, 5);
		elUtil.doSendKeys(element, username);
	}

	public void setPassword(String password) {
		WebElement element = elUtil.waitForElementVisible(passwordInput, 5);
		elUtil.doSendKeys(element, password);
	}

	public void clickLoginButton() {
		WebElement element = elUtil.waitForElementVisible(loginButton, 1);
		jsUtil.doJsClick(element);
	}

	public boolean isMultiLoginPopupDisplayed() throws InterruptedException {
		Thread.sleep(1000);
		return elUtil.isElementDisplayed(multipleLoginPopup);
	}

	public void clickMultiLoginYesButton() {
		WebElement element = elUtil.waitForElementVisible(multipleLoginPopupYesButton, 1);
		elUtil.doClick(element);
	}

	public String getConfirmationMessage() {
		WebElement element = elUtil.waitForElementVisible(confirmationMessage, 2);
		return element.getText();
	}

	public void setUserNamePasswordAndLogin(String userName, String password) throws InterruptedException {
		setUsername(userName);
		setPassword(password);
		clickLoginButton();	
		if(isMultiLoginPopupDisplayed()) {
			clickMultiLoginYesButton();
			Thread.sleep(2000);
			clickLoginButton();	
		}
	}

}
