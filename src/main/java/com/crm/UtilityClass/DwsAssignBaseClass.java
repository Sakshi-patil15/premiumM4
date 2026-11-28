package com.crm.UtilityClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
public class DwsAssignBaseClass {
    public static WebDriver driver;

   @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void login() {
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("saakshipatil@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("sakshi@123");
        driver.findElement(By.cssSelector("input.login-button")).click();
    }

    @AfterMethod
    public void logout() {
        driver.findElement(By.className("ico-logout")).click();
        System.out.println("Logout successful");
    }
    
    
    @AfterClass
    public void postCondition() {

        driver.quit();

    }
}

