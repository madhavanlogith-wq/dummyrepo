package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollIntoView {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.youtube.com/");
		driver.findElement(By.cssSelector("[class='ytSearchboxComponentInput yt-searchbox-input title']")).sendKeys("openheimer",Keys.ENTER);
		WebElement input2= driver.findElement(By.xpath("(//video[@class='video-stream html5-main-video'])[3]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)",input2);
		Thread.sleep(2000);
		
		js.executeScript("arguments[0].scrollIntoView(false)",input2);
		Thread.sleep(2000);
		
		js.executeScript("arguments[0].scrollIntoView()",input2);
		Thread.sleep(2000);
		
	}
}
