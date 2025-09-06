package com.orangehealth.runnerscripts;

import org.testng.annotations.Test;

import com.orangehealth.utilities.ReadExcelData;
import com.orangehrm.genericscripts.BasePage;

public class loginTestCaseTest extends BasePage
{
	@Test(dataProvider = "UserData",dataProviderClass = ReadExcelData.class)
	public void login(String fn, String mn, String ln)
	{
		System.out.println("runner");
		db.pimbtn();// click on PIM btn
		pim.addemp();// click on addemp btn
		pim.enterFntf(fn);
		pim.enterMntf(mn);
		pim.enterLntf(ln); 
		//pim.clearFntf(); 
		//pim.clearmntf(); 
		//pim.clearLntf();
		pim.savebtn();// click on save btn
	}
}
