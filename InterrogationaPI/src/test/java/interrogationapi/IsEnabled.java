package interrogationapi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.shoppersstack.com/products_page/34");
		Thread.sleep(15000);
		WebElement btn= driver.findElement(By.id("Check"));
		// verifying if the btn kis enabled or disabled
		System.out.println("Is my Button is Enabled " + btn.isEnabled());
		//ISDisplayed(); ---> verify the button is displayed 
		System.out.println("The button is Displayed" + btn.isDisplayed());
		driver.quit();
	}
}
