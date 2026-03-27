package Asseertion;

//import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
//import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertTask {
  @Test
  public void main() throws InterruptedException {
	  String expected_url="https://demowebshop.tricentis.com";
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://demowebshop.tricentis.com/");
	  Thread.sleep(2000);
	  
	  String actual_url=driver.getCurrentUrl();
	  
//	  assertEquals
//	  assertEquals(actual_url, expected_url);
	  
//	  assertNotEquals
	  assertNotEquals(actual_url, expected_url);
	  System.out.println("i am in dws");
	  
//	  assertTrue
	  WebElement good = driver.findElement(By.id("pollanswers-2"));
//	  excellent.click();
//	  assertTrue(good.isSelected(), "Good radio button is not selected");
//	  System.out.println("Good radio button is selected");
	  
//	  assertFalse
	  assertFalse(good.isSelected(),"Excellent radio button is  selected" );
	  System.out.println("Good radio button is not selected");
	  
	  driver.close();
  }
}
