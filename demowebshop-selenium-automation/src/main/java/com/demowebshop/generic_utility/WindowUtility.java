package com.demowebshop.generic_utility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowUtility {
   
	WebDriver driver;
	public WindowUtility(WebDriver driver) {
		this.driver= driver;
	}
	public void switchControlByTitle(String title) {
		Set<String> allWindowIds = driver.getWindowHandles();
		for (String windowId : allWindowIds) {
			driver.switchTo().window(windowId);
			if(driver.getWindowHandle().contains(windowId));
			{
				break;
			}
		
		}
	}
	
	public void switchToControlByUrl(String url) {
		Set<String> allWindowIds = driver.getWindowHandles();
		for (String windowId : allWindowIds) {
             driver.switchTo().window(windowId);
             if(driver.getCurrentUrl().contains(url)) {
            	 break;
             }

		}
	}
	
}
