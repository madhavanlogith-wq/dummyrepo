package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathMethodAttributr {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://chatgpt.com/");
		Thread.sleep(2000);
		////p[@class='placeholder']
		WebElement chat=driver.findElement(By.xpath("//p[@class='placeholder']"));
		chat.sendKeys("the paradise");
		chat.click();
	}
}
