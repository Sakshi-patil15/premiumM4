package AssignmentTestCase;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsBaseClass;
import com.crm.UtilityClass.SeleniumUtility;


public class ShoppingCart extends DwsBaseClass {
	@Test(groups = "perform")
	public void tcc_009() {
		WebElement searchField = driver.findElement(By.id("small-searchterms"));
		searchField.sendKeys("14.1-inch",Keys.ARROW_DOWN,Keys.ENTER);
		driver.findElement(By.cssSelector("[value='Add to cart']")).click();
		driver.findElement(By.className("ico-cart")).click();
		List<WebElement> laptop14inch = driver.findElements(By.xpath("//a[@class='product-name' and text()='14.1-inch Laptop']"));
		if(laptop14inch.size()>0) {
			System.out.println("Product is added successfull and Testcase pass");
			
		}else {
			SeleniumUtility.screenshot(driver, "tcc_009");
			
		}
	}
	
//	@Test(groups = "perform")
//	public void tcc_010() {
//		WebElement searchField = driver.findElement(By.id("small-searchterms"));
//		searchField.sendKeys("14.1-inch",Keys.ARROW_DOWN,Keys.ENTER);
//		driver.findElement(By.cssSelector("[value='Add to cart']")).click();
//		driver.findElement(By.className("ico-cart")).click();
//		List<WebElement> laptop14inch = driver.findElements(By.xpath("//a[@class='product-name' and text()='14.1-inch Laptop']"));
//		if(laptop14inch.size()>0) {
//			System.out.println("Product is added successfull and Testcase pass");
//			
//		}else {
//			SeleniumUtility.screenshot(driver, "tcc_009");
//			
//		}
	}
