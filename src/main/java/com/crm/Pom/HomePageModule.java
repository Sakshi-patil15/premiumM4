package com.crm.Pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageModule {
@FindBy(className = "header-logo")
private WebElement logo;

@FindBy(className = "ico-register")
private WebElement register;

@FindBy(className = "ico-login")
private WebElement login;

@FindBy(className = "ico-cart")
private WebElement shoppingCart;

@FindBy(className = "ico-wishlist")
private WebElement wishlist;

@FindBy(id = "small-searchterms")
private WebElement search;

@FindBy(className = "button-1 search-box-button")
private WebElement searchButton;

@FindBy(linkText = "Books\r\n"
		+ "        ")
private WebElement books;

@FindBy(linkText = "Computers\r\n"
		+ "        ")
private WebElement computers;

@FindBy(linkText = "Electronics\r\n"
		+ "        ")
private WebElement electronics;

@FindBy(linkText =  "Apparel & Shoes\r\n"
		+ "        ")
private WebElement apparelNdShoes;

@FindBy(linkText =  "Digital downloads\r\n"
		+ "        ")
private WebElement digitalDownloads;

@FindBy(linkText =  "Jewelry\r\n"
		+ "        ")
private WebElement jewelry;

@FindBy(linkText =  "Gift Cards\r\n"
		+ "        ")
private WebElement giftCards;

}
