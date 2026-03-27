package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;
	public LoginPage(WebDriver driver){
		
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@placeholder='Username']")
	private WebElement userName;
	
	@FindBy(xpath = "//input[@placeholder='Password']")
	private WebElement password;
	
	@FindBy(css ="[class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']" )
	private WebElement loginBtn;
	
	@FindBy(css = "[class='oxd-text oxd-text--p orangehrm-login-forgot-header']")
	private WebElement forgetpwd;
	
	@FindBy(css = "[href='http://www.orangehrm.com']")
	private WebElement orangeLink;
	
	@FindBy(css="[href='https://www.linkedin.com/company/orangehrm/mycompany/']")
	private WebElement linkedInLink;
	
	@FindBy(css="[href='https://www.facebook.com/OrangeHRM/']")
	private WebElement faceBookLink;
	
	@FindBy(css = "[href='https://twitter.com/orangehrm?lang=en']")
	private WebElement twitterLink;
	
	@FindBy(css ="[href='https://www.youtube.com/c/OrangeHRMInc']")
	private WebElement youtubeLink;

	public WebElement getUserName() {
		return userName;
	}

	public void setUserName(String validUserName) {
		 getUserName().sendKeys(validUserName);
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(String validPassword) {
		getPassword().sendKeys(validPassword);
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public void clickLogin() {
		getLoginBtn().click();
	}

	public WebElement getForgetpwd() {
		return forgetpwd;
	}

	public void clickPassword() {
		getForgetpwd().click();
	}

	public WebElement getOrangeLink() {
		return orangeLink;
	}

	public void clickOrangeLink() {
		getOrangeLink().click();
	}

	public WebElement getLinkedInLink() {
		return linkedInLink;
	}

	public void setLinkedInLink() {
		getLinkedInLink().click();
	}

	public WebElement getFaceBookLink() {
		return faceBookLink;
	}

	public void setFaceBookLink() {
		getFaceBookLink().click();
	}

	public WebElement getTwitterLink() {
		return twitterLink;
	}

	public void setTwitterLink() {
		getTwitterLink().click();
	}

	public WebElement getYoutubeLink() {
		return youtubeLink;
	}

	public void setYoutubeLink() {
		getYoutubeLink().click();
	}
	
	// Bussiness logic for login
	
	public void login(String validUserName , String validPassword) {
		setUserName(validUserName);
		setPassword(validPassword);
		clickLogin();
	}
	
}
