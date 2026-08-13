package com.Practice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ValidationByJava {
    
	@Test
	//Hard Assert
//	void method() {
//		int a=10;
//		int b= 20;
//		int sum = a+b;
//	    //Assert.assertEquals(sum, 20);
//		Assert.assertTrue(sum== 30);
//	    System.out.println("Pass");
//	}
	//Hard Assert
		void method() {
			int a=10;
			int b= 20;
			int sum = a+b;
		    SoftAssert as = new SoftAssert();
		    as.assertEquals(sum, 20);
		    System.out.println("Pass");
		    as.assertAll();
		}
}
