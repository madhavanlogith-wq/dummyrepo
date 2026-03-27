package genericutility;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
public class BaseClass {
	WebDriver driver;
	@BeforeSuite
	public void configSuite() {
		
	}
	@BeforeTest
	public void configTest() {
		
	}
	@BeforeClass
	public void configClass() {
		
	}
}
