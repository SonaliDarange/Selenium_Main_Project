package com.demowebshop.generic_utility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper {
  
	WebElement element;
	Select select;
	public SelectHelper(WebElement element) {
		this.element = element;
		select = new Select(element);
	}
	
	//Select by index
	public void selectOptionUsingIndex(int index) {
		select.selectByIndex(index);
	}
	
	//Select by value
	public void selectOptionUsingValue(String value) {
		select.selectByValue(value);
	}
	
	//Select by visible text
	public void selectOptionUsingVisible(String text) {
		select.selectByVisibleText(text);
	}
}
