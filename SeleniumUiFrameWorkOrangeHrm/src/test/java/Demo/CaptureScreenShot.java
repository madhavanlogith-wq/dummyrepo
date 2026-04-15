package Demo;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import GenerocUtility.FileUtility;
import GenerocUtility.WebDriverUtility;
import freemarker.template.SimpleDate;
import objectrepository.DashBoardPage;
import objectrepository.LoginPage;

public class CaptureScreenShot {
	@Test
	public void screenShot() throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		WebDriverUtility wu = new WebDriverUtility(driver);
		LoginPage lp = new LoginPage(driver);
		FileUtility fs = new FileUtility();
		DashBoardPage dsp =new DashBoardPage(driver);
		//Creating a method for time-stamp
		String timestamp  = new SimpleDateFormat("yyyy-MM-dd[hh-mm-ss]").format(new Date());
		wu.configMaximizeBrowser();
		wu.waitForElementsToLoad(20);
		wu.navigateToApplication(fs.getPropertyKeyValue("url"));
		lp.login(fs.getPropertyKeyValue("username"),fs.getPropertyKeyValue("password"));
		Thread.sleep(5000);
		//Capture the screenshot of Home Page
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm=new File("./reports/dashboard"+timestamp+".png");
		FileHandler.copy(temp, perm); 
		
		//Capture the screenshot of web element
		WebElement pimLink = dsp.getPi
				m();
		File temsrc = pimLink.getScreenshotAs(OutputType.FILE);
		File permTrg = new File("./reports/pimLink"+timestamp+".png");
		FileHandler.copy(temsrc, permTrg);
	}
}
