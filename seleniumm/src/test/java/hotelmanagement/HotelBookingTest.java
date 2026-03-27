package hotelmanagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HotelBookingTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("file:///D://SELENIUM//seleniumm//src//test//java//hotelmanagement//index.html");

        driver.manage().window().maximize();

        Thread.sleep(2000);

        driver.findElement(By.linkText("Booking")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Madhavan");

   
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("madhavan@gmail.com");

        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("9876543210");

        driver.findElement(By.xpath("(//input[@type='date'])[1]")).sendKeys("03-01-2026");

        driver.findElement(By.xpath("(//input[@type='date'])[2]")).sendKeys("03-05-2026");

        WebElement roomType = driver.findElement(By.tagName("select"));
        Select select = new Select(roomType);
        select.selectByVisibleText("Suite");

        driver.findElement(By.xpath("//input[@type='number']")).sendKeys("2");

        driver.findElement(By.xpath("//input[@type='file']"))
                .sendKeys("\"C:\\Users\\acer\\Downloads\\dog.jpg\"");

        driver.findElement(By.xpath("//input[@type='radio']")).click();

        driver.findElement(By.xpath("//input[@type='checkbox']")).click();

        Thread.sleep(2000);

        driver.findElement(By.tagName("button")).click();

        Thread.sleep(3000);

        driver.quit();
    }
}
