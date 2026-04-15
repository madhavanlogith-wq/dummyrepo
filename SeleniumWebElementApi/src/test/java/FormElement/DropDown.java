package FormElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		WebElement selector=driver.findElement(By.id("Skills"));
		Select sct=new Select(selector);
		Thread.sleep(2000);
//		sct.selectByVisibleText("Adobe Photoshop");
//		List<WebElement> selectors= driver.findElements(By.id("Skills"));
//		
//		int count=0;
//		for(WebElement li:selectors) {
//			if(count<=9) {
//				li.sendKeys(Keys.ARROW_DOWN);
//			}
//			else {
//				break;
//			}
//			count++;
//		} Keys.Arrow_Down, Keys.Enter
		
		List<WebElement> options = sct.getOptions();

		for(int i = 0; i < 10 && i < options.size(); i++) {

		    sct.selectByIndex(i);
		    System.out.println(options.get(i).getText());
		    Thread.sleep(1000);
		}
	}
}
