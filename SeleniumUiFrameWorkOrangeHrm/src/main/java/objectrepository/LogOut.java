package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogOut {
	public WebDriver driver;
	
	public LogOut(WebDriver driver) {
		PageFactory.initElements(driver, this );
	}
	@FindBy(css = "[href='/web/index.php/auth/logout']")
	WebElement logout;
	public WebElement getLogout() {
		return logout;
	}
	public void clickLogout() {
		DashBoardPage dash = new DashBoardPage(driver);
		dash.clickLogoutLink();
		getLogout().click();
	}
	
	
}
