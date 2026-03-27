package objectrepository;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
	public WebDriver driver;
	public DashBoardPage(WebDriver driver){
		this.driver = driver ;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[@href='/web/index.php/pim/viewPimModule']")
	private WebElement pim;
	
	@FindBy(xpath = "//img[@src='/web/index.php/pim/viewPhoto/empNumber/7']")
	private WebElement logoutLink;
	
	@FindBy(css = "[href='/web/index.php/auth/logout']")
	private WebElement clickLogout;
	public WebElement getPim() {
		return pim;
	}

	public void clickPim() {
		getPim().click();
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public void clickLogoutLink() {
		getLogoutLink().click();
		clickLogout.click();
	}

}
