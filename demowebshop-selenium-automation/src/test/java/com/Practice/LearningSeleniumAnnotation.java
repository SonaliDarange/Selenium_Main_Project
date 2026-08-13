package com.Practice;

import org.openqa.selenium.By.ByPartialLinkText;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic_utility.WebDriverUtility;

public class LearningSeleniumAnnotation {
	
	WebDriver driver;
	LearningSeleniumAnnotation(WebDriver driver){
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy (id = "small-searchterms")
	WebElement searchTextfield;
	
	@FindBy (css = "[value='Search']")
	WebElement searchButton;
	
	
	//Business Logic 
	void searchForProduct(String productname) {
		searchTextfield.sendKeys(productname);
		searchButton.click();
	}
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		WebDriverUtility wu = new WebDriverUtility(driver);
		wu.maximizeTheBrowserWindow();
		wu.waitForElementsToLoad((long) 10);
		wu.navigateToApplication("https://demowebshop.tricentis.com/");
		LearningSeleniumAnnotation ls = new LearningSeleniumAnnotation(driver);
		ls.searchForProduct("Mobile");
		
	}
 
}
