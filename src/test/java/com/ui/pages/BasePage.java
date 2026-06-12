package com.ui.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	public WebDriver wd;
	public WebDriverWait wait;
	
	public BasePage(WebDriver wd) {
		this.wd = wd;
	}

	public void enterData(By locator, String value) {
		wait = new WebDriverWait(wd, Duration.ofSeconds(30L));
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		element.sendKeys(value);
	}

	public void click(By locator) {
		wait = new WebDriverWait(wd, Duration.ofSeconds(30L));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.click();
	}
	
	public String getText(By locator) {
		wait = new WebDriverWait(wd, Duration.ofSeconds(30L));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    return element.getText();
	}
	
	public List<WebElement> getElements(By locator){
		wait = new WebDriverWait(wd, Duration.ofSeconds(30L));
		List <WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		return elements;
	}
	
	public void clickOnPerticularIndexOfWebElement(By locator, int index) {
		List <WebElement> elements = getElements(locator);
		elements.get(index).click();
	}
}
