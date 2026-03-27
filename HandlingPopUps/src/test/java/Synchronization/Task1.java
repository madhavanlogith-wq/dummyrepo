package Synchronization;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		String pId=driver.getWindowHandle();
		String fBook="",yTube="",twitter="";
		driver.findElement(By.xpath("//a[contains(text(),'Fa')]")).click();
		for(String child:driver.getWindowHandles()) {
			if(!child.equals(pId)) {
				fBook=child;
			}
		}
		driver.findElement(By.xpath("//a[contains(text(),'Tw')]")).click();
		for(String child:driver.getWindowHandles()) {
			if(!child.equals(pId) && !child.equals(fBook)) {
				twitter=child;
			}
		}
		driver.findElement(By.xpath("//a[contains(text(),'Y')]")).click();
		
		Set<String> allIds = driver.getWindowHandles();
		String yTubeId="";
		for(String child : allIds) {
			driver.switchTo().window(child);
			System.out.println(driver.getTitle());
			System.out.println(child);
		}
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("Parama sundhari");
		driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
		driver.findElement(By.xpath("//img[@src='https://i.ytimg.com/vi/N4wK3NtVRT0/hq720.jpg?sqp=-oaymwEnCNAFEJQDSFryq4qpAxkIARUAAIhCGAHYAQHiAQoIGBACGAY4AUAB&rs=AOn4CLCwBgtREDKjtWpmkJ5OuFrz71vRXQ']")).click();
		allIds.remove(yTubeId);
		for(String child:allIds) {
			driver.switchTo().window(child);
			driver.close();
		}
		driver.quit();
	}
}
