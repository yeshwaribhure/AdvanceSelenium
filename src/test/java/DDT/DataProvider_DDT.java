package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_DDT {
	@DataProvider (name="dwslogim")
	public Object[][] sender() throws EncryptedDocumentException, IOException {
//	Object [][] obj = new Object[3][2];
	
//		from excel sheet 
	FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Desktop\\Sele_Exel");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	
//	to read a size of excel sheet
	int row= sh.getPhysicalNumberOfRows();
	int colum=sh.getRow(0).getPhysicalNumberOfCells();
	System.out.println(row+"==="+colum);
	Object[][]obj1 = new Object[row][colum];
	
//	by using for each loop
	for(int i=0;i<row;i++) {
		for(int j=0;j<colum;j++) {
			obj1[i][j]=sh.getRow(i).getCell(j).toString();
		}
	}
			
//	sh.getRow(0).getCell(1).toString();
//	obj[0][0]=sh.getRow(0).getCell(0).toString();
//	obj[0][1]=sh.getRow(0).getCell(1).toString();
//	obj[1][0]=sh.getRow(1).getCell(0).toString();
//	obj[1][0]=sh.getRow(1).getCell(1).toString();
//	obj[2][0]=sh.getRow(2).getCell(0).toString();
//	obj[2][1]=sh.getRow(2).getCell(1).toString();
		return obj1;
	}
	 
	@Test (dataProvider = "dwslogin")
	public void reciver(String username, String password) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("username");
        driver.findElement(By.id("Password")).sendKeys("password");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();
        Thread.sleep(3000);
       
	}
}
