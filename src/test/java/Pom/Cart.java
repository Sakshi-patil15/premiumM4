
package Pom;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.Pom.CartModule;
import com.crm.UtilityClass.DwsBaseClass;

public class Cart extends DwsBaseClass {

    // Static test data
    String productName = "14.1-inch Laptop";

    // Search and add product to cart
    public void addProduct(String productName) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        CartModule cart = new CartModule(driver);

        // Enter product name
        wait.until(ExpectedConditions.elementToBeClickable(
                cart.searchBox()));

        cart.searchBox().sendKeys(productName);

        // Click search button
        cart.searchButton().click();

        // Click product
        wait.until(ExpectedConditions.elementToBeClickable(
                cart.productLink(productName)));

        cart.productLink(productName).click();

        // Add product to cart
        wait.until(ExpectedConditions.elementToBeClickable(
                cart.addToCartButton()));

        cart.addToCartButton().click();

        // Wait for notification
        wait.until(ExpectedConditions.visibilityOf(
                cart.notification()));
    }

    // TC_009: Add product to shopping cart
    @Test(priority = 1, groups = "perform")
    public void verifyAddToCart() {

        addProduct(productName);

        CartModule cart = new CartModule(driver);

        // Open shopping cart
        cart.shoppingCartLink().click();

        // Verify product is present
        boolean productPresent = driver.findElements(
                By.xpath("//tr[.//a[normalize-space()='" +
                        productName + "']]")).size() > 0;

        assertTrue(productPresent,
                "Product was not added to cart");

        System.out.println("TC_009: Add to cart verified");
    }

    // TC_010: Remove product from shopping cart
    @Test(priority = 2, groups = "perform")
    public void verifyRemoveFromCart() {

        // Add product first
        addProduct(productName);

        CartModule cart = new CartModule(driver);

        // Open shopping cart
        cart.shoppingCartLink().click();

        // Select remove checkbox
        cart.removeProductCheckbox(productName).click();

        // Update shopping cart
        cart.updateCartButton().click();

        // Wait until product disappears
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//tr[.//a[normalize-space()='" +
                        productName + "']]")));

        // Verify product removal
        boolean productRemoved = driver.findElements(
                By.xpath("//tr[.//a[normalize-space()='" +
                        productName + "']]")).isEmpty();

        assertTrue(productRemoved,
                "Product was not removed from cart");

        System.out.println("TC_010: Remove from cart verified");
    }
}
