package com.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

	public HomePage(WebDriver wd) {
		super(wd);
	}

	By HOME_PAGE_TEXT_LOCATOR = By.xpath("//span[text()='Products']");
	By ADD_TO_CART_BUTTON_LOCATOR = By.xpath("//button[contains(@id, 'add-to-cart')]");
	By ADD_TO_CART_CONTAINER_BUTTON_LOCATOR = By.cssSelector(".shopping_cart_link");

	public String getHomePageText() {
		return getText(HOME_PAGE_TEXT_LOCATOR);
	}

	public void clickOnAddToCart(int index) {
		clickOnPerticularIndexOfWebElement(ADD_TO_CART_BUTTON_LOCATOR, index);
	}
	
	public CartPage clickOnAddToCartButtonAndGoToCartPage(int index) {
		clickOnAddToCart(index);
		click(ADD_TO_CART_CONTAINER_BUTTON_LOCATOR);
		return new CartPage(wd);
	}
}
