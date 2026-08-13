package com.demowebshop.tests.login;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.generic_utility.ListenersImplimentation;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;

@Listeners(ListenersImplimentation.class)
public class LoginTest extends BaseClass{
    @Test(groups = {"Regression", "Smoke"})
	public void LoginAsUser()throws FileNotFoundException, IOException {
	  
	  WelcomePage wp = new WelcomePage(driver);
	  LoginPage lp = new LoginPage(driver);
	  wp.clickOnLoginLink();
	  lp.loginAsValidUser(email, password);

	  // Verify 
	  String accountId = wp.getUserProfileLink().getText();
//	  if(accountId.equals(email)) {
//		  System.out.println("TestCase : Pass");
//	  }
//	  else {
//		  System.out.println("TestCase : Fail");
//	  }
	   //Assert.assertEquals(accountId, email);
	   Assert.assertTrue(accountId.contains(email));
	   Reporter.log("Test case : Pass", true);
	  

	}

}
