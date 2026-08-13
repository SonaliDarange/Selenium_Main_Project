package com.demowebshop.tests.register;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.RegistrationPage;
import com.demowebshop.object_repository.WelcomePage;

public class RegisterTest extends BaseClass{
	
	@Test(groups = "Regression")
	public void RegisterAsUser()throws FileNotFoundException, IOException {
				
		String firstName = eu.readDataFromSpecificCell(eu.filepathRegister, "Sheet1", 1,1);
		String lastName = eu.readDataFromSpecificCell(eu.filepathRegister, "Sheet1", 1,2);
		String gender = eu.readDataFromSpecificCell(eu.filepathRegister, "Sheet1", 1, 3);
		String email = eu.readDataFromSpecificCell(eu.filepathRegister, "Sheet1", 1, 4);
		String password = eu.readDataFromSpecificCell(eu.filepathRegister, "Sheet1", 1, 5);
       // eu.closeExcelWorkbook();
	
		WelcomePage wp = new WelcomePage(driver);
		RegistrationPage rp = new RegistrationPage(driver); 	
		RegisterResultPage rrp = new RegisterResultPage(driver);
		wp.clickOnRegisterLink();
		rp.registerAsUser(gender, firstName, lastName, email, password);
		
//		//Validate	
//		if (rrp.getSuccessMessage().contains("registration completed")) {
//			System.out.println("Test Case: Pass");
//		} else {
//			System.out.println("Test Case: Fail");
//		}
		
		Assert.assertTrue(rrp.getSuccessMessage().contains("registration completed"));
		Reporter.log(rrp.getSuccessMessage(), true);

	}
	 @Test(dataProvider="RegisterUser", dataProviderClass =com.demowebshop.generic_utility.DataProviderUtility.class)
	 public void registerMultipleUsers(String firstName, String lastName, String gender, String email, String password) {
		 WelcomePage wp = new WelcomePage(driver);
			RegistrationPage rp = new RegistrationPage(driver); 	
			RegisterResultPage rrp = new RegisterResultPage(driver);
			wp.clickOnRegisterLink();
			rp.registerAsUser(gender, firstName, lastName, email, password);
			Assert.assertTrue(rrp.getSuccessMessage().contains("registration completed"));
			Reporter.log(rrp.getSuccessMessage(), true);
	 }

}