package HandingPOpUps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowOnChildPoPUps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		Thread.sleep(2000);
		//Trigireing a new tab in the same browser window and parallely switching the tab
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://github.com/");
	}
}
