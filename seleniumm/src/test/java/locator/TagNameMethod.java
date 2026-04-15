package locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameMethod {
	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.google.com/");
//		Thread.sleep(3000);
//		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
//		for(WebElement link:allLinks) {
//		
//			System.out.println(link.getText());
//		}
//		
//		for(WebElement link:allLinks) {
//			link.click();
//			driver.close();
//		}
		
		WebDriver driver2 = new ChromeDriver();
		driver2.get("https://demo.automationtesting.in/Register.html");
		for(WebElement link: driver2.findElements(By.tagName("input"))) {
			System.out.println(link.getText());
		}
	}
}
