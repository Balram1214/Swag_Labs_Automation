package com.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

	public CartPage(WebDriver wd) {
		super(wd);
	}
	
	By CART_PAGE_PRODUCT_NAMES = By.cssSelector(".inventory_item_name");
	
	public int getProductsCountFromCart() {
		List<WebElement> getCounts = getElements(CART_PAGE_PRODUCT_NAMES);
		return getCounts.size();
	}

}
