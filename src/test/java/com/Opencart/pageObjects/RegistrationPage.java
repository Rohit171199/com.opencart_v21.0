package com.Opencart.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage extends BasePageClass{
	
	public RegistrationPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id=\"input-firstname\"]") WebElement txtFirstName;
	@FindBy(xpath="//input[@id=\"input-lastname\"]") WebElement txtLastname;
	@FindBy(xpath="//input[@id=\"input-email\"]") WebElement txtEmail;
	@FindBy(xpath="//input[@id=\"input-telephone\"]") WebElement txtTelephone;
	@FindBy(xpath="//input[@id=\"input-password\"]") WebElement txtPassword;
	@FindBy(xpath="//input[@id=\"input-confirm\"]") WebElement txtConfirmPassword;
	@FindBy(xpath="//input[@name=\"agree\"]") WebElement chkboxAgree;
	@FindBy(xpath="//input[@value=\"Continue\"]") WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;
	
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		txtLastname.sendKeys(lname);
	}
	
	public void setEmail(String email){
		txtEmail.sendKeys(email);
	}
	
	public void setTelephone(String tele) {
		txtTelephone.sendKeys(tele);
	}
	
	public void setPassword(String pass) {
		txtPassword.sendKeys(pass);
	}
	
	public void setConfirmPassword(String pass) {
		txtConfirmPassword.sendKeys(pass);
	}
	
	public void clickCheckBoxPrivacyPolicy() {
		chkboxAgree.click();
	}
	
	public void clickSubmit() {
		btnContinue.click();
	}
	
	public String getConfirmationMsg() {
		try {
			return msgConfirmation.getText();
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

}
