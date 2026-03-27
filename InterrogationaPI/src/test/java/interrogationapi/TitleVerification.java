package interrogationapi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//Fetching the title
		String expectedTitle = "Demo Web Shop";
		String title = driver.getTitle();
		
		// Verification of title
		
		if(title.equals(expectedTitle)) {
			System.out.println("The Navigation is successfull");
		}
		else {
			System.out.println("Navigation is failed");
		}
		
		driver.quit();
	}
}
