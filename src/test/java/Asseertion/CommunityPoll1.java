package Asseertion;

import static org.testng.Assert.assertTrue;


import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import com.crm.Listeners.BaseClassDws;

	public class CommunityPoll1 extends BaseClassDws {

	    WebDriver driver;

	    @BeforeClass
	    public void main() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demowebshop.tricentis.com/");
	    }

	    @Test
	    public void pollButtons() throws InterruptedException {
	    	precondition();
	    	login();

	        
	        if (driver.findElements(By.id("pollanswers-1")).size() > 0) {
	        	assertTrue(driver.findElement(By.id("pollanswers-1")).isEnabled());
	            driver.findElement(By.id("pollanswers-1")).click();
	            System.out.println("excellent Get Clicked");
	            Thread.sleep(2000);

	            assertTrue(driver.findElement(By.id("pollanswers-2")).isEnabled());
	            driver.findElement(By.id("pollanswers-2")).click();
	            System.out.println("good Get Clicked");
	            Thread.sleep(2000);
	            
	            assertTrue(driver.findElement(By.id("pollanswers-3")).isEnabled());
	            driver.findElement(By.id("pollanswers-3")).click();
	            System.out.println("poor Get Clicked");
	            Thread.sleep(2000);

	            assertTrue(driver.findElement(By.id("pollanswers-4")).isEnabled());
	            driver.findElement(By.id("pollanswers-4")).click();
	            System.out.println("very poor Get Clicked");
	            Thread.sleep(2000);

	            
	            
	        } else {
	            System.out.println("Poll not get clicked");
	        }
	        logout();
	        postCondition();

	    }

	    @AfterClass
	    public void close() {
	        driver.quit();
	    }
	

}
