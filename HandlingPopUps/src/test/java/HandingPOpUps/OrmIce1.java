package HandingPOpUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrmIce1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://icehrmpro.gamonoid.com/login.php");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("admin");
		driver.findElement(By.xpath("//button[@onclick='submitLogin();return false;']")).click();
		driver.findElement(By.id("menu_admin_Employees")).click();
		driver.findElement(By.cssSelector("[href=\"https://icehrmpro.gamonoid.com/?g=admin&n=employees&m=admin_Employees\"]")).click();
		driver.findElement(By.xpath("//button[@class='ant-btn css-dev-only-do-not-override-240cud ant-btn-dashed ant-btn-color-default ant-btn-variant-dashed']")).click();
		WebElement ele= driver.findElement(By.id("rc_select_5"));
		ele.click();
		ele.sendKeys(Keys.ARROW_DOWN ,Keys.ENTER);
		driver.findElement(By.xpath("//span[text()='Save']/..")).click();
		WebElement elem=driver.findElement(By.xpath("//div[contains(text(),'Head Office | Pre-Sales Executive')]"));
		if(elem.isDisplayed()) {
			System.out.println("datas are displayed");
		}
		WebElement elems=driver.findElement(By.xpath("//span[text()='Select Job Title']/.."));
		elems.click();
		elems.sendKeys(Keys.ARROW_DOWN ,Keys.ENTER);
		
		if(elems.isDisplayed()) {
			System.out.println("datas are displayed");
		}
		WebElement elems1=driver.findElement(By.xpath("//span[text()='Select Job Title']/.."));
		elems.sendKeys(Keys.ARROW_DOWN ,Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER);
		WebElement elem2=driver.findElement(By.xpath("//div[contains(text(),'Head Office | Pre-Sales Executive')]"));
		if(elem2.isDisplayed()) {
			System.out.println("Datas are displayed");
		}
		else {
			System.out.println("No datas Found");
		}
		driver.findElement(By.cssSelector("[class='glyphicon glyphicon-user']")).click();
		driver.findElement(By.xpath("//a[@href='https://icehrmpro.gamonoid.com/logout.php']")).click();
		
		driver.quit();
	}
}
