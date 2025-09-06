package com.orangehealth.ObjectUtilities;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Object_Utils
{
	public static Actions MouseActions(WebDriver driver)
	{
		return new Actions(driver);
	}
	public static Select handlingdropDowns(WebElement element)
	{
		return new Select(element);
	}
	public static JavascriptExecutor JavaScriptExecutor(WebDriver driver)
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		return js;
		
	}

}
