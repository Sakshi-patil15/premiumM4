package LoginModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testcase4 {
	@Test
	public void honda(){
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shawcars.in/?gad_source=1&gad_campaignid=23850196941&gbraid=0AAAABCZZgFXDxq2xtuDMwCDWXqM-HCBEr&gclid=CjwKCAjwirLWBhBBEiwAlItbEmlJk0iIsblDzWZVXSaIDC36K1gY4zP22SjIxqm3zSDLigAsZdbogRoCbDkQAvD_BwE");
		driver.quit();
	}
}
