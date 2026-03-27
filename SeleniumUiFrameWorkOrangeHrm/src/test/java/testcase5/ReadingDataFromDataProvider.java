package testcase5;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadingDataFromDataProvider {
	@DataProvider(name = "SampleData")
	public Object[][] getData(){
		return new Object[][] {
			{"keys","value"},
			{"username","password"},
			{"Admin","admin123"}
		};
	}
	
	@DataProvider(name = "SampleData1")
	public Object[][] getData1(){
		return new Object[][] {
			{"browser","firefox"},
			{"username","Admin"},
			{"password","admin123"}
		};
	}
	
	@Test(dataProvider = "SampleData1")
	public void readingFromDataProvider(String key , String value) {
		System.out.println("My key is: " +key+"============>>>>>>> My Value is: " +value);
	}
}
