package com.Opencart.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Opencart.pageObjects.HomePage;
import com.Opencart.pageObjects.LoginPage;
import com.Opencart.pageObjects.MyAccountPage;
import com.basePackages.BaseTestClass;

public class TC002_LoginTest extends BaseTestClass{
	
	@Test(groups= {"Regression", "Master"})
	public void verify_Login() {
		
		try {
		logger.info("***** Strating execution for TC002_LoginTest  *****");
		
		HomePage hp=new HomePage(driver);
		
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);

		lp.setEmailID(prop.getProperty("email"));
		lp.setPassword(prop.getProperty("password"));
		lp.clickLogin();
		
		MyAccountPage mp=new MyAccountPage(driver);
		boolean status=mp.isMyAccountPageExists();
		Assert.assertEquals(status, true, "Login failed");
		}
		catch(Exception e) {
			Assert.fail();
		}
		
	}

}
