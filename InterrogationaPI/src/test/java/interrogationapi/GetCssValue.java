package interrogationapi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCssValue {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/");
		WebElement logo=driver.findElement(By.xpath("//*[local-name()='svg' and @id='Layer_1']  "));
		String cssValue=logo.getCssValue("vertical-align"); //  if we are not providing the proper value then its has only null
		System.out.println(cssValue);
	}
}
