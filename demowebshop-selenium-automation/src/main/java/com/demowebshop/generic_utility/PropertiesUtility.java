package com.demowebshop.generic_utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
   // Read data From Property file
	public String readDataFromPropertyFileUsingKey( String key) throws FileNotFoundException, IOException {
		Properties property = new Properties();
		property.load(new FileInputStream("./src/test/resources/commonTestData/Login.properties"));
		return property.getProperty(key);
		
	}
}
