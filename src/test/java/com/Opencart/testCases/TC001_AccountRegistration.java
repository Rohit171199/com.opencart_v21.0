package com.Opencart.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Opencart.pageObjects.HomePage;
import com.Opencart.pageObjects.RegistrationPage;
import com.Opencart.utilites.RandomInputs;
import com.basePackages.BaseTestClass;

public class TC001_AccountRegistration extends BaseTestClass {

	
	@Test(groups= {"Sanity", "Master"})
	void verify_Account_Registration() {
		
		logger.info("***** Starting Execution for TC001_AccountRegistration *****");
		try {
				HomePage hp=new HomePage(driver);
				hp.clickMyAccount();
				logger.info("Clicked on my account");
				hp.clickRegister();
				logger.info("Clicked on Regster element");
				
				
				RegistrationPage rp=new RegistrationPage(driver);
				logger.info("created object for RegistrationPage");
				RandomInputs ri=new RandomInputs();
				
				logger.info("Providing customer details");
				String fname=ri.randomString().toUpperCase();
				rp.setFirstName(fname);
				logger.info("First Name Entered : "+fname);
				//System.out.println("First Name : "+fname);
				
				String lname=ri.randomString().toUpperCase();
				rp.setLastName(lname);
				logger.info("Last Name Entered : "+lname);
				//System.out.println("Last Name : "+lname);
				
				String email=ri.randomString()+"@gmail.com";
				rp.setEmail(email);
				logger.info("E-mail Entered : "+email);
				//System.out.println("email is : "+email);
				
				String telephone=ri.randomNumber();
				rp.setTelephone(telephone);
				logger.info("Telephone Entered : "+telephone);
				//System.out.println("Telephone number : "+telephone);
				
				String password=ri.randomAlphaNumeric();
				rp.setPassword(password);
				rp.setConfirmPassword(password);
				logger.info("Password Entered : ");
				//System.out.println("Password used is "+password);
				
				rp.clickCheckBoxPrivacyPolicy();
				logger.info("Clicked on CheckBoxPrivacyPolicy");
				rp.clickSubmit();
				logger.info("Clicked on Submit button");
				
				logger.info("Validating ConfirmationMsg");
				// Assert.assertEquals(rp.getConfirmationMsg(), "Your Account Has Been Created!");
				if(rp.getConfirmationMsg().equals("Your Account Has Been Created!")) {
					Assert.assertTrue(true);
				}
				else {
					logger.error("Test Failed");
					logger.debug("Debug Logs...");
					Assert.assertTrue(false);
				}
		}
				catch(Exception e){
						Assert.fail();
				}
	}
	
	

}
