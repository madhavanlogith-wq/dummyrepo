package interrogationapi;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		driver.findElement(By.xpath("//a[contains(text(),'Facebook')]")).click();
//		Thread.sleep(2000);
//		driver.navigate().back();
		driver.findElement(By.xpath("//a[contains(text(),'Twitter')]")).click();
		Set<String> allWebElements=driver.getWindowHandles();
		// remove the parent
		allWebElements.remove(parent);
		for(String str:allWebElements) {
			driver.switchTo().window(str);
			String title=driver.getTitle();
			System.out.println(" get id " + str);
			System.out.println(" get title " + title);
		}
		driver.quit();
	}
}
