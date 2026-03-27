package objectrepository;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployee {
	public WebDriver driver;
	public AddEmployee(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name = "firstName")
	private WebElement firstName;
	
	@FindBy(name="middleName")
	private WebElement middleName;
	
	@FindBy(name = "lastName")
	private WebElement lastName;
	
	@FindBy(xpath ="(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement EmployeeId;
	
	@FindBy(xpath = "//label[@data-v-8e4757dc]")
	private WebElement clickLoginToggle;
	
	@FindBy(xpath = "(//input[@data-v-1f99f73c])[6]")
	private WebElement userName;
	
	@FindBy(xpath = "(//input[@data-v-1f99f73c])[7]")
	private WebElement passWord;
	
	@FindBy(xpath = "(//input[@data-v-1f99f73c])[8]")
	private WebElement confirmPassWord;
	
	@FindBy(css ="[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
	private WebElement saveBtn;

	public WebElement getFirstName() {
		return firstName;
	}
	
	public WebElement getMiddleName() {
		return middleName;
	}
	
	public void setMiddleName(String validMiddleName) {
		getMiddleName().sendKeys(validMiddleName);
	}
	
	public void setFirstName(String validFirstName) {
		getFirstName().sendKeys(validFirstName);
	}

	public WebElement getLastName() {
		return lastName;
	}

	public void setLastName(String ValidLastName) {
		getLastName().sendKeys(ValidLastName);
	}

	public WebElement getEmployeeId() {
		return EmployeeId;
	}

	public void setEmployeeId(String validEmployeeId) {
		getEmployeeId().sendKeys(validEmployeeId);
	}

	public WebElement getClickLoginToggle() {
		return clickLoginToggle;
	}

	public void ClickLoginToggle() {
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(getClickLoginToggle())).click();
//		JavascriptExecutor js = (JavascriptExecutor) driver ;
//		js.executeScript("arguments[0].click()", getClickLoginToggle());
		
		getClickLoginToggle().click();

	}

	public WebElement getUserName() {
		return userName;
	}

	public void setUserName(String validUserName) {
		getUserName().sendKeys(validUserName);
	}

	public WebElement getPassWord() {
		return passWord;
	}

	public void setPassWord(String validPassWord) {
		getPassWord().sendKeys(validPassWord);
	}

	public WebElement getConfirmPassWord() {
		return confirmPassWord;
	}

	public void setConfirmPassWord(String validconfirmPassWord) {
		getConfirmPassWord().sendKeys(validconfirmPassWord);
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void clickSaveBtn() {
		getSaveBtn().click();
	}
	
	// bussiness logic to addEmployees
	
	public void addEmployee(String firstName ,String middleName , String lastName ,String empId) {
		setFirstName(firstName);
		setMiddleName(middleName);
		setLastName(lastName);
		setEmployeeId(empId);
		ClickLoginToggle();
	}
	
	// create credentials
	
	public void createCrediantial(String userName ,  String passWord ,String confirmPassWord) {
		setUserName(userName);
		setPassWord(passWord);
		setConfirmPassWord(confirmPassWord);
		clickSaveBtn();
	}

}