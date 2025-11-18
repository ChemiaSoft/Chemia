package com.chemia.analytical.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;	

public class JavascriptUtils {

	private JavascriptExecutor js;			
	public JavascriptUtils(WebDriver driver) {
		js = (JavascriptExecutor) driver;
	}

	public void doJsClick(WebElement element) {
		try {
			js.executeScript("arguments[0].click();", element);
		} catch (NoSuchElementException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void setBrowerSize(int size) {
		js.executeScript("document.body.style.zoom='"+size+"%'");
	}

	public void scrollIntoView(WebElement element) {
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	public void scrollIntoViewCenter(WebElement element) {
		js.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center'});", element);
	}
	
	public String doGetText(WebElement element) {
		return js.executeScript("return arguments[0].value;",element).toString();
	}

	public String getPageTitle() {
		return js.executeScript("return document.title;").toString();
	}

	public String getPageURL() {
		return js.executeScript("return document.URL;").toString();
	}

	public String getPageInnerText() {
		return js.executeScript("return document.documentElement.innerText;").toString();
	}

	public void goBackWithJS() {
		js.executeScript("history.go(-1)");
	}

	public void scrollPageDown() {
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}
	
	public void scrollPageUp() {
		js.executeScript("window.scrollTo(0,0);");
	}

	public void goForwardWithJS() {
		js.executeScript("history.go(1)");
	}

	public void pageRefreshWithJS() {
		js.executeScript("history.go(0)");
		// js.executeScript("location.reload();");
	}

}
