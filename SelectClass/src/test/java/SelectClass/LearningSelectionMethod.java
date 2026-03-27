package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearningSelectionMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		//Locating the Skills dropdown
		WebElement dropdown=driver.findElement(By.id("Skills"));
		//Making Object Of Select class
		Select sel = new Select(dropdown);
		//Calling by the select method
		//By index
		sel.selectByIndex(9); // --> void : return type 
		Thread.sleep(2000);
		
		//By value Attribute
		sel.selectByValue("Data Analytics");
		Thread.sleep(2000);
		
		//By Visible Text
		sel.selectByVisibleText("Engineering");
		Thread.sleep(2000);
		
		//By select by contains  visible text
		sel.selectByContainsVisibleText("script");
		Thread.sleep(2000);
		
		//Fetching the options for the drop down
		List<WebElement> allOpt=sel.getOptions();
		for(WebElement opt : allOpt) {
			System.out.println(opt.getText());
			sel.selectByVisibleText(opt.getText());
			Thread.sleep(2000);
		}
	}
}
