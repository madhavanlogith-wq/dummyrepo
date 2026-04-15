package HandlingFileUploadPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUploadPopUp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		Thread.sleep(6000);
		//Avoiding  the  file upload popup
		driver.findElement(By.id("resume")).sendKeys("D:\\file.enc");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[class=\"uploadResume resman-btn-primary resman-btn-small\"]")).sendKeys("D:\\file.enc");
		driver.quit();
	}
}
