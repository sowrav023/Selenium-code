package Learn_Selenium.selenium_QA;

	import io.qameta.allure.Description;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

	public class TestSelenium01 {

	    @Description("Open the App.vwo.com and Get the title")
	    @Test
	    public void test_Selenium01() throws Exception{

	        // Open a URL
	        // Print the title
	        FirefoxDriver driver = new FirefoxDriver();
	        driver.get("https://app.vwo.com");
	        System.out.println(driver.getTitle());
          
	        
	        WebElement emailInputBox = driver.findElement(By.id("login-username"));
	        emailInputBox.sendKeys("admin@admin.com");
	        
	        //driver.findElement(By.xpath("//input[@id ='login-username']")).sendKeys("admin@admin.com");
	        
	        WebElement passwordInputBox = driver.findElement(By.name("password"));
	        passwordInputBox.sendKeys("admin");



	        //driver.findElement(By.id("login-password")).sendKeys("admin");
	        
	        WebElement buttonSubmit = driver.findElement(By.id("js-login-btn"));
	        buttonSubmit.click();

	        		
	      
	        
	  
	        WebElement error_message = driver.findElement(By.id("js-notification-box-msg"));
	        Assert.assertEquals(error_message.getText(),"Your email, password, IP address or location did not match");

	        
	       
	       Thread.sleep(1000);
	        driver.quit();

	        
	      
	       


	    }

	}

