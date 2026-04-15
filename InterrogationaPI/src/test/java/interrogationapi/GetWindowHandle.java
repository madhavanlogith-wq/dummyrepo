package interrogationapi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		//Retrives the session Id
		System.out.println(driver.getWindowHandle());
		// Refresh the page
		driver.navigate().refresh();
		System.out.println(driver.getWindowHandle());
		driver.quit();
	}
}
