package testpractice;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCase1 {
	WebDriver driver = null;
	@Test
	public void launchBrowser() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.saucedemo.com/");
	}
	
	@Test(priority = 1)
	public void login() {
		// login with the valid credentials
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
	}
	@Test(priority = 2,dependsOnMethods = "login")
	public void verifyProductPage() {
		WebElement product= driver.findElement(By.xpath("//span[contains(text(),'Products')]"));
		if(product.isDisplayed()) {
			System.out.println("product page displayed");
		}
		else {
			System.out.println("failed");
		}
	}
	
	@Test(priority = 3)
	public void sortAndAddProduct() {
		WebElement element= driver.findElement(By.cssSelector("[class='product_sort_container']"));
		Actions act = new Actions(driver);
		act.moveToElement(element).click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).click().build().perform();
		driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
		
	}
	
	@Test(priority = 4)
	public void cartItemVerify() {
		// click on the cart icon
		driver.findElement(By.cssSelector("[class='shopping_cart_link']")).click();
		WebElement cart= driver.findElement(By.xpath("//span[contains(text(),'Your Cart')]"));
		SoftAssert sassert =new SoftAssert();
		String cartExpected ="Your Cart";
		sassert.assertEquals(cart.getText(), cartExpected);
		sassert.assertAll();
		if(cart.isDisplayed()) {
			System.out.println("cart is displayed");
		}
		else {
			System.out.println("cart is failed");
		}
		
	}
	
	@Test(priority = 5)
	public void  checkout() {
		driver.findElement(By.id("checkout")).click();
		// enter the details
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Steve");
		driver.findElement(By.id("last-name")).sendKeys("smith");
		driver.findElement(By.id("postal-code")).sendKeys("600032");
		// click  on continue
		
		driver.findElement(By.id("continue")).click();
	}
	
	@Test(priority = 6)
	public void verifyPriceConmplete() {
		String originaltotal="60.45";
		WebElement ActualTotal =driver.findElement(By.xpath("//div[@class='summary_total_label']"));
		if(ActualTotal.getText().contains(originaltotal)){
			System.out.println("amount verified");
		}
		else {
			System.out.println("total amount is not equal ");
		}
		driver.findElement(By.id("finish")).click();
	}
	
	@Test(priority = 7)
	public void verifyComplete() {
		WebElement element =driver.findElement(By.id("//span[contains(text(),'Checkout: Complete!')]"));
		assertEquals(element.getText(), "Checkout: Complete!");
		driver.findElement(By.cssSelector("[class='btn btn_primary btn_small']")).click();
	}
	
	@Test(priority = Integer.MAX_VALUE)
	public void logout() {
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
	}
}
