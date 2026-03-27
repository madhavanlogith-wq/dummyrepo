package GenerocUtility;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

import freemarker.template.SimpleDate;

public class ScreenShotUtility {
	WebDriver driver;
	public ScreenShotUtility(WebDriver driver) {
		this.driver = driver;
	}
	public String captureScreenShot(WebDriver driver , String testName) {
		String timeStamp=new SimpleDateFormat("yyyy-MM-dd[hh-mm-ss]").format(new Date());
		String path = System.getProperty("./Reports"+timeStamp+".png");
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		try {
			File perm = new File(path);
			FileHandler.copy(temp, perm);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return path;
	}
	
	//Capture web Element
	public String captureScreenShot(WebElement element , String elementName) {
		String timeStamp=new SimpleDateFormat("yyyy-MM-dd[hh-mm-ss]").format(new Date());
		String path = System.getProperty("./Reports"+timeStamp+".png");
		File temp = element.getScreenshotAs(OutputType.FILE);
		try {
			File perm = new File(path);
			FileHandler.copy(temp, perm);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return path;
	}
}
