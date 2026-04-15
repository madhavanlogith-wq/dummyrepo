package RelativeLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class QSpider {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui");
		Thread.sleep(2000);
		WebElement Register= driver.findElement(By.xpath("//h1[contains(text(),'Register')]"));
		Thread.sleep(2000);
		WebElement Name=driver.findElement(RelativeLocator.with(By.tagName("input")).below(Register));
		Name.sendKeys("Madhavan");
		Thread.sleep(2000);
		WebElement Email=driver.findElement(RelativeLocator.with(By.tagName("input")).below(Name));
		Email.sendKeys("madhavan@gmail.com");
		Thread.sleep(2000);
		WebElement Password=driver.findElement(RelativeLocator.with(By.tagName("input")).below(Email));
		Password.sendKeys("virat100Odi");
		driver.findElement(RelativeLocator.with(By.tagName("button")).below(Password)).click();
		
	}
}
