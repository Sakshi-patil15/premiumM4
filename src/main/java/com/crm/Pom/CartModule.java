
package com.crm.Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartModule {

    private WebDriver driver;

    @FindBy(id = "small-searchterms")
    private WebElement searchBox;

    @FindBy(css = "input.button-1.search-box-button")
    private WebElement searchButton;

    @FindBy(css = "input.button-1.add-to-cart-button")
    private WebElement addToCartButton;

    @FindBy(css = ".bar-notification")
    private WebElement notification;

    @FindBy(className = "ico-cart")
    private WebElement shoppingCartLink;

    @FindBy(name = "updatecart")
    private WebElement updateCartButton;

    public CartModule(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public WebElement searchBox() {
        return searchBox;
    }

    public WebElement searchButton() {
        return searchButton;
    }

    public WebElement addToCartButton() {
        return addToCartButton;
    }

    public WebElement notification() {
        return notification;
    }

    public WebElement shoppingCartLink() {
        return shoppingCartLink;
    }

    public WebElement updateCartButton() {
        return updateCartButton;
    }

    public WebElement productLink(String productName) {
        return driver.findElement(By.linkText(productName));
    }

    public WebElement productRow(String productName) {
        return driver.findElement(By.xpath(
            "//tr[.//a[normalize-space()='" + productName + "']]"));
    }

    public WebElement removeProductCheckbox(String productName) {
        return productRow(productName).findElement(
            By.name("removefromcart"));
    }
}
