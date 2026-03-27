package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {
	WebDriver driver;
	public PimPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement clickPIM;

	public WebElement getClickPIM() {
		return clickPIM;
	}

	public void setClickPIM() {
		getClickPIM().click();
	}
	
}
