package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VacanciesPage {
	WebDriver driver;
	
	public VacanciesPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "(//a[@class='oxd-topbar-body-nav-tab-item'])[2]")
	WebElement vancanciesLink;
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	WebElement addButton;
	
	public WebElement getVancanciesLink() {
		return vancanciesLink;
	}

	public void clickVancanciesLink() {
		getVancanciesLink().click();
	}

	public WebElement getAddButton() {
		return addButton;
	}

	public void clickAddButton() {
		getAddButton().click();
	}
	
	// Business logic
	public void clickVacancies() {
		clickVancanciesLink();
		clickAddButton();
	}
	
}
