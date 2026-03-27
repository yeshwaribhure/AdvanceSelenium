package com.crm.Listeners;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

	public class BaseClassDws {
	    public static ChromeDriver driver = null;

	    public static void precondition() throws InterruptedException {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        Thread.sleep(1000);
	        driver.get("https://demowebshop.tricentis.com/");
	    }

	    public static void login() {
	        driver.findElement(By.className("ico-login")).click();
	        driver.findElement(By.id("Email")).sendKeys("yesh046@gmail.com");
	        driver.findElement(By.name("Password")).sendKeys("yesh04");
	        driver.findElement(By.cssSelector(".button-1.login-button")).click();
	    }

	    public static void logout() {
	        driver.findElement(By.linkText("Log out")).click();
	    }

	    public static void postCondition() {
	        driver.quit();
	    }
	

}
