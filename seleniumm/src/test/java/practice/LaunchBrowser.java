package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LaunchBrowser {
	// Launching chrome  Browser
	public static void main(String[] args) {
//		ChromeDriver driver=new ChromeDriver();
//		RemoteWebDriver driver=new ChromeDriver();
		String browser="firefox";
//		WebDriver driver2=new ChromeDriver();
//		WebDriver driver=new FirefoxDriver();
//		WebDriver driver3=new EdgeDriver();
		WebDriver driver=null;
		if(browser.contains("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.contains("edge")) {
			driver=new EdgeDriver();
		}
	}
	
}
