package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Main1 {
	
	public static void main(String[] args) throws Exception {
WebDriver driver = new EdgeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Thread.sleep(4000);
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123", Keys.ENTER);
		
		Thread.sleep(10000);
		
		WebElement homepage = driver.findElement(By.xpath("//h6"));
		
		if(homepage.isDisplayed()) {
			System.out.println("Done");
		}else {
			System.out.println("Failed");
		}
		driver.close();
	}
}
