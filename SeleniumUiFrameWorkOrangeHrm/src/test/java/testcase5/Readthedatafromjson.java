package testcase5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Readthedatafromjson {
	@Test
	public void login() throws IOException {
		String data =new String(Files.readAllBytes(Paths.get("D:/SELENIUM/SeleniumUiFrameWorkOrangeHrm/src/main/resources/loginData.json")));
		JSONObject obj = new JSONObject(data);
		JSONObject loginpage = obj.getJSONObject("login");
		
		// Extract the data to check
		String userTextField = loginpage.getString("un");
		String passTextField = loginpage.getString("pass");
		String loginBtn = loginpage.getString("loginbutton");
		
		// Split the string value to use the locator 
		String[] userloc = userTextField.split(":");
		String[] passLoc =passTextField.split(":");
		String[] loginbuttonloc=loginBtn.split(":");
		
		//Test Script
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//username
		if(userloc[0].equals("name")) {
			driver.findElement(By.name(userloc[1])).sendKeys("Admin");
		}
		//password
		if(passLoc[0].equals("name")) {
			driver.findElement(By.name(passLoc[1])).sendKeys("admin123");
		}
		//login page
		if(loginbuttonloc[0].equals("cssSelector")) {
			driver.findElement(By.cssSelector(loginbuttonloc[1])).click();
			
		}
		
	}
}

// D:/SELENIUM/SeleniumUiFrameWorkOrangeHrm/src/main/resources/loginData.json
