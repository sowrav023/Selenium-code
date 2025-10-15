package Learn_Selenium.selenium_QA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class newcode1 {
	
	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		//System.setProperty("webdriver.chrome.driver","/Users/DEll/Downloads/chromedriver");
		
		//WebDriver driver = new ChromeDriver(options);
		
		//Firefox
		
		//System.setProperty("webdriver.gecko.driver","/Users/Dell/Downloads/geckodriver");
		
		//WebDriver driver = new FirefoxDriver();
		
		//	Microsoft Edge
		
		//System.setProperty("webdriver.edge.driver","/Users/Dell/Downloads/msedgedriver");
		
		WebDriver driver= new EdgeDriver();
		
		driver.get("https://rahulshettyacademy.com");
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//driver.close();
		
		driver.quit();
		
	}
	
	

}
