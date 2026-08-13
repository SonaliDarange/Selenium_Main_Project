package com.demowebshop.generic_utility;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
public class WebDriverUtility {
	
	WebDriver driver;
	public WebDriverUtility(WebDriver driver) {
		this.driver=driver;
	}
	
  //maximize 
  public void maximizeTheBrowserWindow() {
		driver.manage().window().maximize();
	}
  
  //  Implicite Wait
  public void waitForElementsToLoad(Long secondsToWait) {
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secondsToWait));
  }
  
  // Navigate to DemoWebShop
  public void navigateToApplication(String Url) {
	  driver.get(Url);
  }
  
  // Quite
  public void quiteBrowser() {
	  driver.quit();
  }
}
