package com.Opencart.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePageClass {
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[@title=\"My Account\"]") WebElement myAccount;
	@FindBy(xpath="//ul//li//a[text()=\"Register\"]") WebElement register;
	@FindBy(xpath="//ul//li//a[text()=\"Login\"]") WebElement login;
	
	public void clickMyAccount() {
		myAccount.click();
	}
	
	public void clickRegister() {
		register.click();
	}
	
	public void clickLogin() {
		login.click();
	}

}
