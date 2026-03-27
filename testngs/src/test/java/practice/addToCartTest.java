package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class addToCartTest extends BaseClass{
	    @Test
	    public void logIn()
	    {   
	        WebElement swagLabsText = driver.findElement(By.xpath("//div"));
	        
	        if(swagLabsText.getText().contains("Swag Labs")) {
	            Reporter.log("Login Successful");
	        } else {
	            Reporter.log("Login Failed");
	        }
	    }
	    @Test(dependsOnMethods = "logIn")
	    public void AddToCart()
	    {
	        // 1. Add items to cart
	        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
	        
	        // 2. Navigate to cart
	        driver.findElement(By.id("shopping_cart_container")).click();
	        
	        // 3. Find items (Corrected locator: simple class name)
	        List<WebElement> products = driver.findElements(By.className("cart_item"));
	        
	        // 4. Verify contents
	        System.out.println("Total items in cart: " + products.size());
	        String product="";
	        for(WebElement cartItem : products)
	        {
	             product += cartItem.findElement(By.className("inventory_item_name")).getText();
	           
	        }

	      if(product.contains("Backpack") && product.contains("Bike")) {
	    	  Reporter.log("products verified");
	      }
	      else {
	    	  Reporter.log("Failed");
	      }
	    }
	    
	    @Test(dependsOnMethods = "logIn")
	    public void logout() {    	
	    	// verfifcation
	    	WebElement ele= driver.findElement(By.xpath("//div[text()='Swag Labs']"));
	    	if(ele.getText().equals("Swag Labs")) {
	    		 Reporter.log("logout verified");
	    	}
	    	else {
	    		Reporter.log("logout Failed");
	    	}
	    }
}