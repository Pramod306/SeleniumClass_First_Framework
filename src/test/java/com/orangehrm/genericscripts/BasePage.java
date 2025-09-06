package com.orangehrm.genericscripts;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.orangehealth.pageobjects.DashboardPageObjects;
import com.orangehealth.pageobjects.LoginPageObjects;
import com.orangehealth.pageobjects.PIMPageObjects;
import com.orangehealth.utilities.ReadPropertyFile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage implements I_ApplicationConstants
{
	String browserName = "chrome";
	public static WebDriver driver;
	public LoginPageObjects lp;
	public DashboardPageObjects db;
	public PIMPageObjects pim;
	@BeforeClass
	@Parameters("browserName")
	public void initBrowser(String browserName)
	{
		WebDriverManager.chromedriver().setup();
		WebDriverManager.firefoxdriver().setup();
		WebDriverManager.edgedriver().setup();
		switch (browserName.trim().toLowerCase()) 
		{
		case "chrome":driver = new ChromeDriver();
			break;
		case "fire":driver = new FirefoxDriver();
			break;
		case "edge":driver = new EdgeDriver();
			break;
		default:System.out.println("invalid browser");
		}
	}
	@BeforeMethod
	public void launchApplication() throws IOException
	{
		driver.manage().timeouts().implicitlyWait(waitDuration,TimeUnit.MINUTES);
		driver.manage().window().maximize();
		String url = ReadPropertyFile.readData("testUrl");
		driver.get(url);
		lp = new LoginPageObjects(driver);
		db = new DashboardPageObjects(driver);
		pim = new PIMPageObjects(driver);
		login();
	}

	  @AfterMethod public void logout() 
	 { 
	 db.profileMenu(); 
	 db.logout(); 
	 }
	  @AfterClass public void closeBrowser() 
	 {
	 driver.quit(); 
	 }
	
	public void login() throws IOException
	{
		String usn = ReadPropertyFile.readData("testUsn");// class name.methodname
		String psw = ReadPropertyFile.readData("testPsw");
		lp.enterUsn(usn);
		lp.enterPsw(psw);
		lp.loginBtn();
		
	}
}
