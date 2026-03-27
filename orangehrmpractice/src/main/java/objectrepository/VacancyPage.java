package objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class VacancyPage {
	@FindBy(xpath = "(//input[@data-v-1f99f73c])[2]")
	private WebElement vancancyName;
	
	@FindBy(css = "[class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")
	private WebElement jobTitle;
	
	@FindBy(css = "[class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']")
	private WebElement description;
	
	@FindBy(css = "[placeholder='Type for hints...']")
	private WebElement hiringManager;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[3]")
	private WebElement noOfPositions;
	
	@FindBy(css = "[type='submit']")
	private WebElement saveBtn;

	public WebElement getVancancyName() {
		return vancancyName;
	}

	public void setVancancyName(String vacancyName) {
		getVancancyName().sendKeys(vacancyName);
	}

	public WebElement getJobTitle() {
		return jobTitle;
	}

	public void clickJobTitle() {
		getJobTitle().click();
	}

	public WebElement getDescription() {
		return description;
	}

	public void setDescription(String description) {
		getDescription().sendKeys(description);
	}

	public WebElement getHiringManager() {
		return hiringManager;
	}

	public void setHiringManager(String hiringManager) {
		getHiringManager().sendKeys(hiringManager);
	}

	public WebElement getNoOfPositions() {
		return noOfPositions;
	}

	public void setNoOfPositions(String noOfPositions) {
		getNoOfPositions().sendKeys(noOfPositions);
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void clickSaveBtn() {
		getSaveBtn().click();
	}
	
	public void addVacancy(String validateVacancyName , String validateDescription , String validateHiringManager,String validateNoOfPositions) {
		setVancancyName(validateVacancyName);
		clickJobTitle();
		setDescription(validateDescription);
		setHiringManager(validateHiringManager);
		setNoOfPositions(validateNoOfPositions);
		clickSaveBtn();	
	}
	
}
