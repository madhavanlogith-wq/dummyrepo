package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttribute {
	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.flipkart.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[text()='✕']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[@href='/aw-trend-base-at-store?param=987541&ctx=eyJjYXJkQ29udGV4dCI6eyJhdHRyaWJ1dGVzIjp7InRpdGxlIjp7Im11bHRpVmFsdWVkQXR0cmlidXRlIjp7ImtleSI6InRpdGxlIiwiaW5mZXJlbmNlVHlwZSI6IlRJVExFIiwidmFsdWVzIjpbIkZhc2hpb24iXSwidmFsdWVUeXBlIjoiTVVMVElfVkFMVUVEIn19fX19']")).click();
//		Thread.sleep(5000);
//		driver.quit();
		
//		WebDriver driver2=new ChromeDriver();
//		driver2.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
//		Thread.sleep(2000);
//		driver2.findElement(By.xpath("//input[@placeholder='Username:']")).sendKeys("user");
//		driver2.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("pass");
		
//		WebDriver driver3= new ChromeDriver();
//		driver3.manage().window().maximize();
//		driver3.get("https://github.com/");
//		Thread.sleep(6000);
//		driver3.findElement(By.xpath("//span[@data-target='qbsearch-input.inputButtonText']")).click();
//		Thread.sleep(6000);
//		driver3.findElement(By.id("query-builder-test")).sendKeys("selenium", Keys.ENTER);
		
		WebDriver driver4=new ChromeDriver();
		driver4.findElement(By.xpath("//section[.='X Path'")).click();
		
	}
}