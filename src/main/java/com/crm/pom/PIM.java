package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class PIM {
	public PIM(WebDriver driver) {
	        PageFactory.initElements(driver, this);
   }
	    @FindBy(xpath = "//span[text()='PIM']")
	    private WebElement pimMenu;

	    @FindBy(xpath = "//button[normalize-space()='Add']")
	    private WebElement addEmployee;

	    @FindBy(name = "firstName")
	    private WebElement firstName;

	    @FindBy(name = "lastName")
	    private WebElement lastName;

	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement saveButton;

	    public WebElement pimMenu() {
		        return pimMenu;
	    }

	    public WebElement addEmployee() {
		        return addEmployee;
	    }

	    public WebElement firstName() {
		        return firstName;
	    }

	    public WebElement lastName() {
		        return lastName;
	    }

	    public WebElement getSaveBtn() {
		        return saveButton;
	    }
		
	    
	
}
