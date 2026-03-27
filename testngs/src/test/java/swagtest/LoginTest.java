package swagtest;

import org.testng.annotations.Test;

import objectrepository.BaseClass;
import objectrepository.LoginPage;

public class LoginTest extends BaseClass{
	@Test
	public void login() {
		LoginPage lg = new LoginPage(driver);
		lg.enterCrediantials("standard_user", "secret_sauce");
		lg.login();
	}
}
