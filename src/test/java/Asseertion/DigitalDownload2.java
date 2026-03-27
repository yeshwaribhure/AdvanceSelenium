package Asseertion;

import static org.testng.Assert.assertFalse;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

import com.crm.Listeners.BaseClassDws;

	public class DigitalDownload2  extends BaseClassDws{

	    WebDriver driver;

	    @BeforeClass
	    public void main() throws InterruptedException {
	    	
	    	precondition();
	    	login();
	        
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://demowebshop.tricentis.com/");
	    }
	    
	    @Test
	    public void pollButtons() throws InterruptedException {
	    
	    	
	    	driver.findElement(By.xpath("(//a[contains(text(),'Digital downloads')])[1]")).click();
	    	WebElement prod1 = driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]"));
	    	prod1.click();
	    	Thread.sleep(2000);

	    	WebElement prod2 = driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]"));
	    	prod2.click();
	    	Thread.sleep(2000);

	    	WebElement prod3 = driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]"));
	    	prod3.click();
	    	
	    	driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
	    	driver.findElement(By.xpath("(//input[@name='removefromcart'])[2]")).click();
	    	driver.findElement(By.xpath("//input[@name='updatecart']")).click();

	    	boolean isPresent = driver.findElements(By.xpath("(//input[@name='removefromcart'])[3]")).size() > 0;
	    	assertFalse(isPresent, "Highest price product is still present in cart");
	    	    
	    	
	        System.out.println("All items get removed frokm cart");

	        logout();
	        postCondition();
	        
	    }

	    @AfterClass
	    public void close() {
	        driver.quit();
	    }
	
}
