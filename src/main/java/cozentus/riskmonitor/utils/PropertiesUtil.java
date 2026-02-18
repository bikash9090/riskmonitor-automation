package cozentus.riskmonitor.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.riskmonitor.base.Constants;


public class PropertiesUtil {
	Properties propObj;

	public PropertiesUtil() {
		String path = Constants.PROPERTIES_FILE_PATH;
		FileInputStream fis;
		propObj = new Properties();

		try {
			fis = new FileInputStream(path);
			propObj.load(fis);
		} catch (FileNotFoundException e) {
			System.out.println("Properties file not found!");
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("IO Exception occured during reading of the file.");
			e.printStackTrace();
		}
	}

	public String getBrowser() {
		return propObj.getProperty("browser");
	}
	
	public String getURL() {
		return propObj.getProperty("url");
	}

	public String getUsername() {
		return propObj.getProperty("username");
	}

	public String getPassword() {
		return propObj.getProperty("password");
	}
}
