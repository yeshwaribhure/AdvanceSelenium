package com.crm.pom;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	public Leave (WebDriver driver) {
		PageFactory.initElements(driver, this);
		}

	    @FindBy(xpath = "//span[text()='Leave']")
	    private WebElement leaveMenu;

	    @FindBy(xpath = "//a[text()='Apply']")
	    private WebElement applyTab;

	    @FindBy(xpath = "//div[@class='oxd-select-text']")
	    private WebElement leaveType;

	    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[1]")
	    private WebElement fromDate;

	    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[2]")
	    private WebElement toDate;

	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement applyButton;


	    public WebElement leaveMenu() {
		        return leaveMenu;
	    }

	    public WebElement applyTab() {
		        return applyTab;
	    }

	    public WebElement leaveType() {
		        return leaveType;
	    }

	    public WebElement fromDate() {
		        return fromDate;
	    }

	    public WebElement date() {
		        return toDate;
		}

	    public WebElement applyBtn() {
		        return applyButton;
	    }
		
}
