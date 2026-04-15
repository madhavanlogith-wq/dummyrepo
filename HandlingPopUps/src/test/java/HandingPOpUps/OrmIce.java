package HandingPOpUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrmIce {
	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://icehrmpro.gamonoid.com/login.php");
	        driver.findElement(By.cssSelector("[class='btn btn-info btn-medium w-100 text-uppercase']")).click();
	        driver.findElement(By.id("username")).sendKeys("user");
	        driver.findElement(By.id("password")).sendKeys("pwd");
	        driver.findElement(By.cssSelector("[class='btn btn-info btn-medium w-100 text-uppercase']")).click();
	        driver.findElement(By.id("username")).clear();
	        driver.findElement(By.id("password")).clear();
	        driver.findElement(By.id("username")).sendKeys("admin");
	        driver.findElement(By.id("password")).sendKeys("admin");
	        driver.findElement(By.cssSelector("[class='btn btn-info btn-medium w-100 text-uppercase']")).click();
	        driver.findElement(By.xpath("//span[text()='Employees']")).click();
	        driver.findElement(By.xpath("//a[@href='https://icehrmpro.gamonoid.com/?g=admin&n=employees&m=admin_Employees']")).click();
	        driver.findElement(By.id("tabEmployeeSkill")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//span[text() =(' Add New')]/..")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.id("rc_select_1")).sendKeys("IceHrm Employee");
	        driver.findElement(By.id("rc_select_1")).sendKeys(Keys.ENTER);
	        driver.findElement(By.id("rc_select_2")).sendKeys("Databases");
	        Thread.sleep(1000);
	        driver.findElement(By.id("rc_select_2")).sendKeys(Keys.ENTER);
	        driver.findElement(By.id("details")).sendKeys("Test skill details");
	        driver.findElement(By.xpath("//span[text()='Save']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.cssSelector("[class='glyphicon glyphicon-user']")).click();
	        driver.findElement(By.xpath("//a[text()='Sign out']")).click();
	        driver.quit();
	}
}
