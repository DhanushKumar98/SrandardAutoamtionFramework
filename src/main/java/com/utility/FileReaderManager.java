package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class FileReaderManager {
	
	public static FileInputStream fis;
	public static Properties property;
	
	
	
	public static void setUpProperty() {
		try {
		File file = new File("src/main/resources/property/config.properties");
		fis = new FileInputStream(file);
		property = new Properties();
		property.load(fis);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public static String getDataProperty(String keyData) {
			setUpProperty();
			String value = property.getProperty(keyData);
		    return value;
	}
	
	// For Verification Purpose
	public static void main(String[]args) {
		String data = getDataProperty("browser");
		System.out.println(data);
	}
	
	
	
	

}
