package GenerocUtility;

import java.io.IOException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectrepository.DashBoardPage;
import objectrepository.LoginPage;


public class BaseClass {
    public WebDriver driver = null;
    public WebDriverUtility wdu = null;
    public LoginPage loginPage = null;
    public DashBoardPage dsp = null;
    public Actions actions = null;
    public FileUtility fiu=new  FileUtility();
	
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("--- Executing Suite ---", true);
	}
	@BeforeTest
	public void beforeTest() throws IOException {
		Reporter.log("--- Executing Test ---", true);
	}
	
	@BeforeClass
	public void configBeforeClass() throws IOException {
		Reporter.log("--- Executing Class ---", true);
		
		String browser = fiu.getPropertyKeyValue("browser");
		if(browser.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.equals("edge")) {
			driver = new EdgeDriver();
		}
		wdu = new WebDriverUtility(driver);
		wdu.waitForElementsToLoad(20);
		wdu.configMaximizeBrowser();
	}
	
	@BeforeMethod
	public void configBeforeMethod() throws IOException {
		Reporter.log("--- Executing Method ---", true);
		
		String url = fiu.getPropertyKeyValue("url");
		String validUserName = fiu.getPropertyKeyValue("username");
		String validPassword = fiu.getPropertyKeyValue("password");
		//login
		wdu.navigateToApplication(url);
		LoginPage lp = new LoginPage(driver);
		lp.login(validUserName, validPassword);
		Reporter.log("--- Logged in Successfully ---", true);
	}
	@AfterMethod
	public void afterMethod() {
		Reporter.log("--- Executing after method ---", true);
		dsp.clickLogoutLink();
		Reporter.log("--- Logged Out Successfully  ---", true);
	}
	@AfterClass
	public void afterClass() {
		Reporter.log("--- Executing after Class ---", true);
		wdu.closingBrowserWindow();
		Reporter.log("QUITTED BROWSER");
	}
	@AfterTest
	public void afterTest() {
		Reporter.log("--- Executing after test ---", true);
	}
	@AfterSuite
	public void afterSuite() {
		Reporter.log("--- Executing after suite ---", true);
	}
}