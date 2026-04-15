package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ActionsOnDisabledElement1 {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.oracle.com/");
		driver.findElement(By.id("u38searchinput")).click();
		driver.findElement(By.cssSelector("[data-lbl='java']")).click();
		driver.findElement(By.cssSelector("[data-lbl='cta:btt-top-download-java-se']")).click();
		
	}
}
