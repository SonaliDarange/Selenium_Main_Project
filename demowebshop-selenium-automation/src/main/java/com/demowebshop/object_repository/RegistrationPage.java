package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic_utility.JavaUtility;

public class RegistrationPage {

	WebDriver driver;
	
	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "gender-female")
	private WebElement femaleGenderRadoiButton;
	
	@FindBy(id = "gender-male")
	private WebElement maleGenderRadoiButton;
	
	@FindBy(id = "FirstName")
	private WebElement firstNameTextField;
	
	@FindBy(id = "LastName")
	private WebElement lastNameTextField;
	
	@FindBy(id = "Email")
	private WebElement emailIdTextField;
	
	@FindBy(id = "Password")
	private WebElement passwordTextField;
	
	@FindBy(id = "ConfirmPassword")
	private WebElement confirmPasswordTextField;
	
	@FindBy(id = "register-button")
	private WebElement registerButton;

	public WebElement getGenderRadoiButton() {
		return femaleGenderRadoiButton;
	}

	public WebElement getMaleGenderRadoiButton() {
		return maleGenderRadoiButton;
	}
	
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getEmailIdTextField() {
		return emailIdTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getConfirmPasswordTextField() {
		return confirmPasswordTextField;
	}

	public WebElement getRegisterButton() {
		return registerButton;
	}
	
	public void registerAsUser(String gender, String validFirstName, String validLastName, String validEmaliId, String validPassword) {
		JavaUtility ju = new JavaUtility();
		if(gender.contains("male")) {
			maleGenderRadoiButton.click();
		}
		else {
			femaleGenderRadoiButton.click();
		}
		firstNameTextField.sendKeys(validFirstName);
		lastNameTextField.sendKeys(validLastName);
		emailIdTextField.sendKeys(validFirstName +ju.getRandomNumber(999999999)+validEmaliId);
		passwordTextField.sendKeys(validPassword);
		confirmPasswordTextField.sendKeys(validPassword);
		registerButton.click();
		
	}
}
