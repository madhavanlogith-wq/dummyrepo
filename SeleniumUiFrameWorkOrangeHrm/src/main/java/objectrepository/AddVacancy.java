package objectrepository;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddVacancy {
	WebDriver driver;
	public AddVacancy(WebDriver driver) {
		this.driver = driver ;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	WebElement vacancyName;
	
	@FindBy(css = "[class='oxd-select-text-input']")
	WebElement JobTitle;
	
	@FindBy(css = "[class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']")
	WebElement description;
	
	@FindBy(css = "[placeholder='Type for hints...']")
	WebElement hiringManager;
	
	@FindBy(xpath = "(//input[@data-v-1f99f73c])[3]")
	WebElement noOfPositions;
	
	@FindBy(css = "[type='submit']")
	WebElement saveBtn;

	public WebElement getVacancyName() {
		return vacancyName;
	}

	public void setVacancyName(String validateVacancyName) {
		getVacancyName().sendKeys(validateVacancyName);
	}

	public WebElement getJobTitle() {
		return JobTitle;
	}

	public void clickJobTitle() {
		Actions act = new Actions(driver);
		act.moveToElement(getJobTitle()).click().pause(3000).keyDown(Keys.DOWN).keyDown(Keys.DOWN).keyDown(Keys.ENTER).perform();
	}

	public WebElement getDescription() {
		return description;
	}

	public void setDescription(String validateDiscription) {
		getDescription().sendKeys(validateDiscription);
	}

	public WebElement getHiringManager() {
		return hiringManager;
	}

	public void setHiringManager(String validateHiringManager) throws InterruptedException {
		getHiringManager().sendKeys(validateHiringManager);
		Thread.sleep(3000);
		getHiringManager().sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER);
	}

	public WebElement getNoOfPositions() {
		return noOfPositions;
	}

	public void setNoOfPositions(String validateNoOfPositions) {
		getNoOfPositions().sendKeys(validateNoOfPositions);
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void clickSaveBtn() {
		getSaveBtn().click();
	}
	
	// business logic
	public void addVacancy(String vacancyName,String description , String hiringManager , String noofpositions) throws InterruptedException {
		setVacancyName(vacancyName);
		clickJobTitle();
		setDescription(description);
		setHiringManager(hiringManager);
		setNoOfPositions(noofpositions);
		clickSaveBtn();
		
	}
}
