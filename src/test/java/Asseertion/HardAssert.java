package Asseertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
//import static org.testng.Assert.assertFalse;
//import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class HardAssert {
	public static WebDriver driver = null;
  @Test
  public void aEquals() throws InterruptedException{
	  
//	  assertNull
	  assertNull(driver, "It does not contain null");
	  System.out.println("it contains null");
	  
	  String expected_url="https://demowebshop.tricentis.com/";
	  
//	  assertNotNull
	  driver=new ChromeDriver();
	  assertNotNull(driver, "It does not contain null");
	  System.out.println("it contains not null");
	  
	  
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://demowebshop.tricentis.com/");
	  Thread.sleep(2000);
	  
	  String actual_url=driver.getCurrentUrl();
	  
//	  assertEquals
	  assertEquals(actual_url, expected_url);
	  
//	  assertNotEquals
//	  assertNotEquals(actual_url, expected_url);
	  System.out.println("i am in dws");
	  
//	  assertTrue
	  WebElement excellent = driver.findElement(By.id("pollanswers-1"));
	  excellent.click();
	  assertTrue(excellent.isSelected(), "Excellent radio button is not selected");
	  System.out.println("Excellent radio button is selected");
	  
//	  assertFalse
//	  assertFalse(excellent.isSelected(),"Excellent radio button is  selected" );
//	  System.out.println("Excellent radio button is not selected");
	  
	  
	  driver.close();
	  
  }

}
