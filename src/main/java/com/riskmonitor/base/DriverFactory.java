package com.riskmonitor.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class DriverFactory {
	WebDriver driver;

	public WebDriver createInstance(String browserName) {

		if (browserName.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--user-data-dir=C:\\Users\\CZ0435\\AppData\\Local\\Google\\Chrome\\User Data");
			options.addArguments("user-data-dir=C:\\Temp\\ChromeProfile");
			driver = new ChromeDriver(options);

		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browserName.equalsIgnoreCase("ie") || browserName.equalsIgnoreCase("internet explorer")) {
			driver = new InternetExplorerDriver();
		} else {
			System.out.println("Unsupported browser: " + browserName);
		}

		return driver;
	}
	
	public void destroyInstance() {
		if (driver != null) {
			driver.quit();
		}
	}
}
