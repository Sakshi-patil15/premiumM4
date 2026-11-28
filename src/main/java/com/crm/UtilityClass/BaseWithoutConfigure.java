package com.crm.UtilityClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BaseWithoutConfigure {
	public static WebDriver driver = null;
    public static ChromeOptions options = null;

    public static void precondition() {

        options = new ChromeOptions();
        options.addArguments("--incognito");

        String browser = "fir";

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

        driver.get("https://demowebshop.tricentis.com/");
    }

    public static void login() {

        driver.findElement(By.className("ico-login")).click();

        driver.findElement(By.id("Email"))
              .sendKeys("manu2305@gmail.com");

        driver.findElement(By.id("Password"))
              .sendKeys("manu2305");

        driver.findElement(
                By.cssSelector(".button-1.login-button"))
              .click();
    }

    public static void logout() {

        driver.findElement(
                By.xpath("//a[text()='Log out']"))
              .click();
    }

    public static void postCondition() {

        driver.quit();
    }
}
