package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecruimentPage {
	WebDriver driver;
	public RecruimentPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(css = "[href='/web/index.php/recruitment/viewRecruitmentModule']")
	WebElement recruitmentLink;

	public WebElement getRecruitmentLink() {
		return recruitmentLink;
	}

	public void clickRecruitmentLink() {
		getRecruitmentLink().click();
	}
	
}
