package com.demowebshop.generic_utility;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	public ExcelUtility eu;
	public WebDriverUtility wu;
	//public String browser;
	public String applicationUrl ;
	public String email;
	public String password;
  
	@BeforeSuite
	public void configBeforeSuite() {
		System.out.println("--Triggering Suite and Connecting to Database--");
	}
	@BeforeTest
	public void configBeforeTest() {
		System.out.println("--Setting up Environment variable and Capabilities--");
	}
	@BeforeClass
	public void configBeforeClass() throws FileNotFoundException, IOException {
		PropertiesUtility pu = new PropertiesUtility();
		
		//browser = pu.readDataFromPropertyFileUsingKey("Browser");
		applicationUrl = pu.readDataFromPropertyFileUsingKey("Url");
		email = pu.readDataFromPropertyFileUsingKey("ValidEmail");
		password = pu.readDataFromPropertyFileUsingKey("ValidPassword");
	}
	@Parameters("Browser")
	@BeforeMethod
	public void configBeforeMethod(String browser) {
		System.out.println("---Triggering Method---");
		eu = new ExcelUtility();
        //Launch the browser
		if (browser.contains("chrome")) {
		driver=new ChromeDriver();
		} else if (browser.contains("edge")) {
		driver=new EdgeDriver();
		}else if (browser.contains("firefox")) {
		driver=new FirefoxDriver();
		}	
		  wu = new WebDriverUtility(driver);
		  wu.maximizeTheBrowserWindow();
		  wu.waitForElementsToLoad((long) 10);
		  wu.navigateToApplication(applicationUrl);
		
	}
	@AfterMethod
	public void configAfterMethod() throws IOException {
		System.out.println("---Terminating Method---");
		wu.quiteBrowser();
	}
	@AfterClass
	public void configAfterClass() {
		System.out.println("---Terminating Class---");
	}
	@AfterTest
	public void configAfterTest() {
		System.out.println("---Terminating Test---");
	}
	@AfterSuite
	public void configAfterSuite() {
		System.out.println("---Terminating Suite and Disconnecting from database ---");
	}

}
