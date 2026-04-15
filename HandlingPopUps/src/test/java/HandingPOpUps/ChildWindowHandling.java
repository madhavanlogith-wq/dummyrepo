package HandingPOpUps;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowHandling {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		Thread.sleep(2000);	
		String parentId= driver.getWindowHandle();
		driver.findElement(By.xpath("https://demoapps.qspiders.com/ui/browser?sublist=0")).click();
		Thread.sleep(2000);
		Set<String> allWindowId=driver.getWindowHandles();
		allWindowId.remove(parentId);
		for(String childId: allWindowId) {
			driver.switchTo().window(childId);
		}
		
		// click to add to cart on the child window
		WebElement addToCart =driver.findElement(By.tagName("button"));
		addToCart.click();
		addToCart.click();
		Thread.sleep(2000);
		// click on cart logo
		WebElement cartlogo =driver.findElement(By.xpath("//*[local-name()='svg'"));
		cartlogo.click();
		Thread.sleep(2000);
		//Click on cart logo
		WebElement shoppingCartList = driver.findElement(By.tagName("h2"));
		
		if(shoppingCartList.isDisplayed()) {
			System.out.println("Test case Status : pass");
		}
		else {
			System.out.println("Test case status :fail");
		}
		driver.close();
	}
}
