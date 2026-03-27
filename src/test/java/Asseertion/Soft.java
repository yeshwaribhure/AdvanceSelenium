package Asseertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft {
	public static WebDriver drivre = null;
  @Test
  	public void main()throws InterruptedException {
	  SoftAssert soft = new SoftAssert();
		  
//		  assertNull
		  soft.assertNull(drivre, "It does not contain null");
		  System.out.println("it contains null");
		  
		  String expected_url="https://demowebshop.tricentis.com/";
		  
//		  assertNotNull
		  drivre=new ChromeDriver();
		  soft.assertNotNull(drivre, "It does not contain null");
		  System.out.println("it contains not null");
		 
		  drivre.manage().window().maximize();
		  drivre.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  drivre.get("https://demowebshop.tricentis.com");
		  Thread.sleep(2000);
		  
		  String actual_url = drivre.getCurrentUrl();
		  
//		  assertEquals
		  soft.assertEquals(actual_url, expected_url);   	
		  
//		  assertNotEquals
		  soft.assertNotEquals(actual_url, expected_url);
		  System.out.println("i am in dws");
		  
//		  assertTrue
		  WebElement excellent = drivre.findElement(By.id("pollanswers-1"));
		  excellent.click();
		  soft.assertTrue(excellent.isSelected(), "Excellent radio button is not selected");
//		  System.out.println("Excellent radio button is selected");
		  
//		  assertFalse
		  soft.assertFalse(excellent.isSelected(),"Excellent radio button is  selected" );
//		  System.out.println("Excellent radio button is not selected");
		  
		  drivre.close();


  }
}
