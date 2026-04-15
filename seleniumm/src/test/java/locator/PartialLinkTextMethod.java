package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialLinkTextMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://elcot.tn.gov.in/");
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("About")).click();
	}
}
 