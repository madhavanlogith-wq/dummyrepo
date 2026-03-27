package webelementapi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SteleElement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement searchFd = driver.findElement(By.id("small-searchterms"));
		searchFd.sendKeys("book");
		driver.navigate().refresh();
		driver.findElement(By.id("small-searchterms")).sendKeys("stale refference exception");
	}
}
