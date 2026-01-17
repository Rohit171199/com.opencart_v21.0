package com.Opencart.pageObjects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePageClass {
	
	public WebDriver driver;
	protected Logger logger;
	
	public  BasePageClass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		logger=LogManager.getLogger(this.getClass());
	}

}
