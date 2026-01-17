package com.Opencart.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Opencart.pageObjects.HomePage;
import com.Opencart.pageObjects.LoginPage;
import com.Opencart.pageObjects.MyAccountPage;
import com.Opencart.utilites.DataProviders;
import com.basePackages.BaseTestClass;

public class TC003_LoginDDT extends BaseTestClass{
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups= {"Datadriven", "Master"})
	public void verifyLoginDDT(String email, String password, String exp) {
		
	logger.info("**************** Execution started for TC003_LoginDDT *****************");
		
	HomePage hp=new HomePage(driver);
	logger.info("Object created for #HOMEPAGE");
	
	hp.clickMyAccount();
	logger.info("Clicked on myaccount option from homepage");
	hp.clickLogin();
	logger.info("Clicked on login option from homepage");
	
	LoginPage lp=new LoginPage(driver);
	logger.info("Object created for #LOGINPAGE");

	lp.setEmailID(email);
	logger.info("Email Entered");
	lp.setPassword(password);
	logger.info("Pasword Entered");
	lp.clickLogin();
	logger.info("Cliked on LOGIN button");
	
	MyAccountPage mp=new MyAccountPage(driver);
	logger.info("Object created for #MYACCOUNTPAGE");
	boolean status=mp.isMyAccountPageExists();
	logger.info("My accout page is displayed");
	
	if(exp.equalsIgnoreCase("Valid")) {
		if(status==true) {
			mp.clickLogout();
			Assert.assertTrue(true);
		}
		else {
			Assert.assertTrue(false);
		}
	}
	
	if(exp.equalsIgnoreCase("Invalid")) {
		if(status==true) {
			mp.clickLogout();
			Assert.assertTrue(false);
		}
		else {
			Assert.assertTrue(true);
		}
	}
	
	
	
	
	
	}
}
