package interrogationapi;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandlerMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		String webPage=driver.getWindowHandle();
		System.out.println(webPage);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[contains(text(),'UI Testing Concepts')]/..//div[@class='w-[9rem] h-[2.2rem] flex relative items-center']")).click();
		Thread.sleep(2000);
		Set<String> allWindow= driver.getWindowHandles();
		System.out.println(allWindow);
		Thread.sleep(2000);
		driver.quit();
	}
}
