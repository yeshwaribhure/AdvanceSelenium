package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

	public class TestCase1 {
		public static ChromeDriver driver = null;
			
			public static void preCondition() throws InterruptedException {
				driver = new ChromeDriver();
				
				driver.manage().window().maximize();
				driver.get("https://demowebshop.tricentis.com/");
				Thread.sleep(2000);
			}
			public static void login(){
				driver.findElement(By.className("ico-login")).click();
				driver.findElement(By.id("Email")).sendKeys("yesh06@gail.com");
				driver.findElement(By.name("Password")).sendKeys("yesh");
				driver.findElement(By.cssSelector(".button-1.login-button")).click();
			}
			public static void logout() {
				driver.findElement(By.linkText("Log out")).click();
			}
			public static void postCondition() {
				driver.close();
			}
	
}
