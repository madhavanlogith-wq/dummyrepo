package testpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssertOrangeHrm {
	@Test
	 public void loginTest() {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com");

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();


        String expectedUrl = "https://opensource-demo.orangehrmlive.comweb/index.php/dashboard/index";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Login failed, URL mismatch");

        System.out.println("Hard Assert passed");

 
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(driver.getTitle(), "OrangeHRM", "Title mismatch");

        boolean isHeaderPresent = driver.findElement(By.xpath("//h6")).isDisplayed();
        softAssert.assertTrue(isHeaderPresent, "Dashboard header not displayed");

        System.out.println("Soft Asserts recorded");

        driver.quit();

        softAssert.assertAll();
    }
}
