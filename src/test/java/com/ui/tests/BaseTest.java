package com.ui.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {

	public WebDriver wd;

	String browser = "Chrome";

	public void setupConfig() {

		if (browser.equalsIgnoreCase("Chrome")) {

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--start-maximized");
			options.addArguments("--incognito");
			options.addArguments("--disable-notifications");
			wd = new ChromeDriver(options);
			
		} else if (browser.equalsIgnoreCase("FireFox")) {
			wd = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("Edge")) {
			wd = new EdgeDriver();
		} else {
			throw new Error("Unsupported Browser!!!");
		}

		wd.get("https://www.saucedemo.com/");
	}

	public void closeConfig() {

		if (browser != null) {
			wd.quit();
		}
	}

}
