package objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RecruitmentPage {
	
	@FindBy(xpath = "(//a[@class='oxd-topbar-body-nav-tab-item'])[2]")
	WebElement Vacancies;
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	WebElement addBtn;

	public WebElement getVacancies() {
		return Vacancies;
	}

	public void clickVacancies() {
		getVacancies().click();
	}

	public WebElement getAddBtn() {
		return addBtn;
	}

	public void clickAddBtn() {
		getAddBtn().click();
	}
	
	public void clickAddOnVacancy() {
		clickVacancies();
		clickAddBtn();
	}
	
}
