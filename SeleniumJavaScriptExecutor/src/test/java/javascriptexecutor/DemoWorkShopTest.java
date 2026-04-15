package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWorkShopTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement search =driver.findElement(By.cssSelector("[class='search-box-text ui-autocomplete-input']"));
		WebElement btn=driver.findElement(By.cssSelector("[value='Search']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].value='Mobiles'",search);
//		js.executeScript("arguments[0].click()", btn);
		js.executeScript("arguments[0].value='Mobile';arguments[1].click();",search,btn);
//		driver.quit();
	}
}
