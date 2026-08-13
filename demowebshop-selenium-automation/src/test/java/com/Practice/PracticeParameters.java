package com.Practice;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class PracticeParameters {
 
	@Parameters("firstName")
	@Test
	public void myDetails(String firstName) {
		System.out.println("My Name is : "+ firstName);
	}
}
