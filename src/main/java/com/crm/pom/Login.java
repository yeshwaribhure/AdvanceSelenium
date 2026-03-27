package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
//	store data with help of
	@FindBy(name = "username")
//	create variable 
	public WebElement username;
	
	@FindBy(css = "password")
	public WebElement password;
	
	@FindBy(xpath = "//button[@type='submit']")
	public WebElement login_button;
	
//	to create pom
	public Login(WebDriver driver) {
//										class address = this 
		PageFactory.initElements(driver, this);
	}
	public WebElement username() {
		return username;
	}
	public WebElement password() {
		return password;
	}
	public WebElement loginButton() {
		return login_button;
	}



}
