package webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningGetMethods extends Thread{
	public static void main(String[] args) throws InterruptedException {
		//Launching the Browser
		WebDriver driver=new ChromeDriver();
		//Navigate to youtube
		driver.get("https://www.youtube.com/");
		//Fetching the title of the webpage
//		String title=driver.getTitle();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		driver.get("https://www.amazon.com/");
		System.out.println(driver.getTitle());
	}
}
