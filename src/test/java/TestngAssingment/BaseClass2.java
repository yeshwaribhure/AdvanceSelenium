package TestngAssingment;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;

	public class BaseClass2 {

	    WebDriver driver;

	    @BeforeMethod
	    public void preCondition() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("test123");
	        driver.findElement(By.xpath("//input[@value='Log in']")).click();
	    }

	    @AfterMethod
	    public void postCondition() {
	        driver.findElement(By.linkText("Log out")).click();

	        driver.close();
	    }
	

}
