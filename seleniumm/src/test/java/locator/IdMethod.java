package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdMethod {
	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.google.com/");
//		Thread.sleep(2000);
//		
//		WebElement search= driver.findElement(By.id("APjFqb"));
//		search.sendKeys("selenium",Keys.ENTER);
//		Thread.sleep(2000);
		// yahoo search engine
//		WebDriver driver1=new ChromeDriver();
//		driver1.get("https://duckduckgo.com/");
//		WebElement search1=driver1.findElement(By.id("searchbox_input"));
//		search1.sendKeys("gold rate");
//		
		WebDriver driver2=new ChromeDriver();
		driver2.get("https://leetcode.com/");
		WebElement search2=driver2.findElement(By.name("WebDriver driver1=new ChromeDriver();\r\n"
				+ "		driver1.get(\"https://duckduckgo.com/\");\r\n"
				+ "		WebElement search1=driver1.findElement(By.id(\"searchbox_input\"));\r\n"
				+ "		search1.sendKeys(\"gold rate\");"));
		search2.sendKeys("Array");
	}
}
