package GenerocUtility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReportUtility {
	public static ExtentReports extent;
	
	public static ExtentReports ExtentInstance() {
		if(extent==null) {
			ExtentSparkReporter spark = new ExtentSparkReporter("./Reports/test_result.html");
			//ReporterCofiguration
			spark.config().setReportName("OrangeHrm UI Automation Report");
			spark.config().setDocumentTitle("Test Results");
			extent.attachReporter(spark);
			extent.setSystemInfo("Automation Tester", "Reshab Patel");
			extent.setSystemInfo("UI_Automation_Framework", "SeleniumTestNG");
			
		}
		return extent ;
	}
}
