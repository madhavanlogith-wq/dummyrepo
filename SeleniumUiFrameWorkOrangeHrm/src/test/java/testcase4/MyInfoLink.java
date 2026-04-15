package testcase4;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

public class MyInfoLink {
	WebDriver driver=null;
	@Test
	public void launchBrowser() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@Test
	public void login() {
		// login orange hrm
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	
	@Test
	public void myInfoLink() {
		driver.findElement(By.xpath("//a[@href='/web/index.php/pim/viewMyDetails']")).click();
		driver.findElement(By.name("firstName")).sendKeys("Albert");
		driver.findElement(By.name("lastName")).sendKeys("Einstiens");
		WebElement label=driver.findElement(By.xpath("//label[contains(text(),'Employee Id')]"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(label)).sendKeys(Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE);
	}
	
	
}
