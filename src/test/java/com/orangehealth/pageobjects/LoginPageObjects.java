package com.orangehealth.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehealth.utilities.PageInitializer;

public class LoginPageObjects extends PageInitializer
{
	public LoginPageObjects(WebDriver driver) 
	{
		super(driver);
	}
	//declaration
	@FindBy(name = "username")
	private WebElement usnTf;
	@FindBy(name = "password")
	private WebElement pswTf;
	@FindBy(xpath = "//button[@type = 'submit']")
	private WebElement loginBtn;
	// initialization
	/*
	  public LoginPageObjects(WebDriver driver) 
	  { 
	  PageFactory.initElements(driver, this); 
	  }
	 */
	//utilization
	public void enterUsn(String usn)
	{
		usnTf.sendKeys(usn);
	}
	public void enterPsw(String psw)
	{
		pswTf.sendKeys(psw);
	}
	public void loginBtn()
	{
		loginBtn.click();
	}
}
