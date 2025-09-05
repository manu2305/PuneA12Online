package com.crm.FileUtility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Propertiesfile {

	public static String readProperty(String key) throws IOException {
		Properties prop=new Properties();
		File path=new File("D:\\AdvancePractice\\com.crm.AdvanceSeleniumM6\\src\\test\\resources\\configure.properties");
		FileInputStream fis=new FileInputStream(path);
		prop.load(fis);
	    String data = prop.getProperty(key);
	    return data;
	}
}
