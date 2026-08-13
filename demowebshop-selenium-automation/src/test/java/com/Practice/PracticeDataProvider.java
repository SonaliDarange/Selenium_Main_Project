package com.Practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PracticeDataProvider {

	@DataProvider(name ="loginDetails")
	public Object [][] getLoginData(){

//      return new Object[][] {
//    	  {"user1", "pass1"},
//  		{"user2", "pass2"},
//  		{"user3", "pass3"}
//      };
      
       Object[][] dataset = new Object[][]{
    	  {"user1", "pass1"},
  		{"user2", "pass2"},
  		{"user3", "pass3"}
      };
      return dataset;
	}   
      @Test(dataProvider = "loginDetails")
      void loginTest(String username, String password) {
    	  System.out.println("My username is : " + username);
    	  System.out.println("My username is : " + password);
      }
      
	}

