package com.demowebshop.generic_utility;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersImplimentation extends BaseClass implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("===Starting Test "+ result.getName(),true );
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("=== Test Passed : "+ result.getName());

	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("=== Test Failed : "+ result.getName(), true);
		
		//Write a code to take a screenshot
		ScreenshotUtility su = new ScreenshotUtility(driver);

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("=== Test Skipped : "+ result.getName(), true);

	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("=== Execution Started ===",true);

	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("=== Execution Finished ===",true);
	}
  
	
	
}
