package AssignmentTestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsBaseClass;

public class HomePage  extends DwsBaseClass{
//   @Test
//   public void UrlLoaded() throws InterruptedException {
//	   ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.className("ico-login")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("Email")).sendKeys("avdhut27@gmail.com");
//		Thread.sleep(2000);
//		driver.findElement(By.id("Password")).sendKeys("avdhut");
//		Thread.sleep(2000);		
//		driver.findElement(By.cssSelector(".button-1.login-button")).click();		
//		String url = driver.getCurrentUrl();
//		if(url.equals("https://demowebshop.tricentis.com/")) {
//			System.out.println("Loaded Successfully");
//		}else {
//			System.out.println("Not loaded yet");
//		}
//		
//		Thread.sleep(2000);	 
//   }
   
//   @Test
//   public void registerDisplayed() throws InterruptedException {
//	   ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		boolean register = driver.findElement(By.xpath("//a[text()='Register']")).isDisplayed();
//		if(register) {
//			System.out.println("Register Displayed");
//			driver.quit();
//		}else {
//			System.out.println("Not loaded yet");
//			driver.quit();
//		}
//		
//		Thread.sleep(2000);	 
//   }
	
	  @Test
	   public void loginDisplayed() throws InterruptedException {
		   ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			 boolean login = driver.findElement(By.className("ico-login")).isDisplayed();
			if(login) {
				System.out.println("Login Displayed");
				driver.quit();
			}else {
				System.out.println("Not loaded yet");
				driver.quit();
			}			
			Thread.sleep(2000);	 
	   }
	
	
//	@Test
//	   public void cartDisplayed() throws InterruptedException {
//		   ChromeDriver driver = new ChromeDriver();
//			driver.manage().window().maximize();
//			driver.get("https://demowebshop.tricentis.com/");
//			Thread.sleep(2000);
//			 boolean cart = driver.findElement(By.xpath("//span[text()='Shopping cart']")).isDisplayed();
//
//			if(cart) {
//				System.out.println("Shopping Cart Displayed");
//				driver.quit();
//			}else {
//				System.out.println("Not loaded yet");
//				driver.quit();
//			}
//			
//			Thread.sleep(2000);	 
//	   }
	
	
//	@Test
//	   public void wishListDisplayed() throws InterruptedException {
//		   ChromeDriver driver = new ChromeDriver();
//			driver.manage().window().maximize();
//			driver.get("https://demowebshop.tricentis.com/");
//			Thread.sleep(2000);
//			 boolean wishList = driver.findElement(By.xpath("//span[text()='Wishlist']")).isDisplayed();
//
//			if(wishList) {
//				System.out.println("WishList Displayed");
//				driver.quit();
//			}else {
//				System.out.println("Not loaded yet");
//				driver.quit();
//			}
//			
//			Thread.sleep(2000);	 
//	   }
	
//	  @Test
//	   public void loginEnabled() throws InterruptedException {
//		   ChromeDriver driver = new ChromeDriver();
//			driver.manage().window().maximize();
//			driver.get("https://demowebshop.tricentis.com/");
//			Thread.sleep(2000);
//			 boolean login = driver.findElement(By.className("ico-login")).isEnabled();
//
//			if(login) {
//				System.out.println("Login Enabled");
//				driver.quit();
//			}else {
//				System.out.println("Not loaded yet");
//				driver.quit();
//			}
//			
//			Thread.sleep(2000);	 
//	   }
	  
	 
}
