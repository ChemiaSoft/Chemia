package com.chemia.analytical.factory;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;

public class OptionsManager {

	private Properties prop;
	private ChromeOptions chromeOptions;
	private EdgeOptions edgeOptions;

	public OptionsManager(Properties prop) {
		this.prop = prop;
	}

	public ChromeOptions getChromeOptions() {
		chromeOptions = new ChromeOptions();
		
		Map <String, Object> prefs = new HashMap<String, Object>();
		prefs.put("credentials_enable_service", false);
		prefs.put("password_manager_enabled", false); 
		chromeOptions.setExperimentalOption("prefs", prefs);
		
		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			System.out.println("....Running in headless.....");
			chromeOptions.addArguments("--headless");
		}
		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			chromeOptions.addArguments("--incognito");
		}

		return chromeOptions;
	}


	public EdgeOptions getEdgeOptions() {
		edgeOptions = new EdgeOptions();
		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			System.out.println("....Running in headless.....");
			edgeOptions.addArguments("--headless");
		}
		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			edgeOptions.addArguments("--inPrivate");
		}
		return edgeOptions;
	}

}
