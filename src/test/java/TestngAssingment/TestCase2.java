package TestngAssingment;

	import java.util.List;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.testng.annotations.Test;

	public class TestCase2 extends BaseClass2 {

	    @Test
	    public void socialMediaTest() throws InterruptedException {
	        String url = driver.getCurrentUrl();
	        if(url.contains("demowebshop")) {
	            System.out.println("User is in DWS page");
	        }
	        Thread.sleep(2000);

//	        social media links 
	        List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

//	        click each link
	        for(WebElement link : links) {
	            link.click();
	            Thread.sleep(2000);
	        }

//	        click create new fb account 
	        driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());
	        driver.findElement(By.linkText("Create new account")).click();
	    }
	

}
