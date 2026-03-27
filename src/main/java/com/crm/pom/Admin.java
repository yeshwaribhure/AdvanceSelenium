package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Admin {
	public Admin(WebDriver driver) {
		PageFactory.initElements(driver, this);
		}
	    @FindBy(xpath = "//span[text()='Admin']")
	    private WebElement adminMenu;

	    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	    private WebElement username;

	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement searchButton;

	    @FindBy(xpath = "//button[normalize-space()='Add']")
	    private WebElement addButton;

	    public WebElement adminMenu() {
		        return adminMenu;
	    }
	    
	    public WebElement username() {
		        return username;
	   }

	    public WebElement searchButton() {
		        return searchButton;
	    }

	    public WebElement addButton() {
		        return addButton;
	    }


}
