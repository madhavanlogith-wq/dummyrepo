package HandlingFileUploadPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Naurkuri {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=23531&wExp=N&utm_source=google&utm_medium=cpc&utm_campaign=Brand_Login_Register&gclsrc=aw.ds&gad_source=1&gad_campaignid=19863995494&gbraid=0AAAAADLp3cFRyY5T9ukMLW4Ep3j1bMDL9&gclid=Cj0KCQiA8KTNBhD_ARIsAOvp6DKJYrOHDZyUtd0o0hluYIxxhiPPxAk5juklh3V3mW4Y6Cmpggo4ml8aAmbpEALw_wcB");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[contains(text(),'  I have work experience (excluding internships)')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("D:\\file.enc");
		Thread.sleep(6000);
		driver.quit();

		
	}
}
