package testcase5;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class PracticeFile {
	@Test
	public void readData() throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/OrangeHrmCommonData/commomdata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String URL = prop.getProperty("url");
		String Browser=prop.getProperty("browser");
		String ValidUserName=prop.getProperty("username");
		String validPassword =prop.getProperty("password");
		
		System.out.println("The default browser for testing is " + URL);
		System.out.println("The  browser for testing is " + Browser);
		System.out.println("The  username for testing is " + ValidUserName);
		System.out.println("The  password for testing is " + validPassword);
		
		FileOutputStream fos = new FileOutputStream("./src/test/resources/OrangeHrmCommonData/commomdata.properties");
		prop.setProperty(ValidUserName, validPassword);
		prop.store(fos);
	}
}
