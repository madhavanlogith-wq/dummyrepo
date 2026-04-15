package HandingPOpUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/search?q=com");
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("[class='button-1 search-box-button']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[class='search-box-text ui-autocomplete-input']")).sendKeys("computers");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[class='button-1 search-box-button']")).click();
		Thread.sleep(2000);
		driver.quit();
	}
}
