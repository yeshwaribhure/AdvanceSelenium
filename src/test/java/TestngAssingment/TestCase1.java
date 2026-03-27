package TestngAssingment;


	import org.openqa.selenium.By;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	public class TestCase1 extends BaseClass2 {

	    @Test
	    public void giftCardTest() throws InterruptedException {

	        String url = driver.getCurrentUrl();
	        Assert.assertTrue(url.contains("demowebshop"));
	        System.out.println("User is in DWS Page");
	        Thread.sleep(2000);

//	        click 25$ Gift Card
	        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

	        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Rahul");
	        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("rahul@gmail.com");
	        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Yeshwari");
	        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("yeshwari@gmail.com");
	        driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy Birthday");

//	        quantity to 2
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

//Add to Cart
	        driver.findElement(By.id("add-to-cart-button-2")).click();
	        Thread.sleep(2000);

	        String confirmation = driver.findElement(By.xpath("//p[@class='content']")).getText();

	        Assert.assertTrue(confirmation.contains("The product has been added"));
	        System.out.println("25$ Gift Card added successfully to shopping cart");
	    }


}
