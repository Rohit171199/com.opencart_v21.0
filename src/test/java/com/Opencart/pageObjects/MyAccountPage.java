package com.Opencart.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePageClass {
	
	public MyAccountPage(WebDriver driver){
		super(driver);
	}
	
	
	@FindBy(xpath="//h2[text()='My Account']") WebElement msgMyAccountPageHeading;
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement LnkLogout;
	
	public boolean isMyAccountPageExists() {
		try {
		boolean status= msgMyAccountPageHeading.isDisplayed();
		logger.info("MyAccountPage is displayed");
		return status;
		}
		catch(Exception e) {
			return false;
		}
		
	}
	
	public String getTextOfMyAccountPageHeading() {
		return msgMyAccountPageHeading.getText();
	}
	
	public void clickLogout() {
		LnkLogout.click();
	}

}
