package com.orangehealth.utilities;

import java.util.Date;

public class TimeStamp 
{
	public static String CurrentTime()
	{
		Date date = new Date();
		String formatDate = date.toString();
		String actualDate = formatDate.replace(":","-");
		return actualDate;
	}

}
