package HiddeNDivisionPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class hiddenPopUp {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[class='ng-tns-c69-9 ui-calendar']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='ui-datepicker-calendar-container ng-tns-c69-9 ng-star-inserted']/descendant::tbody[@class]/child::tr/child::td/child::a[@class='ui-state-default ng-tns-c69-9 ui-state-active ui-state-highlight ng-star-inserted']")).click();
		Thread.sleep(2000);
		driver.quit();
	}
}
