package com.plat.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class GlobalProperties {
	private static Properties properties = new Properties();
	private static String configFile = "applicationConfig.properties" ;
	static {
		InputStream stream = GlobalProperties.class.getClassLoader().getResourceAsStream(configFile);
		try {
			properties.load(stream);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	public static String getProperties(String key){
		String value = properties.getProperty(key);
		return value ;
	}
	
	public static void main(String [] a) {
		System.out.println("------Do Test------");
		System.out.println(getProperties("ipinterface"));
	}

}
