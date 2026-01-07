package com.dbsbank.casa.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

public class baseclass {
	
	protected WebDriver driver;
	
	
	@BeforeMethod
	public void setup() {
		
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://bank.salesfokuz.in/");
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email"))).sendKeys("webadmin@yopmail.com");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("Admin@1234");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div/div/div[2]/div[1]/div/div/form/div[4]/div/button"))).click();

		
	}
	
	
	
}