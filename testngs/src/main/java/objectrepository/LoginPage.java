package objectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	//username
	By username = By.id("user-name");
	//password
	By pass =By.id("password");
	// clkBtn
	By login =By.id("login-button");
	
	//Bussiness Logic
	public void enterCrediantials(String un,String pwd) {
		driver.findElement(username).sendKeys(un);
		driver.findElement(pass).sendKeys(pwd);
	}
	
	// Click Options
	public void login() {
		driver.findElement(login).click();
	}
}
