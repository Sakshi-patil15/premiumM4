package Homemodule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testcase1 {
@Test(groups = "smoke")
public void honda(){
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.honda2wheelersindia.com/");
	driver.quit();
}
}
