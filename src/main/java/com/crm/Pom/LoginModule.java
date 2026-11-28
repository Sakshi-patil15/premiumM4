package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginModule {
//@FindBy(className = "ico-login")
//public WebElement login_link;
//
//@FindBy(id = "Email")
//public WebElement username;
//
//@FindBy(xpath = "//input[@id='Password']")
//public WebElement password;
//
//@FindBy(name = "RememberMe")
//public WebElement rememberMe;
//
//@FindBy(css = ".button-1.login-button")
//public WebElement login_button;
	
	@FindBy(className = "ico-login")
	private WebElement login_link;

	@FindBy(id = "Email")
	private WebElement username;

	@FindBy(xpath = "//input[@id='Password']")
	private WebElement password;

	@FindBy(name = "RememberMe")
	private WebElement rememberMe;

	@FindBy(css = ".button-1.login-button")
	private WebElement login_button;

public LoginModule(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public WebElement loginLink() {
	return login_link;
}
public WebElement usernameTextField() {
	return username;
}
public WebElement passwordTextField() {
	return password;
}
public WebElement rememberMeButton() {
	return rememberMe;
}
public WebElement loginButton() {
	return login_button;
}
}
