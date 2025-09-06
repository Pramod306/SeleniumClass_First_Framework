package com.orangehealth.utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.orangehrm.genericscripts.BasePage;

public class CaptureDefects extends BasePage
{
	public static void getDefect(String filename) throws IOException
	{
		TakesScreenshot ts =  (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File(screenShotPath+filename+" "+TimeStamp.CurrentTime()+".png");
		FileHandler.copy(temp, perm);
	}

}
