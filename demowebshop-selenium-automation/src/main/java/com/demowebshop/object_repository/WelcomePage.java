package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	
	WebDriver driver;
	public WelcomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
  
	@FindBy(linkText = "Log in")
	private WebElement loginLink;

	@FindBy(linkText = "Register")
	private WebElement registerLink;
	
	@FindBy(linkText = "xyz@gmaol.com")
	private WebElement userProfileLink;
	
	
	public WebElement getUserProfileLink() {
		return userProfileLink;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}

	public WebElement getRegisterLink() {
		return registerLink;
	}
	// Click on Login link
	public void clickOnLoginLink() {
		loginLink.click();
	}
	
	public void clickOnRegisterLink() {
		registerLink.click();
	}
	
}
