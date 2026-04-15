package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByText {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://leetcode.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Problems')]")).click();
		// starts-with --> //a[starts-with(text(),'Con')]
		// ends-with --> is not supported
	}
}
