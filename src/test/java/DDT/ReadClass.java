package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadClass {
	@Test
	public class Readproperties {
		
		@Test
		public void properties() throws IOException{
//			step1 : create object for properties
			Properties prop = new Properties();
//			step2 : Create stream 
//													(. \\represent parent path)
			FileInputStream fis = new FileInputStream(".\\src\\main\\resources\\configuration.properties");
//			add properties with help of (load)
//			step3 : load inside properties
			prop.load(fis);
//			step4 : read data
			String browser = prop.getProperty("browser");
			System.out.println(browser);
			String url = prop.getProperty("url");
			System.out.println(url);
			String username = prop.getProperty("username");
			System.out.println(username);
			String password = prop.getProperty("password");
			System.out.println(password);
			
		}
	}

}
