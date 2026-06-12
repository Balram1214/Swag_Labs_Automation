package com.ui.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ui.pages.SignInPage;

public class LoginTest extends BaseTest {

	SignInPage signInPage;

	@BeforeMethod
	public void setup() {
		setupConfig();
		signInPage = new SignInPage(wd);
	}

	@AfterMethod
	public void close() {
		closeConfig();
	}

	@Test(description = "Verify that user able to login with valid credentials")
	public void loginTest() {
		String actualHomePageText = signInPage.loginToTheApplication("standard_user", "secret_sauce").getHomePageText();
		assertEquals(actualHomePageText, "Products");
	}
}
