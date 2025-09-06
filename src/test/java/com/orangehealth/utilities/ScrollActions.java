package com.orangehealth.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.orangehealth.ObjectUtilities.Object_Utils;

public class ScrollActions 
{
	public static void scrollToElement(WebDriver driver, WebElement ele)
	{
		Object_Utils.JavaScriptExecutor(driver).executeScript("argument[0].scrollIntoView()",ele);
	}
	public static void scrollToElement(WebDriver driver, WebElement ele, int x, int y)
	{
		Object_Utils.JavaScriptExecutor(driver).executeScript("window.scrollBy("+x+","+y+")");
	}
	public static void scrollToBottomPage(WebDriver driver)
	{
		Object_Utils.JavaScriptExecutor(driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
	public static void scrollToTopPage(WebDriver driver)
	{
		Object_Utils.JavaScriptExecutor(driver).executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}
}
