package mousehover;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
 //mouse hover actions 
public class practicemousehover {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		WebElement popular= driver.findElement(By.xpath("//span[text()='Login']"));
		WebElement Jwellery= driver.findElement(By.cssSelector("[href='/account/orders?link=home_orders']"));
		Actions act = new Actions(driver);
		act.moveToElement(popular).moveToElement(Jwellery).build().perform();
		
	}
}
