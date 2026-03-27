package genericutility;

import java.lang.reflect.Method;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("---Executing Suite--");
	}
	@BeforeTest
	public void beforetest() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing Test--");

	}
	@BeforeClass
	public void beforeclass() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing before class--");
		

	}
	@BeforeMethod
	public void beforemethod() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing before method--" + .getName());
		

	}
	@AfterMethod
	public void aftermethod() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing after method--",true);

	}
	@AfterClass
	public void afterclass() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing After class --",true);
	

	}
	@AfterTest
	public void aftertest() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing After test--",true);

	}
	@AfterSuite
	public void aftersuite() {
		// TODO Auto-generated method stub
		Reporter.log("---Executing After suite--",true);

	}
	
}
