package com.chemia.analytical.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;

public class DriverFactory {

	public Properties prop;
	public OptionsManager optionsManager;
	public static WebDriver driver;

	public DriverFactory() {

		try {
			prop = new Properties();
//			FileInputStream ip = new FileInputStream(
//					System.getProperty("user.dir") + "/src/test/resources/properties/config.properties");
			FileInputStream ip = new FileInputStream(
					System.getProperty("user.dir") + "/properties/config.properties");
			prop.load(ip);

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public WebDriver getDriver() {

		String browserName = prop.getProperty("browser");
		System.out.println(" Running in the: " + browserName +" Browser");
		optionsManager = new OptionsManager(prop);

		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver(optionsManager.getChromeOptions());
			break;

		case "edge":
			driver = new EdgeDriver(optionsManager.getEdgeOptions());
			break;

		default:
			System.out.println("INVALID_BROWSER_NAME" + browserName + " is invalid");
		}

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		return driver;

	}

	public static String getScreenshot(String methodName) {
		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE); 
		String path = System.getProperty("user.dir") + "/screenshot/" + methodName + "_" + System.currentTimeMillis()
		+ ".png";
		File destination = new File(path);
		try {
			FileHandler.copy(srcFile, destination);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return path;
	}

	public static void directoryCleanup() {
		String directoryPath = System.getProperty("user.dir") + "/screenshot";

		File directory = new File(directoryPath);

		if (directory.exists() && directory.isDirectory()) {

			File[] files = directory.listFiles();
			for (File file : files) {
				file.delete();

			}
			System.out.println("files deletion completed");
		}
	}

}
