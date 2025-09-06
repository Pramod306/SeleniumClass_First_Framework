package com.orangehealth.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehealth.utilities.PageInitializer;

public class PIMPageObjects extends PageInitializer
{
	
	public PIMPageObjects(WebDriver driver) 
	{
		super(driver);
		
	}
	@FindBy (xpath = "//a[text()='Add Employee']")
	private WebElement addemp;
	@FindBy (name="firstName")
	private WebElement fntf;
	@FindBy (name="middleName")
	private WebElement mntf;
	@FindBy (name="lastName")
	private WebElement lntf;
	@FindBy (xpath = "//button[@type='submit']")
	private WebElement savebtn;
	
	/*
	  public PIMPageObjects(WebDriver driver) 
	  {
	  PageFactory.initElements(driver,this); 
	  }
	 */
	
	public void addemp()
	{
		addemp.click();
	}
	public void enterFntf(String fn)
	{
		fntf.sendKeys(fn);
	}
//	public void clearFntf()
//	{
//		fntf.clear();
//	}
	public void enterMntf(String mn)
	{
		mntf.sendKeys(mn);
	}
//	public void clearmntf()
//	{
//		mntf.clear();
//	}
	public void enterLntf(String ln)
	{
		lntf.sendKeys(ln);
	}
//	public void clearLntf()
//	{
//		lntf.clear();
//	}
	public void savebtn()
	{
		savebtn.click();
	}
}
