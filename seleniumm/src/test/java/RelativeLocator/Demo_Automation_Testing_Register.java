package RelativeLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Demo_Automation_Testing_Register {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//
		driver.get("https://demo.automationtesting.in/Register.html");
		WebElement firstName=driver.findElement(By.cssSelector("[placeholder='First Name']"));
		firstName.sendKeys("madhavan");
		WebElement lastName=driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(firstName));
		lastName.sendKeys("S");
		WebElement address=driver.findElement(RelativeLocator.with(By.tagName("textarea")).below(lastName));
		address.sendKeys("va da mapula");
	}
}
