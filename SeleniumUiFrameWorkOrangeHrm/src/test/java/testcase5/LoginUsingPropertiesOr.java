package testcase5;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginUsingPropertiesOr {
	WebDriver driver;
	@Test
	public void login() throws IOException {
		FileInputStream fis = new FileInputStream(" D:/SELENIUM/SeleniumUiFrameWorkOrangeHrm/src/main/resources/test.txt");
		Properties prop = new Properties();
		prop.load(fis);
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("");
		
	}
}
// D:/SELENIUM/SeleniumUiFrameWorkOrangeHrm/src/main/resources/test.txt