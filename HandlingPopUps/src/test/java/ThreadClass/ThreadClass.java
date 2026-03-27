package ThreadClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThreadClass {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("httos://amazon.com");
		//sleep(long millis)
		Thread.sleep(2000);
		driver.navigate().to("https://www.ebay.com/");
		//sleep(long millis,int nano)
		Thread.sleep(1500,100);
		driver.navigate().to("https://www.shoppersstack.com/");
		//sleep(duration)
		Thread.sleep(Duration.ofSeconds(5));
	}
}
