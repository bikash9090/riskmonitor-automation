package cozentus.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.riskmonitor.base.TestBase;

import conzentus.riskmonitor.pages.HomePage;

public class HomePageTest extends TestBase {
	HomePage homePage;

	@BeforeMethod
	public void initBrowser() {
		setUpDriver();
		homePage = new HomePage(driver);
	}
	
	@Test
	public void demoTest() {
		System.out.println("HomePageTest demoTest executed.");
	}

}
