package Basic;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.bidi.log.Log;
import org.testng.annotations.Test;

public class BaseClass extends TestCase1{
  @Test
  public void giftCart() throws InterruptedException {
	  
	  preCondition();
	  login();
	  
	  driver.findElement(By.xpath("//input[@value='']")).click();
	  driver.findElement(By.xpath("//input[@value='']")).sendKeys("");
	  driver.findElement(By.xpath("//input[@value='']")).sendKeys("");
	  driver.findElement(By.xpath("//input[@value='']")).click();
	  driver.findElement(By.className("")).click();
	  driver.findElement(By.className("")).click();
	  
	  logout();
	  postCondition();
  }
  
  @Test
  public void footer() throws InterruptedException {
	  preCondition();
	  login();
	  
	  Actions act = new Actions(driver);
	  act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
	  List<WebElement> footerElement = driver.findElements(By.xpath("//div[@clas='colum follow-us']/ul/"));
	  for (WebElement ele : footerElement) {
		  ele.click();
		  driver.navigate().back();
		  
	  }
	  
  }
}
