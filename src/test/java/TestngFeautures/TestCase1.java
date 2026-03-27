package TestngFeautures;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import com.crm.BaseClass.DwsLogin;

public class TestCase1 extends DwsLogin{
	@Test
	public void tc_001() throws InterruptedException{
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads']")).click();
	}
	@Test
	public  void tc_002() {
		System.out.println("tc_002");
	}
	@Test
	public void tc_003() {
		System.out.println("tc_003");
	}

}
