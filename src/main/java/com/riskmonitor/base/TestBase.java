package com.riskmonitor.base;

import org.openqa.selenium.WebDriver;

import conzentus.riskmonitor.pages.LoginPage;
import cozentus.riskmonitor.utils.PropertiesUtil;


public class TestBase {
	protected WebDriver driver;
	private DriverFactory driverFactory;
	protected PropertiesUtil readProperties;
	private LoginPage loginPage;

	public void setUpDriver() {
		driverFactory = new DriverFactory();
		readProperties = new PropertiesUtil();
		driver = driverFactory.createInstance(readProperties.getBrowser());
		driver.get(readProperties.getURL());
		driver.manage().window().maximize();

		loginPage = new LoginPage(driver);
		doLoginIfNeeded(); // Check and perform login if needed

	}

	public void tearDown() {
		driverFactory.destroyInstance();
	}

	// In your TestBase class

	public void doLoginIfNeeded() {
		// Use the new robust locator-based helper that handles already-logged-in and slow-load cases
		loginPage.loginIfNeeded(readProperties.getUsername(), readProperties.getPassword());
	}
}