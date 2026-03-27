package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllOption {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		WebElement listbox=driver.findElement(By.id("cars"));
		Select sel = new Select(listbox);
		sel.selectByVisibleText("Audi");
		sel.selectByVisibleText("Saab");
		sel.selectByVisibleText("Volvo");
		
		//Verifying if all the options above are selected or not
		
		List<WebElement> allSelectedOption=sel.getAllSelectedOptions();
		for(WebElement list:allSelectedOption ) {
			System.out.println(list.getText());
		}
		driver.quit();
	}
}
