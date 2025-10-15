package Learn_Selenium.selenium_QA;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium24 {
	
		   @Test
		   public void verifyBreadcrumbURLHeadingTitleofRegisterAccountPage() throws Exception{
		        // Open a URL
		        // Print the title
			   
		       //WebDriver driver = new ChromeDriver();
			   FirefoxDriver driver = new FirefoxDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		        driver.get("https://tutorialninja.com/demo/");
		        
		        driver.findElement(By.xpath("//span[text()= 'My Account']").click();
		        driver.findElement(By.linkText("Register")).click();
		        
		        Assert.assertTrue(driver.findElement(By.xpath("//ul[@class = 'breadcrumb']//a[text() = 'Register']")));
		        
		        String expectedHeading = "Register account";
		        Assert.assertEquals(driver.findElements(By.xpath("//div[@id='content)/h1").getText(),expectedHeading));
		        
		        String expectedURL = "https://tutorialsninha.com/demo/index.php?route=account/register";
		        Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
		        
		        String.expectedTitle = "Register Account";
		        Assert.assertEquals(driver.getTitle(), expectedTitle);
		        
		        driver.quit();
		   }
}
		        
		       
		        


