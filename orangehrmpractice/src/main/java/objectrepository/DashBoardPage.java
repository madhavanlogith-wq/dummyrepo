package objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashBoardPage {
	@FindBy(css = "[href='/web/index.php/recruitment/viewRecruitmentModule']")
	WebElement recuirementLink;
	
	// Logout 
	@FindBy(css = "[class='oxd-userdropdown-tab']")
	WebElement clickProfile;
	
	@FindBy(css = "[href='/web/index.php/auth/logout']")
	WebElement logout;
	
	public WebElement getRecuirementLink() {
		return recuirementLink;
	}

	public void clickRecuirementLink() {
		getRecuirementLink().click();
	}

	public WebElement getClickProfile() {
		return clickProfile;
	}

	public void clickProfile(String clickProfile) {
		getClickProfile().click();
	}

	public WebElement getLogout() {
		return logout;
	}

	public void clickLogout(WebElement logout) {
		getLogout().click();
	}

	
	
	
}
