package Asseertion;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import com.crm.Listeners.BaseClassDws;

	public class GiftCart25_3 extends BaseClassDws{

	    WebDriver driver;

	    @BeforeClass
	    public void main() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://demowebshop.tricentis.com/");
	    }

	    @Test
	    public void giftCard() throws InterruptedException {
	    	precondition();
	    	login();
	    	
	    	SoftAssert soft = new SoftAssert();

	        WebElement giftCard = driver.findElement(By.xpath("//input[@value='Add to cart']"));
	        giftCard.click();

	        driver.findElement(By.className("recipient-name")).sendKeys("yadu");
	        driver.findElement(By.className("recipient-email")).sendKeys("yesh046@gmail.com");
	        
	        driver.findElement(By.cssSelector(".button-1.add-to-cart-button")).click();
	        driver.findElement(By.className("ico-cart")).click();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[@class='product']")));

	        soft.assertTrue(product.isDisplayed(), "Gift card not added");

	        driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
	        driver.findElement(By.xpath("//input[@value='Update shopping cart']")).click();

	        soft.assertAll();
	    
	       
	        logout();
	        postCondition();
	    }

	    @AfterClass
	    public void close() {
	        driver.close();
	    }
	

}
