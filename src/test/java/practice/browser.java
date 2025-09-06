package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class browser
{
	@Test
	public void testcase() throws InterruptedException
	{
		/*WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();			// chrome driver
		driver.get("https://www.fb.com");
		Thread.sleep(1000);
		driver.quit();*/
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.fb.com");
		Thread.sleep(1000);
		driver.quit();								// firefox driver
		
	}

}
