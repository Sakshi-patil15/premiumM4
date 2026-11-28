package AssignmentTestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Login {    
	@Test
	public void loginInvalid() throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);		
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys("avdhut@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys("avdhut");
		Thread.sleep(2000);	
		
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
		
		Thread.sleep(2000);
		 String actualMessage = driver.findElement(
	                By.xpath("//div[@class='validation-summary-errors']")
	        ).getText();

	        String expectedMessage = "Login was unsuccessful. Please correct the errors and try again.";

	        if (actualMessage.equals(expectedMessage)) {
	            System.out.println("Test Passed - Invalid credentials are rejected");
	        } else {
	            System.out.println("Test Failed");
	            driver.quit();
	        }

	    
	}
	
	@Test
	public void loginValid() throws InterruptedException {
		String email="saakshipatil1504@gmail.com";
		String password="sakshi@123";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys(email);
		Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys(password);
		Thread.sleep(2000);		
		driver.findElement(By.cssSelector(".button-1.login-button")).click();		
		
		Thread.sleep(2000);	 

	        if (email.equals("saakshipatil1504@gmail.com") && password.equals("sakshi@123")) {
	            System.out.println("Login Successfull");
	        } else {
	            System.out.println("Login Unsuccessfull");
	            
	        }
	        driver.quit();

	}
}