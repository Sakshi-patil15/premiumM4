package TestCase6Assign;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsAssignBaseClass;

public class TestCase1 extends DwsAssignBaseClass {

    @Test
    public void giftCardTest() {
        driver.get("https://demowebshop.tricentis.com/");
        String url = driver.getCurrentUrl();

        if (url.contains("demowebshop.tricentis.com")) {
            System.out.println("URL verified successfully");
        } else {
            System.out.println("URL verification failed");
        }

        driver.findElement(By.linkText("Gift Cards")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
        
        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Sakshi");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("saakshipatil1504@gmail.com");
        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("pranoti");
        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("pranoti@gmail.com");
        driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy Birthday");
        WebElement quantity = driver.findElement(By.id("addtocart_2_EnteredQuantity"));

        quantity.clear();
        quantity.sendKeys("2");

        driver.findElement(By.id("add-to-cart-button-2")).click();
        driver.findElement(By.className("ico-cart")).click();
        String cart = driver.findElement(By.className("product-name")).getText();

        if (cart.contains("$25 Virtual Gift Card")) {
            System.out.println("Gift card added successfully");
        } else {
            System.out.println("Gift card not added");
        }
    }
}


