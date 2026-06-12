package com.ui.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ui.pages.SignInPage;

public class HomePageTest extends BaseTest {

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

	@Test
	public void productAddToCartTest() {
		int getProductCount = signInPage.loginToTheApplication("standard_user", "secret_sauce")
				.clickOnAddToCartButtonAndGoToCartPage(0).getProductsCountFromCart();
		System.out.println("Product Available on the cart page: " + getProductCount);
		assertTrue(getProductCount > 0);
	}
}
