package navigation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateFrontAndBack {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		//Navigating to big basket
		driver.navigate().to("https://www.bigbasket.com");
		Thread.sleep(3000);
		//Navigate to Ajio
		driver.navigate().to("https://www.ajio.com/");
		//Navigate to BigBasket and verifying
		driver.navigate().back();
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		//Navigate to ajio forward and Verify
		driver.navigate().forward();
		Thread.sleep(2000);

		driver.quit();
	}
}
