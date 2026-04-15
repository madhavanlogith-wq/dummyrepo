package locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathMethodByStartsWith {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		List<WebElement> link=driver.findElements(By.xpath("//a[starts-with(text(),'Digital downloads')]"));
		for(WebElement li:link) {
			li.click();
		}
	}
}
