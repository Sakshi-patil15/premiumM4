package Basic;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreatingDependency {
	@Test(priority = 2, dependsOnMethods = {"herculus","continentalGT()"},alwaysRun = true )
public void bmw() {
		System.out.println("bmw");
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.bmw.in/en/index.html");
	driver.quit();
}
	@Test(priority = 0, timeOut = 4000)
public void herculus() {
			System.out.println("hercules");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://hercules.in/");
		driver.quit();
//		fail("hercules is failed");
}
	@Test(priority = 1)
public void continentalGT() {
			System.out.println("GT650");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.royalenfield.com/in/en/motorcycles/continental-gt/");
		driver.quit();
	}
}
