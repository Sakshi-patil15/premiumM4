package com.crm.UtilityClass;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class GlassdoorTestCase {
public static WebDriver driver = null;
public static ChromeOptions options = null;
@Parameters("browser")
@BeforeClass
public void precondition(String browser) {
	options = new ChromeOptions();
    options.addArguments("--incognito");

    if (browser.equalsIgnoreCase("chrome")) {
        driver = new ChromeDriver(options);
    }
    else if (browser.equalsIgnoreCase("firefox")) {
        driver = new FirefoxDriver();
    }
    else if (browser.equalsIgnoreCase("edge")) {
        driver = new EdgeDriver();
    }
    else if (browser.equalsIgnoreCase("safari")) {
        driver = new SafariDriver();
    }
    else {
        driver = new ChromeDriver(options);
    }

    driver.manage().window().maximize();

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    driver.get("https://www.glassdoor.co.in/index.htm");
}
@BeforeMethod
public void login() {
	driver.findElement(By.xpath("//button[@class = 'OEqitwkYniNqaLWTCP_n ExAwwjcOA4gYvYluIT9O']")).click();
	Set<String> windowHandles = driver.getWindowHandles();
	
	for(String handle : windowHandles) {
		String curr = driver.getWindowHandle();;
		if(handle!=curr) {
			driver.switchTo().window(handle);
		}
	}
	
	
	
}
//@AfterMethod(onlyForGroups = "perform")
//public void logout() {
//	driver.findElement(By.xpath("//a[text()='Log out']")).click();
//}
//@AfterClass
//public static void postCondition() {
//	driver.quit();
//}
}
