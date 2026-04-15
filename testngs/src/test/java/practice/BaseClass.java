package practice;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	WebDriver driver ;
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("---Executing Suite--",true);
	}
	@BeforeTest
	public void beforetest() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing Test--",true);

	}
	@BeforeClass
	public void beforeclass() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing before class--",true);
		ChromeOptions options = new ChromeOptions();
        options.addArguments("--guest");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        
        // Verification and Login
        driver.get("https://www.saucedemo.com");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

	}
	@BeforeMethod
	public void beforemethod() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing before method--",true);
		

	}
	@AfterMethod
	public void aftermethod() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing after method--",true);

	}
	@AfterClass
	public void afterclass() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing After class --",true);
		driver.findElement(By.id("react-burger-menu-btn")).click();
    	driver.findElement(By.xpath("//a[text()='Logout']")).click();

	}
	@AfterTest
	public void aftertest() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing After test--",true);

	}
	@AfterSuite
	public void aftersuite() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing After suite--",true);

	}
	
}
