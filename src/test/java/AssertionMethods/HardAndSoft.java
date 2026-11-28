package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAndSoft {
	@Test(enabled = false)
public void hard() throws InterruptedException {
		WebDriver driver = null;
//		assertnull
		assertNull(driver,"driver has data");
		System.out.println("driver has null");
//		assertequals
	String name1 = "JAVA", name2 = "JAVA";
	System.out.println("equals method");
	assertEquals(name1, name2);
	System.out.println("both are equal");
	
	String notExpected_url = "https://demowebshop.tricentis.com/login";
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	String actual_url = driver.getCurrentUrl();
	assertNotEquals(actual_url, notExpected_url,"assertion fails due to data mismatch");
	System.out.println("i'am in dws home page");
	
//	assert true false
	WebElement good = driver.findElement(By.id("pollanswers-2"));
	
//	positive tc using assert true
	assertTrue(!(good.isSelected()),"good is selected");
	System.out.println("good is not selected");
	good.click();
	assertTrue(good.isSelected(),"good is not selected");
	System.out.println("good is selected");
	driver.navigate().refresh();
	
//	negative tc using assert false
	good = driver.findElement(By.id("pollanswers-2"));
	assertFalse(good.isSelected(),"good is selected");
	System.out.println("good is not selected using assertfalse");
	good.click();
	Thread.sleep(2000);
	assertFalse(!(good.isSelected()),"good is not selected");
	System.out.println("good is selected using assertfalse");
	
//	assert not null
	assertNotNull(driver,"driver does not have data");
	System.out.println("driver is not null");
	}
	@Test
	public void soft() throws InterruptedException {
		SoftAssert ref = new SoftAssert();
//		assertequals
	String name1 = "JAVA", name2 = "selenium";
	System.out.println("equals method");
	ref.assertEquals(name1, name2);
	System.out.println("both are equal");
	
	String notExpected_url = "https://demowebshop.tricentis.com/login";
	 WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	String actual_url = driver.getCurrentUrl();
	ref.assertNotEquals(actual_url, notExpected_url,"assertion fails due to data mismatch");
	System.out.println("i'am in dws home page");
	ref.assertAll();
}
}
 