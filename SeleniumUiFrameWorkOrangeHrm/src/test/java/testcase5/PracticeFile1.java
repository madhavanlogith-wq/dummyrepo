package testcase5;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class PracticeFile1 {
	@Test
	public void login() throws FileNotFoundException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		
		FileInputStream fis = new FileInputStream("./src/test/resources/OrangeHrmCommonData/commomdata.properties");
		
	}
}
