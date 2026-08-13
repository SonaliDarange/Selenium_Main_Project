package com.demowebshop.generic_utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

	String filePath = "./FailedSS.png";
	WebDriver driver;
	JavaUtility ju = new JavaUtility();
	
	public ScreenshotUtility(WebDriver driver) {
		this.driver = driver;
	}
	
	public void getScreenshotOfPage() throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File(filePath);
		FileHandler.copy(temp, perm);
	}
}
