package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByMultipleAttribute {
	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.findElement(By.xpath("")).click();
		
		WebDriver driver2= new ChromeDriver();
		driver2.get("https://demowebshop.tricentis.com/");
//		driver2.findElement(By.partialLinkText")).click();
		Thread.sleep(3000);
//		driver2.findElement(By.xpath("//strong[contains(text(),'Featured products')]/../..//a[contains(text(),'Build your own computer')]")).click();
		driver2.findElement(By.xpath("//div[@class='item-box']/following-sibling::div//a[@title='Show details for 14.1-inch Laptop']")).click();
	}
}
