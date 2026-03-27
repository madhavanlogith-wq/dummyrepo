package interrogationapi;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSizeMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		
		WebElement search_btn=driver.findElement(By.id("nav-search-submit-button"));
		org.openqa.selenium.Dimension dims = search_btn.getSize();
		System.out.println(dims.getHeight());
		System.out.println(dims.height);
		System.out.println(dims.getWidth());
		System.out.println(dims.width);
		System.out.println(search_btn.getCssValue("height"));
		driver.quit();
	}
}
