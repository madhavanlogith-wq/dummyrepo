package GenerocUtility;


import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver;
	WebDriverWait wait;
	public WebDriverUtility(WebDriver driver) {
		this.driver=driver;
	}
	//manage
	//maximize
	public void configMaximizeBrowser() {
		driver.manage().window().maximize();
	}
	public void configMinimizedBrowser() {
		driver.manage().window().minimize();
	}
	public void configFullScreenBrowser() {
		driver.manage().window().fullscreen();
	}
	public Dimension fetchSize() {
		Dimension dimension = driver.manage().window().getSize();
		return dimension;
	}
	public void configBrowserSize(int width , int height) {
		driver.manage().window().setSize(new Dimension(width, height));
	}
	public Point fetchBrowserCoordinates() {
		Point point = driver.manage().window().getPosition();
		return point;
	}
	public void configBrowserCoordinates(int x , int y) {
		driver.manage().window().setPosition(new Point(x, y));
	}
	//Navigate
	//Navigate to
	public void navigateToApplication(String fullUrl) {
		driver.navigate().to(fullUrl);
	}
	//Forward
	public void navigateForward() {
		driver.navigate().forward();
	}
	//BackWard
	public void navigateBackward() {
		driver.navigate().back();
	}
	//Refresh
	public void refreshCurrentPage() {
		driver.navigate().refresh();
	}
	//Get
	public void enterUrl(String url) {
		driver.get(url);
	}
	//Get Title
	public String fetchApplicationTitle() {
		String title = driver.getTitle();
		return title;
	}
	//Get current url
	public String fetchApplicationUrl() {
		String url = driver.getCurrentUrl();
		return url ;
	}
	// close
	public void closingBrowserTab() {
		driver.close();
	}
	//Quit
	public void closingBrowserWindow() {
		driver.quit();
	}
	//timeouts
	public void waitForElementsToLoad(long timesInSecond) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timesInSecond));
	}
	//explicit wait
	public void waitTillTheElementsIsClickable(WebElement element,long maximumTimesToWait) {
		wait=new WebDriverWait(driver, Duration.ofSeconds(maximumTimesToWait));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void waitTillTheElementsIsVisible(WebElement element,long maximumTimesToWait) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(maximumTimesToWait));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	//popups
	public void clickOnAccept() {
		driver.switchTo().alert().accept();
	}
	public void clickOnDismiss() {
		driver.switchTo().alert().dismiss();
	}
	public void typeMessageInJavascriptPopup(String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	public void printJavascriptPopUpMessage() {
		System.out.println(driver.switchTo().alert().getText());
	}
	//Child Window Switching
	public void windowSwitchingByTitle(String getTitle) {
		String parentId= driver.getWindowHandle();
		Set<String> allWindowHandles=driver.getWindowHandles();
		allWindowHandles.remove(parentId);
		for(String window : allWindowHandles) {
			driver.switchTo().window(window);
			if(driver.getTitle().contains(getTitle)) {
				break;
			}
		}
	}
	
	//Child Window Switching
		public void windowSwitchingByUrl(String getCurrentUrl) {
			String parentId= driver.getWindowHandle();
			Set<String> allWindowHandles=driver.getWindowHandles();
			allWindowHandles.remove(parentId);
			for(String window : allWindowHandles) {
				driver.switchTo().window(window);
				if(driver.getCurrentUrl().contains(getCurrentUrl)) {
					break;
				}
			}
		}
	//IFrames
		public void switchToFrameByIndex(int index) {
			driver.switchTo().frame(index);
		}
		public void switchToFrameByIdOrName(String IdOrNameValue) {
			driver.switchTo().frame(IdOrNameValue);
		}
		public void switchToFrameByFrameElement(WebElement frameElement) {
			driver.switchTo().frame(frameElement);
		}
		public void switchBackTheControlToPreviousFrame() {
			driver.switchTo().parentFrame();
		}
		public void switchBackTheControlToMainPage() {
			driver.switchTo().defaultContent();
		}
	
	
}
