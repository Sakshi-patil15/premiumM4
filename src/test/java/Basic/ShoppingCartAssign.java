package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShoppingCartAssign {
//	 @Test
//	   public void productAdded() throws InterruptedException {
//		  ChromeDriver driver = new ChromeDriver();
//
//	        driver.manage().window().maximize();
//	        driver.get("https://demowebshop.tricentis.com/");
//	        Thread.sleep(2000);
//	        driver.findElement(By.cssSelector(".ico-login")).click();
//	        Thread.sleep(2000);
//	        driver.findElement(By.cssSelector(".email")).sendKeys("bhosale40011@gmail.com");
//	        Thread.sleep(1000);
//	        driver.findElement(By.cssSelector(".password")).sendKeys("pra_17_noti");
//	        Thread.sleep(1000);
//	        driver.findElement(By.cssSelector("input.button-1.login-button")).click();
//	        Thread.sleep(3000);
//	        driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("14.1-inch Laptop");
//	        Thread.sleep(1000);
//
//	        driver.findElement(By.cssSelector("input[value='Search']")).click();
//	        Thread.sleep(3000);
//	        driver.findElement(By.cssSelector("a[href='/141-inch-laptop']")).click();
//	        Thread.sleep(2000);
//	        driver.findElement(By.cssSelector("input[id='add-to-cart-button-31']")).click();
//
//	        Thread.sleep(3000);
//	        driver.findElement(By.cssSelector(".cart-label")).click();
//	        Thread.sleep(3000);
//	        boolean productPresent = driver.findElement(By.cssSelector("a[href='/141-inch-laptop']")).isDisplayed();
//
//	        if (productPresent) {
//	            System.out.println("Test Passed - 14.1-inch Laptop is added successfully to the cart");
//	        } else {
//	            System.out.println("Test Failed - Product is not added to the cart");
//	        }
//	        driver.findElement(By.cssSelector(".ico-logout")).click();
//
//	        Thread.sleep(2000);
//
//	        driver.close();
//	   }
	
	@Test(groups = "perform")
	public void cart2() throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/");
	        Thread.sleep(2000);
	        driver.findElement(By.cssSelector(".ico-login")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.cssSelector(".email")).sendKeys("bhosale40011@gmail.com");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector(".password")).sendKeys("pra_17_noti");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("input.button-1.login-button")).click();
	        Thread.sleep(3000);
	        driver.findElement(By.cssSelector("a[href='/141-inch-laptop']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.cssSelector("input[id='add-to-cart-button-31']")).click();
	        Thread.sleep(3000);
	        driver.findElement(By.cssSelector(".cart-label")).click();
	        Thread.sleep(3000);
	        driver.findElement(By.cssSelector("input[name='removefromcart']")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("input[name='updatecart']")).click();
	        Thread.sleep(3000);
	        boolean productRemoved = driver.findElements(By.cssSelector("a[href='/141-inch-laptop']")).isEmpty();
	        if (productRemoved) {
	            System.out.println("Test Passed - Product is removed successfully from the cart");
	        } else {
	            System.out.println("Test Failed - Product is still present in the cart");
	        }
	        driver.findElement(By.cssSelector(".ico-logout")).click();
	        Thread.sleep(2000);
	        driver.close();
	    }
	
}