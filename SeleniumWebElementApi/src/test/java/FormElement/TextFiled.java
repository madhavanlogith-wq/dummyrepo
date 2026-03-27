package FormElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextFiled {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		WebElement firstname= driver.findElement(By.cssSelector("[placeholder='first name']"));
		firstname.sendKeys("gokul");
		driver.findElement(By.cssSelector("[placeholder='last name']")).sendKeys("D");
		Thread.sleep(2000);
		firstname.clear();
		Thread.sleep(2000);
		
	}
}
