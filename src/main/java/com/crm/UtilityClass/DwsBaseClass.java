
package com.crm.UtilityClass;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsBaseClass {

    public static WebDriver driver = null;
    public static ChromeOptions options = null;
    public static Properties prop = null;

    @BeforeClass
    public void precondition() throws Exception {

        prop = new Properties();

        InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("configure.properties");

        if (input == null) {
            throw new RuntimeException("configure.properties file not found");
        }

        prop.load(input);
        input.close();

        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");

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

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(15));

        driver.get(url);
    }

    @BeforeMethod
    public void login() {

        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        driver.findElement(By.className("ico-login")).click();

        driver.findElement(By.id("Email")).sendKeys(username);

        driver.findElement(By.id("Password")).sendKeys(password);

        driver.findElement(By.cssSelector(".button-1.login-button")).click();
    }

    @AfterMethod()
    public void logout() {

        driver.findElement(By.xpath("//a[text()='Log out']")).click();

        System.out.println("Logout successful");
    }

    @AfterClass
    public void postCondition() {

        if (driver != null) {
            driver.quit();
        }
    }
}
