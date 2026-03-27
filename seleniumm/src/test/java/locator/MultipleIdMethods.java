package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleIdMethods {
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1️ Google
        driver.get("https://www.google.com/");
        Thread.sleep(2000);
        driver.findElement(By.id("APjFqb")).sendKeys("Selenium");
        Thread.sleep(2000);

        // 2️ Facebook
        driver.get("https://www.youtube.com/");
        Thread.sleep(2000);
        driver.findElement(By.name("search_query")).sendKeys("hi");
        Thread.sleep(2000);

        // 3️ LinkedIn
        driver.get("https://www.linkedin.com/login");
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys("linkedin@test.com");
        Thread.sleep(2000);

        // 4️ Amazon
        driver.get("https://www.amazon.in/");
        Thread.sleep(2000);
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Laptop");
        Thread.sleep(2000);

        // 5️ Flipkart
        driver.get("https://www.flipkart.com/");
        Thread.sleep(3000);
        driver.findElement(By.name("q")).sendKeys("Mobile");
        Thread.sleep(2000);

        // 6️ Wikipedia
        driver.get("https://www.wikipedia.org/");
        Thread.sleep(2000);
        driver.findElement(By.id("searchInput")).sendKeys("Java Programming");
        Thread.sleep(2000);

        // 7️ RedBus
        driver.get("https://www.redbus.in/");
        Thread.sleep(3000);
        driver.findElement(By.id("srcinput")).sendKeys("Chennai");
        Thread.sleep(2000);

        // 8️ Twitter (X)
        driver.get("https://twitter.com/login");
        Thread.sleep(3000);
        driver.findElement(By.name("text")).sendKeys("myusername");
        Thread.sleep(2000);

        // 9️ Instagram
        driver.get("https://www.instagram.com/");
        Thread.sleep(4000);
        driver.findElement(By.name("email")).sendKeys("insta_user");
        Thread.sleep(2000);

        // 10 StackOverFlow
        driver.get("https://stackoverflow.com/");
        Thread.sleep(3000);
        driver.findElement(By.name("q")).sendKeys("Selenium WebDriver");
        Thread.sleep(2000);

        driver.quit();
    }
}
