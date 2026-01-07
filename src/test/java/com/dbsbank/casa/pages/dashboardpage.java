package com.dbsbank.casa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dbsbank.casa.utils.WaitUtils;

public class dashboardpage {

	WebDriver driver;
	
	
	@FindBy(xpath="//h5[contains(text(),'Welcome')]")
	WebElement companyname;
	
	@FindBy(xpath="//h4[text()='Leads']")
	WebElement leads;
	
	public dashboardpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public boolean IsCompanynamedisplayed() {
		
		WaitUtils.waitforvisibility(driver, companyname);
		return companyname.isDisplayed();
		
	}

	
	
	
}
