package TestngAssingment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCase3 extends BaseClass2 {
	
    @Test
    public void digitalDownloadTest() throws InterruptedException {
    	String url = driver.getCurrentUrl();
	    Assert.assertTrue(url.contains("demowebshop"));
	    System.out.println("User is in DWS Page");
	    driver.findElement(By.linkText("Digital downloads")).click();
	    List<WebElement> addCartButtons = driver.findElements(By.xpath("//input[@value='Add to cart']"));

	        for (WebElement button : addCartButtons) {
	            button.click();
	            Thread.sleep(1000);
	        }

	        driver.findElement(By.linkText("Shopping cart")).click();

//	        Get all prices
	        List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

	        double maxPrice = 0;
	        int index = 0;

	        for (int i = 0; i < prices.size(); i++) {

	            String priceText = prices.get(i).getText().replace("$", "");
	            double price = Double.parseDouble(priceText);

	            if (price > maxPrice) {
	                maxPrice = price;
	                index = i;
	            }
	        }

//	         Remove high product
	        List<WebElement> removeCheckbox = driver.findElements(By.name("removefromcart"));
	        removeCheckbox.get(index).click();
	        driver.findElement(By.name("updatecart")).click();
	        Thread.sleep(2000);
	        
//
	        List<WebElement> updatedPrices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

	        for (WebElement price : updatedPrices) {
	            Assert.assertFalse(price.getText().contains(String.valueOf(maxPrice)));
	        }

	        System.out.println("Highest price product removed successfully");
	    }
	

}
