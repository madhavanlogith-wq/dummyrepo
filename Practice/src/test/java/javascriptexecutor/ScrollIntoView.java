package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollIntoView {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor js =(JavascriptExecutor) driver ;
		WebElement element = driver.findElement(By.xpath("//a[contains(text(),'$25 Virtual Gift Card')]"));
		js.executeScript("arguments[0].scrollIntoView(true)", element);
		
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(false)", element);
		Thread.sleep(2000);
	}
}
