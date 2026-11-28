package TestCase6Assign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsAssignBaseClass;

public class TestCase2 extends DwsAssignBaseClass {

    @Test
    public void verifyDWSPage() {

        String url = driver.getCurrentUrl();
        if (url.contains("demowebshop.tricentis.com")) {
            System.out.println("URL verified successfully");
        } else {
            System.out.println("URL verification failed");
        }

        JavascriptExecutor js =(JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        List<WebElement> links = driver.findElements(
            By.cssSelector( "a[href*='facebook.com'], " +
                "a[href*='rss'], " +
                "a[href*='youtube.com'], " +
                "a[href*='google.com'], " +
                "a[href*='twitter.com']"
            )
        );

        for (WebElement link : links) {
            System.out.println(link.getAttribute("href"));
        }
        driver.get("https://www.facebook.com/");

        driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();

        driver.findElement(By.name("firstname")).sendKeys("Sakshi");
        driver.findElement(By.name("lastname")).sendKeys("Patil");
        driver.findElement(By.name("reg_email__")).sendKeys("saakshipatil@gmail.com");
        driver.findElement(By.name("reg_passwd__")).sendKeys("sakshi123");

        System.out.println("Facebook details entered");
    }
}

