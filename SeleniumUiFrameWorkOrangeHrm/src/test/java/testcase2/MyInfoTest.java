package testcase2;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class MyInfoTest {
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
	public void recurit() {
		// Click on recurit
		driver.findElement(By.xpath("//a[@href='/web/index.php/recruitment/viewRecruitmentModule']")).click();
		// Click on the button + add
		driver.findElement(By.xpath("(//button[@type='button'])[5]")).click();
		
		// Fill the details
		driver.findElement(By.name("firstName")).sendKeys("sir");
		driver.findElement(By.name("middleName")).sendKeys("c.v");
		driver.findElement(By.name("lastName")).sendKeys("Raman");
		WebElement selectBtn= driver.findElement(By.xpath("//div[@class='oxd-select-text oxd-select-text--active']"));
		Actions act = new Actions(driver);
		act.moveToElement(selectBtn).click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
		driver.findElement(By.xpath("(//input[@placeholder='Type here'])[1]")).sendKeys("raman@gmail.com");
		driver.findElement(By.xpath("(//input[@placeholder='Type here'])[2]")).sendKeys("+914432769543");
		driver.findElement(By.cssSelector("[class='oxd-file-input-div']")).sendKeys("'C:\\Users\\acer\\Downloads\\DevOops Assignment.pdf\'");
	}
}
