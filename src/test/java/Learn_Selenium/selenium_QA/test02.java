package Learn_Selenium.selenium_QA;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class test02
{
	
	@Test
	public void launch()
	{
		ChromeDriver driver = new ChromeDriver();	
	 System.out.println("chrome is launched");
	 driver.quit();
	}
}
