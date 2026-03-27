package testcase5;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import objectrepository.AddEmployee;
import objectrepository.DashBoardPage;
import objectrepository.LogOut;
import objectrepository.LoginPage;
import objectrepository.PimPage;

public class AddEmployeeTest {

	
	@Test
	private void addNewEmployee() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		LoginPage lp = new LoginPage(driver);
		DashBoardPage dpg = new DashBoardPage(driver);
		PimPage pimg = new PimPage(driver);
		AddEmployee aemp=  new AddEmployee(driver);
		LogOut logout = new LogOut(driver);
		lp.login("Admin", "admin123");
		//PIM
		dpg.clickPim("string");
		pimg.setClickPIM();
		
		//addemp
		aemp.addEmployee("Abcde", "j", "ssed", "djhdkj");
		
		// create crediantials
		
		aemp.createCrediantial("Basker1", "adc1234", "adc1234");
		
		// logout
		
		logout.clickLogout();
	

	}
}
