package Demo;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import GenerocUtility.FileUtility;
import GenerocUtility.WebDriverUtility;
import objectrepository.LoginPage;

public class LoginTest {
	
	@Test
	public void login() throws IOException {
		ExtentReports extent =  new ExtentReports();
		ExtentSparkReporter spark = new ExtentSparkReporter("./Reports/login_report.html");
		extent.attachReporter(spark);
		ExtentTest test = extent.createTest("Login Test");
		
		WebDriver driver = new ChromeDriver();
		WebDriverUtility wu = new WebDriverUtility(driver);
		FileUtility fu = new FileUtility();
		LoginPage lp = new LoginPage(driver);
		wu.configMaximizeBrowser();
		wu.waitForElementsToLoad(20);
		
		String urlpath = fu.getPropertyKeyValue("url");
		String un = fu.getPropertyKeyValue("username");
		String pass = fu.getPropertyKeyValue("password");
		
		//Navigate to Application
		wu.navigateToApplication(urlpath);
		test.log(Status.INFO, "Navigate to OrangeHrm to login Page");
		//test.info("Navigated to OrangeHRM login page")
		lp.login(un, pass);
		test.log(Status.PASS, "Login Successfull");
		//test.pass("Login Successfull")
		extent.flush();
	}

}
