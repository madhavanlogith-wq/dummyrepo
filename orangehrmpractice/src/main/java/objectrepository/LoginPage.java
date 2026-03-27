package objectrepository;

import java.util.jar.Attributes.Name;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	@FindBy(name = "username")
	WebElement userName;
	
	@FindBy(name = "password")
	WebElement passWord;
	
	@FindBy(css = "[class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")
	WebElement loginBtn;
	
	@FindBy(css = "[class='oxd-text oxd-text--p orangehrm-login-forgot-header']")
	WebElement forgetPwd;
	
	@FindBy(css="[href='http://www.orangehrm.com']")
	WebElement orangeHrmLink;
	
	public WebElement getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		getUserName().sendKeys(userName);
	}

	public WebElement getPassWord() {
		return passWord;
	}

	public void setPassWord(String passWord) {
		getPassWord().sendKeys(passWord);
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public void clickLoginBtn() {
		getLoginBtn().click();
	}

	public WebElement getForgetPwd() {
		return forgetPwd;
	}

	public void clickForgetPwd() {
		getForgetPwd().click();
	}

	public WebElement getOrangeHrmLink() {
		return orangeHrmLink;
	}

	public void setOrangeHrmLink() {
		getOrangeHrmLink().click();
	}

	public void login(String validateUserName , String ValidatePassword ) {
		setUserName(validateUserName);
		setPassWord(ValidatePassword);
		clickLoginBtn();
	}
	
}
