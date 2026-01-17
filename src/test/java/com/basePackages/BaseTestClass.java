package com.basePackages;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseTestClass {
	
	public Logger logger;
	public static WebDriver driver;
	public Properties prop;
	
	@SuppressWarnings("deprecation")
	@BeforeClass(groups= {"Regression","Sanity", "Datadriven", "Master"})
	@Parameters({"OS","Browser"})
	public void setup(String OS,String Browser) throws IOException {
		logger=LogManager.getLogger(this.getClass());
		
		FileInputStream fi =new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(fi);
		logger.info("Property file laoded successfully");
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities cap=new DesiredCapabilities();
			
			if(OS.equalsIgnoreCase("windows")) {
				cap.setPlatform(Platform.WIN11);
				logger.info("Windows platform set by DesiredCapabilities class method");
			}
			else if(OS.equalsIgnoreCase("mac")) {
				cap.setPlatform(Platform.MAC);
				logger.info("Mac platform set by DesiredCapabilities class method");
			}
			else {
				System.out.println("No matching OS");
				logger.error("No matching OS found");
			}
			
			switch(Browser.toLowerCase()) {
			
			case "chrome": cap.setBrowserName("chrome");
			logger.info("Browser name set 'chrome' using DesiredCapabilities class");
			break;
			case "edge": cap.setBrowserName("MicrosoftEdge");
			logger.info("Browser name set 'MicrosoftEdge' using DesiredCapabilities class"); 
			break;
			case "firefox": cap.setBrowserName("Firefox");
			logger.info("Browser name set 'Firefox' using DesiredCapabilities class");
			break;
			default: logger.error("Invalid browser entry"); 
			return;
			}
			
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);
	
		}
		else {
		
			switch(Browser.toLowerCase()) {
			
			case "chrome": driver=new ChromeDriver(); 
			logger.info("Chrome driver initiated");
			break;
			case "edge": driver=new EdgeDriver();
			logger.info("Edge driver initiated");
			break;
			case "firefox": driver=new FirefoxDriver();
			logger.info("Firefox driver initiated");
			break;
			default: logger.error("Invalid browser entry"); 
			return;
			}
		
		}
		
		driver.manage().deleteAllCookies();
		logger.info("Cookieds deleted");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(prop.getProperty("appURL"));
		logger.info("Navigated to URL");
		driver.manage().window().maximize();
		logger.info("window maximized");
		
	}
	
	@AfterClass(groups= {"Regression","Sanity", "Datadriven", "Master"})
	public void tearDown() {
		driver.quit();
		logger.info("All windows closed");
	}
	
	public String screenCapture(String testName) {
		String timestamp=new SimpleDateFormat("yyyymmddhhmmss").format(new Date());
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourceFile=ts.getScreenshotAs(OutputType.FILE);
		String path=System.getProperty("user.dir")+"\\screenshots\\"+testName+"_"+timestamp;
		File targetFile=new File(path);
		sourceFile.renameTo(targetFile);
		return path;
	}

}
