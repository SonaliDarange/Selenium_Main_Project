package com.Practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class SampleBaseClass {
  
	@BeforeSuite
	public void configBeforeSuite() {
		System.out.println("---Triggering Suite ---");
	}
	@BeforeTest
	public void configBeforeTest() {
		System.out.println("---Triggering Test---");
	}
	@BeforeClass
	public void configBeforeClass() {
		System.out.println("---Triggering Class---");
	}
	@BeforeMethod
	public void configBeforeMethod() {
		System.out.println("---Triggering Method---");
	}
	@AfterMethod
	public void configAfterMethod() {
		System.out.println("---Terminating Method---");
	}
	@AfterClass
	public void configAfterClass() {
		System.out.println("---Terminating Class---");
	}
	@AfterTest
	public void configAfterTest() {
		System.out.println("---Terminating Test---");
	}
	@AfterSuite
	public void configAfterSuite() {
		System.out.println("---Terminating Suite ---");
	}

}
