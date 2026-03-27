package testpractice;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoSoftAssert {
	@Test
	public void demotest() {
		// TODO Auto-generated method stub
		String actualValue="PECC";
		String expectedValue="PECC";
		
		//soft Assertion
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(actualValue, expectedValue);
		
		if(actualValue.equals(expectedValue)) {
			System.out.println("Status : Pass");
		}
		else {
			System.out.println("Status : Fail ");
		}
		sa.assertAll();
	}
}
