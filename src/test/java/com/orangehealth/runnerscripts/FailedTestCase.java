package com.orangehealth.runnerscripts;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehealth.utilities.ReadExcelData;
import com.orangehrm.genericscripts.BasePage;

public class FailedTestCase extends BasePage
{
	@Test(dataProvider = "UserData",dataProviderClass = ReadExcelData.class)
		public void login_fail(String fn, String mn, String ln)
		{
			System.out.println("runner");
			db.pimbtn();// click on PIM btn
			pim.addemp();// click on add emp btn
			pim.enterFntf(fn);
			Assert.fail();
	}

}
