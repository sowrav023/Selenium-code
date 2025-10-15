package Learn_Selenium.selenium_QA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import java.util.List;


public class TestSelenium03 {
   @Test
   public void test_Selenium03() throws Exception{
        // Open a URL
        // Print the title
        FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://app.vwo.com");
        System.out.println(driver.getTitle());
        
        //WebElement a_tag_free_trail =  driver.findElement(By.linkText("Start a free trial"));
       //  a_tag_free_trail.click();

        WebElement a_tag_free_trail_partial =  driver.findElement(By.partialLinkText("Start"));
        a_tag_free_trail_partial.click();

      
       
       Thread.sleep(1000);
        
        
    }
}
