package Tasks;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		WebElement hLink= driver.findElement(By.linkText("OrangeHRM, Inc"));
		Thread.sleep(2000);
		String parentId=driver.getWindowHandle();
		hLink.click();
		Set<String> allWindow= driver.getWindowHandles();
		for(String cBrowser : allWindow) {
			driver.switchTo().window(cBrowser);
		}
		if(driver.getCurrentUrl().contains("orangehrm.com")) {
			System.out.println("This url contains orangehrm.com");
		}
		else {
			System.out.println("This page doesn't contains the url");
		}
		String title = driver.getTitle();
		if(title!="") {
			System.out.println("This page contains title");
		}
		else {
			System.out.println("This page title is empty");
		}
		
		driver.close();
		driver.switchTo().window(parentId);
		if(driver.findElement(By.id("username")).isDisplayed()) {
			System.out.println("This page is displayed");
		}
		Thread.sleep(2000);
		driver.quit();
	}
	
}
