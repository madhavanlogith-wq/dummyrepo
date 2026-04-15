package testcase1;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

public class OrangeHrm {
	WebDriver driver = null;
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
	@Test(dependsOnMethods = "login")
	public void addUser() throws InterruptedException {
		//click on the pin  option
		
		driver.findElement(By.xpath("//a[@href='/web/index.php/pim/viewPimModule']")).click();
		// click on the +Add button
		driver.findElement(By.cssSelector("[class='oxd-icon bi-plus oxd-button-icon']")).click();
		//Enter the Employee details on given form
		driver.findElement(By.name("firstName")).sendKeys("Harry");
		driver.findElement(By.name("middleName")).sendKeys("Root");
		driver.findElement(By.name("lastName")).sendKeys("brook");
		// relative locator to get the input below
		WebElement empId=driver.findElement(By.xpath("//label[contains(text(),'Employee Id')]"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(empId)).sendKeys("0012");
		
		// click on the toggle
		
		driver.findElement(By.xpath("//span[@data-v-8e4757dc]")).click();
		//Enter the user details
		WebElement userName= driver.findElement(By.xpath("//label[contains(text(),'Username')]"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(userName)).sendKeys("Steve");
		
		WebElement password= driver.findElement(By.xpath("//label[contains(text(),'Password')]"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(password)).sendKeys("Steve123");
		
		WebElement confirm_password= driver.findElement(By.xpath("//label[contains(text(),'Confirm Password')]"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(confirm_password)).sendKeys("Steve123");
		
		// click on the save button
		driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
		
		// click on admin
		
		driver.findElement(By.xpath("//a[@href='/web/index.php/admin/viewAdminModule']")).click();
		
		// check on the admin
		
		WebElement userName1= driver.findElement(By.xpath("//label[contains(text(),'Username')]"));
		WebElement uinput=driver.findElement(RelativeLocator.with(By.tagName("input")).below(userName1));
		uinput.sendKeys("steve");
		WebElement drop= driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]"));
		Actions action = new Actions(driver);
		action.moveToElement(drop).click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();

		WebElement emp_Name=driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
		action.moveToElement(emp_Name).click().sendKeys("Harry Root brook").build().perform();
		
		WebElement drop2= driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]"));
		
		action.moveToElement(drop2).click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).click().build().perform();
		
		driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
	}
}
