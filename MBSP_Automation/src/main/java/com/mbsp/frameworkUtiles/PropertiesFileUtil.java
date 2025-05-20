package com.mbsp.frameworkUtiles;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;


public class PropertiesFileUtil {
	public static Properties pro;

	PropertiesFileUtil(){
		
	}
	public static String getConfigValue(String key) {
		try {
			connect_to_config_file();
			return pro.getProperty(key,"Value not found on the config file");
		}catch(Exception e) {
			e.printStackTrace();
		}
		return key;
	}
	private static void connect_to_config_file() {
		try {
			FileInputStream fis=new FileInputStream(Constants._config_File);
			pro=new Properties();
			try {
				pro.load(fis);
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}
	
}
