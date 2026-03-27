package genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectrepository.DashBoardPage;
import objectrepository.LoginPage;


public class BaseClass {
	public WebDriver driver = new ChromeDriver();
	LoginPage lp ;
	DashBoardPage dpg;
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("-- before suite ---");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("--- before Test ---");
		
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("--- before class---");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		lp=new LoginPage(driver);
		dpg =new DashBoardPage(driver);
		
	}
	@BeforeMethod
	public void beforeMethod() throws IOException {
		System.out.println("--- before Method ---");

	
		lp.login("Admin", "admin123");
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("--- after Method ---");
		dpg.clickLogoutLink();
	}
	@AfterClass
	public void afterClass() {
		System.out.println("--- after Class ---");
	}
	@AfterSuite
	public void afterSuite() {
		System.out.println("---after suite ---");
	}
}
