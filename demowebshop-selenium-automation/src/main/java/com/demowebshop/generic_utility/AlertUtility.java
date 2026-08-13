package com.demowebshop.generic_utility;

	import org.openqa.selenium.WebDriver;

	public class AlertUtility {

		WebDriver driver;
		public AlertUtility(WebDriver driver) {
			this.driver = driver;
		}
		public void clickOnOk() {
			driver.switchTo().alert().accept();
		}
		public void clickOnCancle() {
			driver.switchTo().alert().dismiss();
		}
		public void sendText(String text) {
			driver.switchTo().alert().sendKeys(text);
		}
		public String getAlertMessage() {
			return driver.switchTo().alert().getText();
		}
	}

	
