package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Pom.LoginModule;

public class Login {
@Test
public void main1() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	LoginModule log = new LoginModule(driver);
//	log.login_link.click();
//	log.username.sendKeys("saakshipatil1504@gmail.com");
//	log.password.sendKeys("sakshi@123");
//	log.rememberMe.click();
//	log.login_button.click();
	
	log.loginLink().click();
	log.usernameTextField().sendKeys("saakshipatil1504@gmail.com");
	log.passwordTextField().sendKeys("sakshi@123");
	log.rememberMeButton().click();
	log.loginButton().click();
}
}
