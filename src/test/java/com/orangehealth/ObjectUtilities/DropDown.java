package com.orangehealth.ObjectUtilities;

import java.util.List;

import org.openqa.selenium.WebElement;

public class DropDown 
{
	static WebElement option;
	static List<WebElement> ListOfOptions;
	//select Option
	public static void selectDropdown(WebElement element, Object val)
	{
		if(val instanceof String)
		{
			try
			{
				Object_Utils.handlingdropDowns(element).selectByValue((String) val);
			}
			catch (Exception e)
			{
				Object_Utils.handlingdropDowns(element).selectByVisibleText((String) val);
			}
		}
		else if (val instanceof Integer) 
		{
			Object_Utils.handlingdropDowns(element).selectByIndex((int) val);	
		}
	}
	public static void deselect(WebElement element)
	{
		Object_Utils.handlingdropDowns(element).deselectAll();
	}
	public static void deselect(WebElement element, Object val)
	{
		if(val instanceof String)
		{
			try
			{
				Object_Utils.handlingdropDowns(element).deselectByValue((String) val);
			}
			catch(Exception e)
			{
				Object_Utils.handlingdropDowns(element).deselectByVisibleText((String) val);
			}
		}
	}
		public static void fetchOptions(WebElement element, String val)
		{
			switch(val)
			{
			case "FirstSelected": option = Object_Utils.handlingdropDowns(element).getFirstSelectedOption();
			break;
			case "AllSelected" : ListOfOptions =  Object_Utils.handlingdropDowns(element).getAllSelectedOptions();
			break;
			case "AllOptions" : ListOfOptions = Object_Utils.handlingdropDowns(element).getOptions();
			break;
			default : System.out.println("invalid input");
			}
			
		}			
}
