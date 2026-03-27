package Asseertion;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import com.crm.Listeners.BaseClassDws;

	public class FollowUs4 extends BaseClassDws{

	    WebDriver driver;

	    @BeforeClass
	    public void main() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://demowebshop.tricentis.com/");
	    }

	    @Test
	    public void followUs() throws InterruptedException {
	    	
	    	precondition();
	    	login();

	        String mainPage = driver.getWindowHandle();

	        driver.findElement(By.linkText("Facebook")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.linkText("Twitter")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.linkText("YouTube")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.linkText("Google+")).click();
	        Thread.sleep(2000);


//	        count tabs
	        int tabCount = driver.getWindowHandles().size();

//	         1 main + 4 links = 5 tabs
	        assertEquals(tabCount, 5, "Not all links opened in new tabs");
	        System.out.println("all links are opning in new tab");

	        driver.switchTo().window(mainPage);
	        
	        logout();
	        postCondition();

	    }


	    @AfterClass
	    public void close() {
	        driver.quit();
	    }
	

}
