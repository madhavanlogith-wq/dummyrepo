package objectrepository1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	@FindBy(id="user-name")
	WebElement userName;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement loginBtn;	
	
	// business logic 
	public void loginCrediantials(String user,String pwd) {
		userName.sendKeys();
		password.sendKeys(pwd);
	}
	
	public void login() {
		loginBtn.click();
	}
}
