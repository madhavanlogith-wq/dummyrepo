package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(2000);
		WebElement drop=driver.findElement(By.id("oldSelectMenu"));
		Select select = new Select(drop);
		for(WebElement li:select.getOptions()) {
			System.out.println(li.getText());
		}
		if(select.isMultiple()) {
			System.out.println("It is multiple elemnt");
		}
		else {
			System.out.println("It is single element ");
		}
		WebElement multiDrop=driver.findElement(By.name("cars"));
		Select mSel = new Select(multiDrop);
		for(WebElement li :  mSel.getOptions()) {
			System.out.println(li.getText());
		}
		if(mSel.isMultiple()) {
			System.out.println("It is multi drop down ");
		}
		else {
			System.out.println("It is single drop down ");
		}
		
		driver.quit();
	}
}
