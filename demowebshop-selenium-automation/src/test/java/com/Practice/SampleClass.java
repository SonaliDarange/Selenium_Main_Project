package com.Practice;

import org.testng.annotations.Test;

public class SampleClass extends SampleBaseClass {
   
	@Test
	public void registerNewPatient() {
		System.out.println("---Register Patient---");
	}
	
	@Test
	public void runDiagnosis() {
		System.out.println("---Performing Diagnosis---");
	}
	
	@Test
	public void runTest() {
		System.out.println("---Performing Blood Test---");
	}
	
}
