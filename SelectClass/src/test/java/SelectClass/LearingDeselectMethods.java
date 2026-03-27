package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearingDeselectMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(2000);
		/** 
		 * 
		 * 
		 * **/
		Select sel=new Select(driver.findElement(By.id("select-multiple-native")));
		sel.selectByVisibleText("Mens Cotton Jacket...");
		sel.deselectByVisibleText("Mens Casual Slim Fit...");
		Thread.sleep(2000);
		//Deselect By Index
		sel.deselectByIndex(6);;
		Thread.sleep(2000);
		
		//Deselect By Value 
		sel.deselectByValue("Mens Cotton Jacket...");
		Thread.sleep(2000);
		
	}
}
