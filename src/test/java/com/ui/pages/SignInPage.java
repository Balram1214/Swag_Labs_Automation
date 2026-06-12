package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage extends BasePage {

	public SignInPage(WebDriver wd) {
		super(wd);
	}
	
	By USERNAME_TEXT_FIELD_LOCATOR = By.id("user-name");
	By PASSWORD_TEXT_FIELD_LOCATOR = By.id("password");
	By LOGIN_BUTTON_LOCATOR = By.id("login-button");
	
	public HomePage loginToTheApplication(String username, String password) {
		enterData(USERNAME_TEXT_FIELD_LOCATOR, username);
		enterData(PASSWORD_TEXT_FIELD_LOCATOR, password);
		click(LOGIN_BUTTON_LOCATOR);
		
		return new HomePage(wd);
	}
}
