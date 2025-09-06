package com.orangehealth.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehealth.utilities.PageInitializer;

public class DashboardPageObjects extends PageInitializer
{
	public DashboardPageObjects(WebDriver driver) 
	{
		super(driver);
	}
	@FindBy(className = "oxd-userdropdown-tab")
	private WebElement profileMenu;
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;
	@FindBy (xpath = "//span[text()='PIM']")
	private WebElement pimbtn;
	
	/*
	public DashboardPageObjects(WebDriver driver) 
	 {
	  PageFactory.initElements(driver, this); 
	  }
	 */
	public void profileMenu()
	{
		profileMenu.click();
	}
	public void logout()
	{
		logout.click();
	}
	public void pimbtn()
	{
		pimbtn.click();
	}
	
}
