package Asseertion;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import com.crm.Listeners.BaseClassDws;

	
	public class GiftCart5 extends BaseClassDws{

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
	   

	        driver.findElement(By.linkText("Gift Cards")).click();

	        List<WebElement> giftCards = driver.findElements(By.cssSelector(".product-item"));

	        for (WebElement card : giftCards) {
	            card.findElement(By.cssSelector("input[value='Add to cart']")).click();
	            Thread.sleep(2000);
	        }
	        driver.findElement(By.linkText("Shopping cart")).click();

	        List<WebElement> cartItems = driver.findElements(By.cssSelector(".cart-item-row"));

	        SoftAssert soft = new SoftAssert();
	        soft.assertTrue(cartItems.isEmpty(), "all items are not added");

	        assertTrue(cartItems.get(0).isDisplayed(), "Cart mismatch");

//	        remove items
	        List<WebElement> removeCheckbox = driver.findElements(By.name("removefromcart"));
	        for (WebElement remove : removeCheckbox) {
	            remove.click();
	        }

	        driver.findElement(By.name("updatecart")).click();
//			empty
	        WebElement emptyMsg = driver.findElement(By.cssSelector(".order-summary-content"));
	        assertTrue(emptyMsg.getText().contains("Your Shopping Cart is empty!"));
	        Thread.sleep(1000);
	        
	        logout();
	        postCondition();
	    }

	    @AfterClass
	    public void close() {
	        driver.quit();
	    }
	

}
