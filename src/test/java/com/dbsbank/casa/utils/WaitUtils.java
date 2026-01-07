package com.dbsbank.casa.utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	
	
	
	public static WebElement waitforvisibility(WebDriver driver,WebElement locator) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
		return wait.until(ExpectedConditions.visibilityOf(locator));
		
	}
	
	public WebElement waitForClickable(WebDriver driver,WebElement locator) {
		WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(20));
		return wait1.until(ExpectedConditions.elementToBeClickable(locator));	
		
	}

}
