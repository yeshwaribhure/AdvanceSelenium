package Asseertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;


public class NewUserOrange {
	
    @Test
    public void main() throws InterruptedException {
    	
    	WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1000);

//        admin
	    driver.findElement(By.xpath("//span[text()='Admin']")).click();
	    Thread.sleep(1000);

//	    add user
	    driver.findElement(By.xpath("//button[text()=' Add ']")).click();
	    Thread.sleep(1000);

	    Actions act = new Actions(driver);

//      user role
     driver.findElement(By.xpath("(//div[@tabindex='0'])[1]")).click();
     act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

//      status
     driver.findElement(By.xpath("(//div[@tabindex='0'])[2]")).click();
     act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
     
     
//   emp name	
     driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("John");
     Thread.sleep(6000);
     act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
     

//      username
// 	dynamic 
//     	String name = "suru"+(int)(Math.random()*1000);
     	String name = "suru" + System.currentTimeMillis();
		WebElement username = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
		username.sendKeys(name);

//      password
     driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("suru@123");

//   confirm password
     driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("suru@123");

//      save
     driver.findElement(By.xpath("//button[@type='submit']")).click();

//search  

     try {
//          enter username 
         driver.findElement(By.xpath("//label[text()='Username']/following::input[1]")).clear();
         driver.findElement(By.xpath("//label[text()='Username']/following::input[1]")).sendKeys(name);
         
         driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

         Thread.sleep(3000);

//          check 
         driver.findElement(By.xpath("//div[contains(text(),'"+name+"')]"));

         System.out.println("User found successfully");

     } catch (Exception e) {
         System.out.println("User not found");
     }
     
     
     
     
     driver.quit();
	 }
	

}
